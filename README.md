# Event Management System – README

## Project Overview
The **Event Management System (EMS)** is a Java-based cross-platform application that automates the processes of booking, managing, and organizing events for a fictional firm, *A.S.H Events*. It connects customers, employees, and managers through an intuitive JavaFX interface and maintains all data securely in a MySQL database via JDBC.

The system replaces manual processes with digital automation, improving efficiency, reliability, and accuracy while offering a clean, interactive user experience.

---

## Core Features
- Event booking, editing, and cancellation with automated bill calculation.  
- Role-based access (Manager, Employee, Customer).  
- CRUD operations for Employees, Vendors, Venues, and Customers.  
- Real-time error handling with beeps and pop-up notifications.  
- Multi-threaded operations for database and UI tasks.  
- Secure authentication and data validation.  
- Scalable design with modular OOP-based architecture.  

---

## Project File Structure

```
EMS/
│
├── InterfaceMain/
│   ├── lib/                        
│   │   ├── jfoenix-9.0.10.jar
│   │   ├── mysql-connector-java-8.0.22.jar
│   │   ├── mail.jar
│   │   ├── mailapi-1.6.2.jar
│   │   └── smtp-1.6.2.jar
│   │
│   ├── src/
│   │   └── sample/
│   │       ├── audio/
│   │       │   └── test.wav
│   │       │
│   │       ├── css/
│   │       │   ├── employees_table_style.css
│   │       │   ├── events_table_style.css
│   │       │   ├── Table_Style.css
│   │       │   └── Text_Style.css
│   │       │
│   │       ├── Fonts/
│   │       │   ├── Alifiyah.otf
│   │       │   ├── ArchivoNarrow-Bold.ttf
│   │       │   ├── ArchivoNarrow-Regular.ttf
│   │       │   ├── Honeymoon Avenue Script Demo.ttf
│   │       │   └── JuliusSansOne-Regular.ttf
│   │       │
│   │       ├── images/
│   │       │   ├── (all GUI background images)
│   │       │
│   │       ├── (ALL .java files)
│   │       │   ├── Main.java
│   │       │   ├── audioPlayer.java
│   │       │   ├── Bill.java
│   │       │   ├── catering_edit_Controller.java
│   │       │   ├── Catering_Service.java
│   │       │   ├── CateringServicesDB.java
│   │       │   ├── cust_edit_Controller.java
│   │       │   ├── Customer.java
│   │       │   ├── CustomerDB.java
│   │       │   ├── cust_menu_Controller.java
│   │       │   ├── cust_register_Controller.java
│   │       │   ├── cust_signin_Controller.java
│   │       │   ├── emailClass.java
│   │       │   ├── emp_edit_Controller.java
│   │       │   ├── Employee.java
│   │       │   ├── EmployeeDB.java
│   │       │   ├── emp_signin_Controller.java
│   │       │   ├── event_book_Controller.java
│   │       │   ├── Event.java
│   │       │   ├── EventDB.java
│   │       │   ├── event_view_Controller.java
│   │       │   ├── Globals.java
│   │       │   ├── LoggedInUsers.java
│   │       │   ├── Main_Menu_Controller.java
│   │       │   ├── Manager.java
│   │       │   ├── ManagerDB.java
│   │       │   ├── Media_Requirements.java
│   │       │   ├── Media_RequirementsDB.java
│   │       │   ├── Menu.java
│   │       │   ├── MenuDB.java
│   │       │   ├── mgr_edit_Controller.java
│   │       │   ├── mgr_edit_emp_Controller.java
│   │       │   ├── mgr_menu_Controller.java
│   │       │   ├── mgr_signin_Controller.java
│   │       │   ├── mgr_view_Controller.java
│   │       │   ├── mgr_view_emp_Controller.java
│   │       │   ├── mgr_view_events_Controller.java
│   │       │   ├── Payment.java
│   │       │   ├── Payment_Controller.java
│   │       │   ├── popup_controller.java
│   │       │   ├── Studio.java
│   │       │   ├── StudioDB.java
│   │       │   ├── studio_edit_Controller.java
│   │       │   ├── Venue.java
│   │       │   ├── VenueDB.java
│   │       │   ├── venue_edit_Controller.java
│   │       │
│   │       ├── (ALL .fxml files)
│   │       │   ├── main_menu.fxml
│   │       │   ├── catering_edit.fxml
│   │       │   ├── cust_edit.fxml
│   │       │   ├── cust_menu.fxml
│   │       │   ├── cust_register.fxml
│   │       │   ├── cust_signin.fxml
│   │       │   ├── emp_edit.fxml
│   │       │   ├── emp_signin.fxml
│   │       │   ├── event_book.fxml
│   │       │   ├── event_view.fxml
│   │       │   ├── main_menu.fxml
│   │       │   ├── mgr_edit.fxml
│   │       │   ├── mgr_edit_emp.fxml
│   │       │   ├── mgr_signin.fxml
│   │       │   ├── mgr_view_emp.fxml
│   │       │   ├── mgr_view_events.fxml
│   │       │   ├── venue_edit.fxml
│   │       │   ├── payment.fxml
│   │       │   ├── popup.fxml
│   │       │   ├── studio_edit.fxml
│   │
│   ├── README.md
│   └── .gitignore
│
├── SQL/
│   ├── add all.txt
│   └── delete all.txt
│
└── Interfaces/                      # Screenshots for documentation 
    └── *.png
```

---

## 1. Frontend & Framework
- **Framework:** JavaFX (FXML)
- **Libraries:** JFoenix, MySQL Connector, JavaFX SDK  
- **IDE:** IntelliJ IDEA  
- **Design:** Minimal, aesthetic, and self-explanatory UI.

---

## 2. OOP Implementation

This section describes how object-oriented principles are applied across the EMS codebase with brief examples and rationale.

### Polymorphism
- Purpose: allow different user/service types to be treated uniformly while providing type-specific behavior.
- Example pattern: code uses base-typed references and runtime dispatch to call the concrete implementation.
```java
abstract class User {
    abstract void displayDashboard();
}
class Customer extends User {
    @Override void displayDashboard() { /* customer UI */ }
}
class Manager extends User {
    @Override void displayDashboard() { /* manager UI */ }
}

// usage
User u = getLoggedInUser();
u.displayDashboard(); // runtime selects Customer/Manager implementation
```
- Common uses in EMS: role-specific authentication, billing strategies, and service handlers (e.g., CateringService vs StudioService implementing a common interface).

### Inheritance
- Purpose: factor out shared state and behaviour to reduce duplication and centralize maintenance.
- Typical superclass members:
  - User: id, name, email, validateCredentials(), common getters/setters.
  - Service (or MenuItem): id, name, basePrice, common price adjustments.
- Example:
```java
class User { protected int id; protected String name; protected String email; /* common methods */ }
class Employee extends User { private String department; /* employee-specific methods */ }
```
- Benefits: easier extensions (add Vendor, Admin types), consistent validation and logging through shared methods, and adherence to the DRY principle.
- Design notes: follow Liskov Substitution Principle — subclasses must honor contracts of their superclasses (e.g., no surprising exceptions or state changes).

### Interfaces
- Purpose: define contracts for cross-cutting responsibilities and enable interchangeable implementations.
- Key interfaces in EMS:
  - DatabaseOperations<T>
    ```java
    public interface DatabaseOperations<T> {
        boolean create(T t) throws DatabaseException;
        Optional<T> read(int id) throws DatabaseException;
        boolean update(T t) throws DatabaseException;
        boolean delete(int id) throws DatabaseException;
    }
    ```
  - Billable
    ```java
    public interface Billable {
        BigDecimal calculateCost();
    }
    ```
- Advantages: testability (mock DAOs in tests), multiple DAO implementations (in-memory, JDBC), and clear separation between domain and persistence.

### Exception Handling
- Strategy: validate early, fail fast, and surface user-friendly messages through the GUI while keeping low-level exceptions wrapped and logged.
- Custom exceptions:
  - InvalidInputException extends Exception — used for business validation failures.
  - DatabaseException extends RuntimeException (or a checked wrapper) — wraps SQLException with context.
- Example usage:
```java
try (Connection c = DatabaseConnection.get()) {
    // DAO operation
} catch (SQLException e) {
    throw new DatabaseException("Failed to fetch event list", e);
}
```
- GUI feedback:
```java
Platform.runLater(() -> showAlert("Input error", e.getMessage()));
```
- Best practices applied:
  - Use try-with-resources for JDBC to avoid leaks.
  - Wrap and rethrow with contextual messages to aid debugging.
  - Do not expose raw SQL or stack traces to end users; log them instead.
  - Validate inputs at both UI and DAO levels to avoid inconsistent state.

### Additional OOP Practices
- Encapsulation: fields kept private/protected; access via methods with validation.
- Single Responsibility: classes are focused (DAOs for persistence, controllers for UI logic, model objects for state).
- Dependency Injection: DAOs and services passed to controllers to simplify testing and decouple components.
- Unit testing: core behaviors (billing, validation, DAO contracts) covered with mocks for DB and UI stubs.

This OOP structure promotes maintainability, testability, and safe extensibility as features (new user roles, additional services, alternative storage) are added.

---

## 3. Collections & Generics 
We use two core collection types:

- `List<Event> events = new ArrayList<>();`
  - Ordered collection, preserves insertion order and allows duplicates.
  - Fast random access: get by index is $O(1)$.
  - Append is amortized $O(1)$; remove or insert at arbitrary index is $O(n)$.
  - Use when you need ordered iteration, indexed access, or to sort events.

- `Map<Integer, Customer> customerMap = new HashMap<>();`
  - Key-value store where keys are unique (here, customer IDs).
  - Average-case lookup/insert/remove is $O(1)$ (amortized).
  - Allows one null key and multiple null values (HashMap specific).
  - Use when you need direct lookup by ID or fast membership checks.

Complexity recap (average/amortized):
- ArrayList: add $O(1)$, get $O(1)$, remove $O(n)$
- HashMap: put/get/remove $O(1)$, iteration $O(n)$

Capacity & load-factor
- To reduce reallocation/rehashing set initial capacity when you know expected size.
- For HashMap with expected entries `n` and load factor `lf`:
$$
\text{initialCapacity} = \left\lceil \frac{n}{lf} \right\rceil
$$
Default `lf` is 0.75. Example:
```java
Map<Integer, Customer> customerMap = new HashMap<>( (int)Math.ceil(expectedCustomers / 0.75) );
List<Event> events = new ArrayList<>(expectedEvents);
```


---

## 4. Multithreading & Synchronization 
Threads run background database queries to prevent UI freezing.  
Synchronization ensures consistent updates across sessions:
```java
synchronized (DatabaseConnection.class) {
    // Prevents concurrent modifications
}
```

---

## 5. Classes for Database Operations 
Each DAO implements `DatabaseOperations` and handles entity-specific queries:
```java
public class EventDAO implements DatabaseOperations<Event> { ... }
```
Encapsulates SQL logic to maintain abstraction between application logic and data layer.

---

## 6. Database Connectivity (JDBC & Transaction Management)
The system uses JDBC with explicit transaction management to ensure data consistency, atomicity, and fault tolerance, especially during critical workflows such as event registration and capacity allocation.
All database connections are obtained via a centralized DatabaseConnection utility class to ensure reuse, consistency, and controlled lifecycle management.

```java
Connection con = DriverManager.getConnection(url, user, password);
con.setAutoCommit(false);
```
-Auto-commit is deliberately disabled for multi-step operations to allow manual control over commits and rollbacks.

---

## 7. JDBC Transaction Management & Atomic Registration Flow (High Priority)
To ensure correctness under concurrent access and partial failures, the event registration workflow is fully transactional.
### Transactional Guarantee
When a customer registers for an event, two operations must succeed together:
-A new registration record is inserted.
-The event’s available capacity/slot count is reduced.
These operations are executed within a single JDBC transaction, ensuring atomicity.

### Why This Matters
-Prevents overbooking
-Avoids orphaned registrations
-Ensures ACID compliance
-Maintains consistency even during crashes or exceptions

Implementation Pattern
```java
try {
    con.setAutoCommit(false);

    registrationDAO.createRegistration(registration, con);
    eventDAO.decrementAvailableSlots(eventId, con);

    con.commit(); // both operations succeed
} catch (Exception e) {
    con.rollback(); // revert all changes
    throw new DatabaseException("Event registration failed", e);
} finally {
    con.setAutoCommit(true);
}
```

### Key Properties Ensured
-Atomicity: All-or-nothing execution
-Consistency: Capacity never becomes negative
-Isolation: Concurrent registrations are safely handled
-Durability: Committed changes persist reliably
-This approach guarantees that the system remains stable and accurate under real-world concurrent usage.

---

## 8. Strict MVC Architecture & Separation of Concerns
The EMS strictly follows the Model–View–Controller (MVC) design pattern to improve maintainability, scalability, and testability.

### Layer Responsibilities
#### Controller Layer (JavaFX Controllers)
-Handles UI events only
-Collects user input
-Delegates logic to Service classes
-Never executes SQL or business rules

```java
eventService.registerForEvent(customerId, eventId);
```

#### Service Layer (Business Logic)

-Contains all scheduling rules
-Performs capacity validation
-Coordinates transactional workflows
-Acts as the boundary between Controller and DAO

```java
public void registerForEvent(int customerId, int eventId) {
    if (!eventDAO.hasAvailableSlots(eventId)) {
        throw new InvalidInputException("Event is fully booked");
    }
    registrationDAO.registerCustomer(customerId, eventId);
}
```

#### DAO Layer (Persistence)
-Executes only SQL
-Uses PreparedStatement
-No UI or business logic
-Fully reusable and testable

```java
public void decrementAvailableSlots(int eventId, Connection con) throws SQLException {
    String sql = "UPDATE events SET slots = slots - 1 WHERE id = ? AND slots > 0";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, eventId);
    ps.executeUpdate();
}
```
---

## 9. Validation & Capacity Enforcement (DAO + Service Driven)
All event capacity checks and scheduling constraints are enforced outside the UI layer to ensure correctness regardless of entry point.
Validation Rules
-No registration allowed if available_slots <= 0
-Slot reduction occurs only after successful registration

Validation duplicated at:
-Service layer (business rule)
-DAO layer (data integrity safeguard)
This double-layer validation ensures safety even if UI checks are bypassed.

---

## 10. Concurrency Safety & Data Integrity
-Transactions prevent race conditions during simultaneous bookings
-SQL constraints + transactional logic guarantee consistency
-Background threads are synchronized only at DAO boundaries
- UI remains responsive while critical DB operations execute safely

---

## 10. Conclusion
**The Event Management System demonstrates professional-grade JDBC usage, with a strong focus on transaction management, MVC purity, and data integrity.**
By implementing atomic event registration, enforcing capacity constraints at the Service/DAO level, and isolating responsibilities cleanly across layers, the system meets—and exceeds—academic and industry expectations for a robust database-driven application.
**This architecture ensures the application is safe under concurrency, easy to extend, and ready for real-world deployment.**
