# SlotBook – Appointment Scheduling System

## Project Overview
SlotBook is a web-based appointment scheduling application developed using Java, JSP, Servlets, JDBC, and MySQL. It provides a platform for customers to book appointments with doctors and manage their bookings.

The application supports three types of users: Customers, Doctors, and Admins. Each user has different access and functionalities based on their role.

## Features
### Customer
- Customer registration and login.
- View available doctors and their specializations.
- Book appointments by selecting a service, date, and time.
- View personal appointment details and booking status.
- Cancel pending appointments.

### Doctor
- Doctor login.
- View personal profile and availability details.
- View appointments assigned to the logged-in doctor.

### Admin
- Admin login.
- View all customer appointments.
- Approve or reject pending appointment requests.
- Manage appointment statuses.

## Technologies Used

- Java
- JSP and Servlets
- JDBC
- MySQL
- HTML and CSS
- Apache Tomcat 9
- Eclipse IDE

## Project Structure

```text
SlotBook/
│
├── src/
│   └── com.slotbook/
│       ├── dao/       - Database operations
│       ├── model/     - Data classes
│       ├── servlet/   - Request handling
│       └── util/      - Database connection
│
├── WebContent/
│   ├── css/
│   ├── WEB-INF/
│   └── JSP Pages
│
├── database/
│   └── slotbook_db.sql
│
└── README.md
```

## Database Setup

1. Open MySQL Workbench.
2. Create a database named `slotbook_db`.
  CREATE DATABASE slotbook_db;
  USE slotbook_db;
3. Create the following tables:
* `users`
* `providers`
* `appointments`

#### Users Table
Stores customer and admin account details.

```sql
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'CUSTOMER'
);
```

#### Providers Table
Stores doctor details, specializations, availability, and login credentials.

```sql
CREATE TABLE providers (
    provider_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    available_days VARCHAR(100),
    available_time VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);
```

#### Appointments Table
Stores appointment details and maintains relationships with customers and doctors using foreign keys.

```sql
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    provider_id INT NOT NULL,
    service_name VARCHAR(100) NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (provider_id) REFERENCES providers(provider_id)
);
```



4. Add doctor and admin login details.
   
Database Relationships
- One customer can book multiple appointments.
- One doctor can have multiple appointments.
- Each appointment belongs to one customer and one doctor.
- Admin accounts are stored in the users table with the ADMIN role.

Update the database username and password in `DBConnection.java` according to your MySQL configuration.

## How to Run

1. Clone or download this repository.
2. Import the project into Eclipse.
3. Create the MySQL database and tables.
4. Configure the database connection.
5. Add Apache Tomcat 9 to Eclipse.
6. Run the project on the server.
7. Open `http://localhost:8080/SlotBook/` in your browser.

## Concepts Used

- Object-Oriented Programming (OOP)
- Java Servlets and JSP
- JDBC database connectivity
- DAO pattern
- Session management
- CRUD operations
- SQL joins

## Author

**Akhila Cuddapah**

- GitHub: https://github.com/AkhilaCuddapah
- LinkedIn: https://www.linkedin.com/in/akhila-cuddapah/
