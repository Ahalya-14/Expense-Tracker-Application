# Expense Tracker REST API using Spring Boot and React

## Project Overview

The Expense Tracker is a full-stack web application designed to help users record, manage, and track their daily expenses.

The application uses **Spring Boot** to develop RESTful APIs, **MySQL** to store expense records, and **React** to build an interactive user interface.

Users can create expenses, view all recorded expenses, retrieve expenses by ID or category, update existing records, and delete expenses.

## Technologies Used

### Backend
- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- Maven
- Lombok
- REST API

### Frontend
- React
- JavaScript
- HTML
- CSS

### Database
- MySQL
- MySQL Workbench

### Development Tools
- Eclipse IDE
- Postman
- MySQL Workbench
- Git and GitHub

## Features

- Create and save expense records.
- Retrieve all expenses.
- Retrieve an expense using its unique ID.
- Retrieve expenses based on category.
- Update existing expense details.
- Delete an expense using its ID.
- Store and manage expense information in a MySQL database.

## Expense Details

Each expense record contains the following information:

| Field | Description |
|---|---|
| expenseId | Unique expense identifier (auto-generated) |
| title | Name of the expense |
| description | Description of the expense |
| amount | Expense amount |
| category | Expense category |
| paymentMode | Mode of payment |
| expenseDate | Date of the expense |
| merchantName | Name of the merchant |
| location | Location of the expense |

## REST API Endpoints

Base URL: `http://localhost:9999/expense`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new expense |
| GET | `/getExpenses` | Retrieve all expenses |
| GET | `/getExpense/{expenseId}` | Retrieve an expense by ID |
| GET | `/getExpense/cat/{category}` | Retrieve expenses by category |
| PUT | `/update/{expenseId}` | Update an existing expense |
| DELETE | `/del/{expenseId}` | Delete an expense |
| GET | `/hello` | Test API connectivity |

## Sample API Request

### Create Expense

**Method:** POST

**Endpoint:** `/expense/create`

**Request Body:**

```json
{
    "title": "Shopping",
    "description": "Clothes and accessories",
    "amount": 2500.00,
    "category": "Personal",
    "paymentMode": "UPI",
    "expenseDate": "2026-12-22",
    "merchantName": "Reliance Trends",
    "location": "Hyderabad"
}
```

The expense ID is generated automatically by the database.

### Retrieve All Expenses

**Method:** GET

**Endpoint:** `/expense/getExpenses`

### Retrieve Expense by ID

**Method:** GET

**Endpoint:** `/expense/getExpense/11`

### Retrieve Expenses by Category

**Method:** GET

**Endpoint:** `/expense/getExpense/cat/Food`

## Database Configuration

1. Create a MySQL database.
2. Configure the database connection in `application.properties`.
3. Provide your database name, username and password.

Example configuration:

```properties
server.port=9999

spring.datasource.url=jdbc:mysql://localhost:3306/expensetracker_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database credentials with your own.

## Project Structure

```text
ExpenseTracker/
│
├── backend/
│   ├── src/main/java/com/example/expensetracker/
│   │   ├── controller/
│   │   │   └── ExpenseController.java
│   │   │
│   │   ├── model/
│   │   │   └── ExpenseTracker.java
│   │   │
│   │   ├── repo/
│   │   │   └── ExpenseTrackerRepo.java
│   │   │
│   │   ├── service/
│   │   │   ├── ExpenseTrackerService.java
│   │   │   └── ExpenseTrackerServiceImpl.java
│   │   │
│   │   └── ExpenseTrackerApplication.java
│   │
│   └── src/main/resources/
│       └── application.properties
│
├── frontend/
│   └── React application files
│
└── README.md
```

*The structure above is a suggested full-stack repository organization.*

## How to Run the Application

### Backend – Spring Boot

1. Clone the repository.
2. Open the backend project in Eclipse.
3. Configure the MySQL database connection.
4. Update Maven dependencies.
5. Run the Spring Boot application.

The backend runs at:

`http://localhost:9999`

### Frontend – React

1. Navigate to the frontend directory.
2. Install the required dependencies.
3. Start the React development server.

For a Vite-based React project:

```bash
npm install
npm run dev
```

The React frontend communicates with the Spring Boot backend through REST API requests.

## API Testing

Postman is used to test the REST API endpoints, including:

- Creating expense records.
- Retrieving all expenses.
- Searching expenses by ID.
- Filtering expenses by category.
- Updating and deleting expense records.

## Future Enhancements

- Dashboard displaying total expenses.
- Monthly and yearly expense summaries.
- Expense filtering by date range.
- Expense analysis using charts and graphs.
- User authentication and authorization.
- Improved user interface and responsive design.

## Author

Developed as a Full Stack Development Project using Spring Boot, React and MySQL.
