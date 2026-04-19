# Crime Management and Public Safety Alert System

This is a comprehensive Java Mini-Project demonstrating Core Java, Object-Oriented Programming (OOP), Custom Data Structures, Algorithms, GUI (Swing), and Web (Servlets/JSP) with a MySQL database.

## 🚀 Features
1. **Admin / Police Dashboard (Swing):** 
   - View, add, and assign crime cases.
   - Sort cases by priority.
   - Background triage via Priority Queues.
2. **Public Crime Reporting (Swing):**
   - Simple form for public members to report suspicious activity.
3. **Public Safety Alerts (Web/JSP):**
   - Web interface showing active case alerts to the public.
4. **Algorithmic Integrations:**
   - Quick Sort, Binary Search, Breadth-First Search (Graph), HashMaps, Priority Queues.

---

## 🛠️ Tech Stack
* **Language:** Java (Core)
* **GUI / View:** Java Swing, JSP & Servlets
* **Database:** MySQL
* **Database Connectivity:** JDBC (Data Access Object Pattern)

---

## 📝 VIVA PREPARATION (Important Details)

### 1. Modules Explanation
* **Model Layer (`model`):** Defines real-world entities (`Case`, `Officer`, `Report`, `Criminal`) as Java objects.
* **DAO Layer (`dao`):** Contains the JDBC logic to communicate with the MySQL database. Separates data retrieval from business logic.
* **Service Layer (`service`):** Contains business logic. Acts as a bridge between DAOs, Algorithms, and the UI.
* **Algorithms Layer (`algorithms`):** Custom implementations of standard algorithms operating on our module data.
* **GUI Layer (`gui`):** Desktop application forms built with Java Swing.
* **Web Layer (`web`):** Servlets and JSP handling HTTP requests for the web browser alert system.

### 2. OOP & Core Java Use Cases
1. **Classes, Objects, Methods, Constructors:** Extensively used in the `model` package (e.g., `model.Case.java`).
2. **Inheritance & Abstract Classes / Interfaces:** The GUI components inherit from `javax.swing.JFrame` (e.g., `public class Dashboard extends JFrame`). `Case` implements the `Comparable<Case>` interface.
3. **Method Overloading / Overriding:** 
   - *Overloading:* Empty constructor `public Case()` vs parameterized `public Case(int id, ...)` in `model.Case`.
   - *Overriding:* The `toString()` and `compareTo()` methods overridden in model classes. `doGet()` overridden in Servlets.
4. **Multithreading:** Used in `service.CaseService.java` (`startAutoQueuePoller()`) which spawns a background `Thread` sleeping and polling queues for assignments.
5. **Exception Handling:** Handled in `DBUtil.java` and DAOs to catch `SQLException` or `ClassNotFoundException`.

### 3. Application of Algorithms
* **Sorting (Quick Sort):** 
  * *Where:* `algorithms.Sorting.java` and `Dashboard.java`.
  * *Why:* To continuously view the most critical cases first by sorting the priority integer descending. Quick sort was chosen for its O(N log N) average efficiency.
* **Searching (Binary Search & HashMap):**
  * *Where:* `algorithms.Searching.java`.
  * *Why:* When needing to find a case by its ID quickly. HashMap provides O(1) lookup speed, which is great for instant checks.
* **Graph (BFS):**
  * *Where:* `algorithms.Graph.java` and `service.CriminalService.java`.
  * *Why:* Used to map networks between known criminals (Criminal A knows Criminal B). Breadth-First Search allows us to track connections effectively.
* **Queue / Priority Queue:**
  * *Where:* `algorithms.QueueSystem.java`, `algorithms.PriorityQueueSystem.java`.
  * *Why:* For case distribution. High-priority crimes bypass exactly into the `PriorityQueue` so the background thread processes them instantly over normal cases in the standard `Queue`.

### 4. Application using Servlets, JSP, JDBC
* JDBC is implemented through the DAOs.
* The application runs `PublicAlertsServlet.java` which directs traffic to `alerts.jsp` fulfilling the syllabus requirement for a complete full-stack scope.

---

## ⚙️ How to Run

1. **Database:**
   - Execute `schema.sql` in your local MySQL instance using phpMyAdmin or MySQL Workbench.
   - Ensure the user credentials match in `utils/DBUtil.java`. (Default is `root` with no password on `localhost:3306`).
2. **Compile Application:**
   - Add the MySQL JDBC Connector `jar` to your IDEclasspath.
   - To run the **Desktop App**, execute the `main` method in `gui.MainApp.java`.
3. **Web Run (Optional for Servlets):**
   - Pack the project onto an Apache Tomcat Server to serve the mapped `/alerts` Servlet if assessing the web portion.
