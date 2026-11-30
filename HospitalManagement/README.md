# Hospital Management System

A full-stack mini project built with Java 17, Spring Boot, Spring Data JPA, MySQL, HTML5, Bootstrap 5 and Vanilla JavaScript.

## Features

- Add, list, get by ID, update and delete patient records
- Validate patient age (0–120), required fields and gender
- Filter by admission date range
- Search by ailment (case-insensitive partial match)
- Search by assigned doctor (case-insensitive exact match)
- Patient count grouped by assigned doctor
- JSON error responses for validation, missing records and invalid filters
- Responsive browser-based interface

## Requirements

- JDK 17 or later
- Maven 3.6+ (or use Eclipse's embedded Maven)
- MySQL 8+
- Eclipse IDE (or another Java IDE)
- Internet connection for the Bootstrap CDN on the frontend

## Database setup

You can let the application create the database automatically using `createDatabaseIfNotExist=true`, or run:

```sql
CREATE DATABASE hospital_db;
```

Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Update the username if it is not `root`.

The JPA setting `spring.jpa.hibernate.ddl-auto=update` creates/updates the `Patients` table from the entity mapping.

## Run in Eclipse

1. Extract the ZIP file.
2. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `HospitalManagement` folder and import `pom.xml`.
4. Wait for Maven dependencies to download.
5. Edit `application.properties` with your MySQL password.
6. Right-click `HospitalManagementApplication.java` → **Run As → Java Application** (or Spring Boot App if Spring Tools is installed).
7. Open `http://localhost:8080` in a browser.

## Run from terminal

From the project root:

```bash
mvn spring-boot:run
```

Then open `http://localhost:8080`.

## REST API endpoints

Base URL: `http://localhost:8080/api/v1/patients`

| Method | Endpoint | Purpose | Success |
|---|---|---|---|
| POST | `/api/v1/patients` | Create patient | 201 |
| GET | `/api/v1/patients` | List all patients | 200 |
| GET | `/api/v1/patients/{patientId}` | Get patient by ID | 200 |
| PUT | `/api/v1/patients/{patientId}` | Update patient | 200 |
| DELETE | `/api/v1/patients/{patientId}` | Delete patient | 204 |
| GET | `/api/v1/patients/reports/admissions?start=2026-01-01&end=2026-12-31` | Admission date report | 200 |
| GET | `/api/v1/patients/reports/ailment?ailment=fever` | Ailment search | 200 |
| GET | `/api/v1/patients/reports/doctor?doctor=Dr.%20Kumar` | Doctor search | 200 |
| GET | `/api/v1/patients/reports/doctor-counts` | Patient count by doctor | 200 |

## Sample JSON body

Use this body for POST and PUT requests:

```json
{
  "patientName": "Ravi Kumar",
  "age": 35,
  "gender": "Male",
  "admissionDate": "2026-11-20",
  "ailment": "Fever",
  "assignedDoctor": "Dr. Kumar"
}
```

## Test with Postman

1. Start the Spring Boot application.
2. Send the sample JSON to `POST http://localhost:8080/api/v1/patients`.
3. Call `GET http://localhost:8080/api/v1/patients` to view saved records.
4. Use the report endpoints above to test filtering.
5. Test invalid age values and a non-existing ID to see error responses.

## Project structure

```text
HospitalManagement/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/hospital/hospitalmanagement/
        │   ├── HospitalManagementApplication.java
        │   ├── controller/PatientController.java
        │   ├── dto/PatientDTO.java
        │   ├── entity/Patient.java
        │   ├── exception/
        │   │   ├── GlobalExceptionHandler.java
        │   │   └── ResourceNotFoundException.java
        │   ├── repository/PatientRepository.java
        │   └── service/
        │       ├── PatientService.java
        │       └── impl/PatientServiceImpl.java
        └── resources/
            ├── application.properties
            └── static/
                ├── index.html
                ├── css/style.css
                └── js/app.js
```

## Notes

- Keep your MySQL password local; do not commit real credentials to GitHub.
- Bootstrap is loaded from a CDN, so the browser needs internet access for styling.
- The project has been assembled as a starter implementation. Run it in your environment and verify database credentials and Maven dependency downloads before your lab demonstration.
