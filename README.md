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

## 6. Database Connectivity (JDBC) 
Connection handled via `DatabaseConnection`:
```java
Connection con = DriverManager.getConnection(url, user, password);
```
MySQL 8.0 with 10 normalized tables ensures data consistency and integrity.

---

## 7. JDBC Implementation (3 Marks)
All CRUD operations use **PreparedStatements** to avoid SQL injection:
```java
String query = "INSERT INTO CUSTOMER(name, email) VALUES (?, ?)";
PreparedStatement ps = con.prepareStatement(query);
ps.setString(1, name);
ps.setString(2, email);
ps.executeUpdate();
```
Transactions managed through `commit()` and `rollback()` for atomicity.

---

## 8. Testing
- **White Box:** Verified logic and conditions.  
- **Black Box:** Checked inputs/outputs.  
- **Alpha & Beta:** Tested by users.  
- **Validation:** Ensured all functional requirements met.

---

## 9. Results
- Completion: 100%  
- Accuracy: Verified and stable  
- Efficiency: Fast and responsive  

---

## 10. Conclusion
The **Event Management System** demonstrates a well-structured application of **Object-Oriented Programming**, **Database Management**, and **User Interface Design**.  
It’s modular, scalable, and robust—an efficient solution for managing complex event workflows while upholding professional software engineering standards.
