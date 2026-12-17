# DevConnect

Group A implementation for the DevConnect Spring Boot lab.

## Setup

Requirements:

- Java 17
- Maven or the included `mvnw`
- PostgreSQL

Create a PostgreSQL database named `devconnecta`, then run:

```bash
export DB_URL='jdbc:postgresql://localhost:5432/devconnecta'
export DB_USERNAME='adnan'
export DB_PASSWORD='<local-database-password>'
./mvnw spring-boot:run
```

The application runs at `http://localhost:8080`. Database credentials are read from environment variables and are not stored in source control.

## API endpoints

### Developers

| Method  | Endpoint                                  | Purpose                      |
| ------- | ----------------------------------------- | ---------------------------- |
| `POST`  | `/api/v1/developers`                      | Create a developer           |
| `GET`   | `/api/v1/developers`                      | List developers              |
| `GET`   | `/api/v1/developers/{id}`                 | Retrieve a developer         |
| `PUT`   | `/api/v1/developers/{id}`                 | Fully replace a developer    |
| `PATCH` | `/api/v1/developers/{id}`                 | Partially update a developer |
| `GET`   | `/api/v1/developers/search?skill={skill}` | Search developers by skill   |

Developer create/full-update fields:

- `name`: required string, 2-100 characters
- `email`: required valid email
- `phoneNumber`: required E.164 phone number
- `bio`: required string, maximum 2000 characters
- `githubUrl`: optional valid URL
- `linkedInUrl`: optional valid URL
- `yearsOfExperience`: required number from 0-60
- `skills`: full-update skill name list

Developer response fields:
`id`, `name`, `email`, `bio`, `yearsOfExperience`, `githubUrl`, `linkedinUrl`, `skills`, `activeProjectCount`, `createdAt`, `updatedAt`.

PATCH omission leaves fields unchanged. Explicit `null` is rejected for `name`, `email`, `phoneNumber`, `bio`, and `yearsOfExperience`. Explicit `null` clears `githubUrl`, `linkedInUrl`, or `skills`.

### Projects

| Method  | Endpoint                                | Purpose                                              |
| ------- | --------------------------------------- | ---------------------------------------------------- |
| `POST`  | `/api/v1/projects`                      | Create a project                                     |
| `GET`   | `/api/v1/projects`                      | List projects                                        |
| `GET`   | `/api/v1/projects/{id}`                 | Retrieve a project                                   |
| `PUT`   | `/api/v1/projects/{id}`                 | Fully replace a project                              |
| `PATCH` | `/api/v1/projects/{id}`                 | Partially update a project                           |
| `GET`   | `/api/v1/projects/search?skill={skill}` | Search projects by technology skill                  |
| `GET`   | `/api/v1/projects/developers/{id}`      | Retrieve projects owned by or containing a developer |

Project create/full-update fields:

- `projectTitle`: required string
- `description`: required string
- `ownerId`: required existing developer ID
- `githubUrl`: optional valid URL
- `techStack`: optional skill name list

Project response fields:
`id`, `projectTitle`, `description`, `ownerId`, `ownerName`, `githubUrl`, `techStack`, `createdAt`.

PATCH omission leaves fields unchanged. Explicit `null` is rejected for `projectTitle`, `description`, and `ownerId`. Explicit `null` clears `githubUrl` or `techStack`.

## Verification performed

- Maven build and Spring application context pass.
- Developer and project create, retrieve, list, full update, and partial update requests pass.
- Matching and nonmatching skill searches return the expected `200` and `404` responses.
- Projects-by-developer lookup uses owner and membership relationships.
- Unknown IDs return `404`.
- Duplicate developers return `409`.
- PostgreSQL rows were verified directly.
- Records remained available after stopping and restarting the application.
- Response JSON was reviewed to confirm server-managed IDs/timestamps and no recursive persistence entities are exposed.

## Known incomplete work

No known incomplete work in the required Developer and Project modules.
