package sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EventService {

    private EventDB eventDB;
    private MenuDB menuDB;
    private Media_RequirementsDB mediaDB;
    private VenueDB venueDB;

    public EventService() {
        this.eventDB = new EventDB();
        this.menuDB = new MenuDB();
        this.mediaDB = new Media_RequirementsDB();
        this.venueDB = new VenueDB();
    }

    public void bookEvent(Event event, Menu menu, Media_Requirements media, String cust_id, String venue_id, String studio_id, String catering_id) throws Exception {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + Globals.getDb_name(), Globals.getDb_username(), Globals.getDb_pass());
            conn.setAutoCommit(false); // Start Transaction

            System.out.println("Starting Event Booking Transaction...");

            // 1. Validate Venue Capacity
            Venue venue = venueDB.getVenue(venue_id);
            if (event.getTotal_guests() > venue.getMax_capacity()) {
                throw new Exception("Number of guests exceeds capacity of selected venue.");
            }

            // 2. Validate Date Availability
            if (eventDB.isDateBooked(event.getDate())) {
                throw new Exception("That date is unavailable. Please select another.");
            }

            // 3. Create Menu
            String menu_id = menuDB.addMenu(conn, menu);
            System.out.println("Menu created with ID: " + menu_id);

            // 4. Create Media Requirements
            String media_id = mediaDB.addMediaRequirement(conn, media);
            System.out.println("Media Requirements created with ID: " + media_id);

            // 5. Create Event
            // Note: We need to calculate the total cost before saving.
            // The existing logic calculates cost in the Controller or Event class.
            // For now, we assume the event object passed has the correct cost or we calculate it here.
            // Ideally, cost calculation should be in the Service or Domain model.
            // Re-using the logic from Event.java:
            Bill bill = new Bill();
            bill.setMenu_cost(menu.getCost());
            bill.setVenue_cost(venue.getCost());
            
            // We need to fetch catering and studio costs
            CateringServicesDB cateringDB = new CateringServicesDB();
            bill.setCatering_cost(cateringDB.getCateringCharges(catering_id));
            
            StudioDB studioDB = new StudioDB();
            bill.setStudio_cost(studioDB.getStudioCost(studio_id));
            
            int totalCost = bill.totalCost(event.getTotal_guests());
            event.setPrice(totalCost);

            String event_id = eventDB.addEvent(conn, event.getName(), event.getType(), event.getDate(), event.getTotal_guests(),
                    totalCost, event.getStarting_time(), event.getEnding_time(), cust_id, venue_id, studio_id, menu_id, catering_id, media_id, 0);
            
            System.out.println("Event created with ID: " + event_id);

            conn.commit(); // Commit Transaction
            System.out.println("Transaction Committed Successfully.");

        } catch (Exception e) {
            if (conn != null) {
                try {
                    System.out.println("Transaction Failed. Rolling back...");
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Re-throw to controller
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
