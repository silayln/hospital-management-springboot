# Hospital Management System (Spring Boot)

## Run
- Open the folder in IntelliJ IDEA (File > Open > select `pom.xml` > Open as Project)
- Run `HospitalManagementApplication`
- or from terminal: `mvn spring-boot:run`

Requirements: Java 17+, Maven (IntelliJ includes Maven).

## Entities & Relationships
| Relationship | Entities |
|---|---|
| One-to-Many / Many-to-One | Doctor (1) -> Patient (N) |
| One-to-One | Patient (1) <-> MedicalRecord (1) |

## H2 Console
http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:hospitaldb`
- User: `sa`, Password: (empty)

## Endpoints
| Method | URL | Description |
|---|---|---|
| GET | /api/doctors | List doctors (optional `?specialization=Cardiology`) |
| GET | /api/doctors/{id} | Get doctor with patient list |
| GET | /api/doctors/{id}/patients | Patients of a doctor |
| POST | /api/doctors | Create doctor |
| PUT | /api/doctors/{id} | Update doctor |
| DELETE | /api/doctors/{id} | Delete doctor (and its patients) |
| GET | /api/patients | List patients |
| GET | /api/patients/{id} | Get patient (with doctor + medical record) |
| POST | /api/patients | Create patient |
| PUT | /api/patients/{id} | Update patient |
| PUT | /api/patients/{id}/doctor/{doctorId} | Move patient to another doctor |
| PUT | /api/patients/{id}/medical-record | Create/update medical record |
| DELETE | /api/patients/{id} | Delete patient |
| GET | /api/medical-records | List medical records |
| GET | /api/medical-records/{id} | Get medical record |

## Sample requests (Postman, Body > raw > JSON)

POST /api/doctors
```json
{ "firstName": "Fatma", "lastName": "Aydin", "specialization": "Dermatology", "phone": "0536 000 11 22" }
```

POST /api/patients
```json
{ "firstName": "Burak", "lastName": "Koc", "nationalId": "56789012345", "birthDate": "1995-01-20", "gender": "Male", "doctorId": 4 }
```

PUT /api/patients/5/medical-record
```json
{ "bloodType": "A-", "allergies": "Dust", "chronicDiseases": "None", "notes": "First visit" }
```
