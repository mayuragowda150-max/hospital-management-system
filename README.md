# Hospital Management System

**Live Project:** https://hospital-management-system-production-68ab63e7.up.railway.app/

A web-based Hospital Management System developed using Spring Boot, MySQL, HTML, CSS, Bootstrap, and JavaScript. The application allows users to add, view, update, delete, and manage patient records through a simple and user-friendly interface.

## Features

- Add new patient records.
- View all patient records.
- Update existing patient details.
- Delete patient records.
- Enter patient name, age, gender, and admission date.
- Select the assigned doctor from the available list.
- Select the patient's department.
- Record patient ailments.
- Validate patient details before saving.
- Restrict patient age between 0 and 120.
- Search and generate reports by admission date.
- Search patients by ailment.
- Search patients by assigned doctor.
- Display doctor-wise patient counts.
- Display department-wise patient counts.
- Display continuous row numbers even after deleting patients.
- Responsive and user-friendly interface.

## Technologies Used

**Frontend**
- HTML5
- CSS3
- Bootstrap 5
- JavaScript
- Fetch API

**Backend**
- Java
- Spring Boot 3.5.6
- Spring Data JPA
- Hibernate
- REST API

**Database**
- MySQL

**Tools**
- Maven
- MySQL Workbench
- Git and GitHub
- Railway (Deployment)

## Project Architecture

The project follows a layered architecture:

1. **Controller Layer:** Handles HTTP requests and REST API endpoints.
2. **Service Layer:** Contains the business logic and patient management operations.
3. **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
4. **Entity Layer:** Represents the patient database table.
5. **DTO Layer:** Transfers patient data between the frontend and backend.
6. **Frontend Layer:** Provides the user interface using HTML, CSS, Bootstrap, and JavaScript.

## REST API Endpoints

**Base URL:**

```text
https://hospital-management-system-production-68ab63e7.up.railway.app/api/v1/patients
```

| Operation | HTTP Method | Endpoint |
|---|---|---|
| Add Patient | POST | `/` |
| Get All Patients | GET | `/` |
| Get Patient by ID | GET | `/{id}` |
| Update Patient | PUT | `/{id}` |
| Delete Patient | DELETE | `/{id}` |

### Report Endpoints

| Operation | HTTP Method | Endpoint |
|---|---|---|
| Search by Admission Date | GET | `/reports/admissions?start={start}&end={end}` |
| Search by Ailment | GET | `/reports/ailment?ailment={ailment}` |
| Search by Doctor | GET | `/reports/doctor?doctor={doctor}` |
| Doctor-wise Patient Count | GET | `/reports/doctor-count` |
| Department-wise Patient Count | GET | `/reports/department-count` |

## Database Configuration

The application uses MySQL as its relational database.

To configure the database locally:

1. Install MySQL Server.
2. Create a database named `hospital_db`.
3. Configure the database connection in `application.properties` using your local database credentials.
4. Run the Spring Boot application.

For deployment, database connection details are configured using Railway environment variables.

**Note:** Do not commit actual database passwords or other sensitive credentials to GitHub.

## How to Run the Project Locally

### Prerequisites

- Java JDK 21
- Maven
- MySQL Server
- Git
  
### Project Folder Structure
<img width="1536" height="1024" alt="image" src="https://github.com/user-attachments/assets/68f9ee28-f043-42eb-844a-460f94a944f6" />

### Steps

1. Clone the repository:

```bash
git clone https://github.com/SharathNK457/Hospital-Management-System.git
```

2. Open the project folder in your IDE.

3. Create the MySQL database:

```sql
CREATE DATABASE hospital_db;
```

4. Configure your local database connection in `application.properties`.

5. Run the main Spring Boot application:

```text
HospitalManagementApplication.java
```

6. Open the application in your browser:

```text
http://localhost:8081/
```

## Screenshots
<img width="457" height="861" alt="ADD PATIENT" src="https://github.com/user-attachments/assets/5280b99e-4fc7-40ef-8f6a-96df2af41e10" />
<img width="1920" height="1080" alt="BY DOCTOR" src="https://github.com/user-attachments/assets/b78a0350-529e-4d57-b8f6-0fee44af1aca" />
<img width="1103" height="817" alt="PATIENT RECORDS" src="https://github.com/user-attachments/assets/dcc74aa1-39f1-4e51-ab0d-4e596eda979e" />




### Application UI

#### 1. Add Patient

<!-- Add your Add Patient screenshot here -->

#### 2. View Patients

<!-- Add your View Patients screenshot here -->

#### 3. Update and Delete Patient

<!-- Add your Update and Delete screenshot here -->

#### 4. Patient Reports

<!-- Add your Reports screenshot here -->

### Postman API Testing

#### 1. Get All Patients

#### 2. Get Patient by ID

#### 3. Add Patient (POST)

#### 4. Update Patient (PUT)

#### 5. Delete Patient (DELETE)

## Deployment

The application is deployed using **Railway**.

- **Live Application:** https://hospital-management-system-production-68ab63e7.up.railway.app/
- **Backend:** Spring Boot
- **Database:** Railway MySQL
- **Source Code:** https://github.com/mayuragowda150-max/hospital-management-system.git

## GitHub Repository

https://github.com/mayuragowda150-max/hospital-management-system.git

## Author

**MAYURA**

- GitHub: https://github.com/mayuragowda150-max

---

*This project was developed as an academic mini project to demonstrate full-stack web development, REST API development, database integration, and CRUD operations using Spring Boot and MySQL.*
