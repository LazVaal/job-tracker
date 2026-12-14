# Job Tracker

A small REST API for tracking job applications.
Java 17+, Spring Boot 4.1, Spring Data JPA, Bean Validation, H2 or MySQL.

## Run

Open the folder in IntelliJ IDEA and run `JobTrackerApplication`,
or with Maven installed:

    mvn spring-boot:run

To use MySQL (set DB_USER and DB_PASSWORD first):

    mvn spring-boot:run -Dspring-boot.run.profiles=mysql

## Test

    mvn test

## Endpoints

| Method | Path                    | Does            |
|--------|-------------------------|-----------------|
| GET    | /api/applications       | List all        |
| GET    | /api/applications/{id}  | Get one         |
| POST   | /api/applications       | Create          |
| PUT    | /api/applications/{id}  | Update          |
| DELETE | /api/applications/{id}  | Delete          |

Example requests are in `requests.http`.

## Structure

Controller (HTTP) -> Service (logic) -> Repository (database)

## Next

Filter by status: `GET /api/applications?status=MESSAGED`
