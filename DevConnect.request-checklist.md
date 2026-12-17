# DevConnect API Request Checklist

Base URL: `http://localhost:8080`

Use the recorded IDs from create responses below. Replace placeholders in braces.

## Developer checks

- [ ] `POST /api/v1/developers`
  - Body: `name`, `email`, `phoneNumber`, `bio`, `githubUrl`, `linkedInUrl`, `yearsOfExperience`
  - Expected: `201` with a developer response DTO
- [ ] `GET /api/v1/developers/{id}`
  - Expected: `200` for the created ID
- [ ] `GET /api/v1/developers`
  - Expected: `200` list
- [ ] `PUT /api/v1/developers/{id}`
  - Body: all required developer fields plus `skills`
  - Expected: `200`; ID and timestamps remain server-managed
- [ ] `PATCH /api/v1/developers/{id}`
  - Body: `{ "bio": "Patched bio" }`
  - Expected: `200`; other fields remain unchanged
- [ ] `GET /api/v1/developers/search?skill=Java`
  - Expected: `200` when a developer has the Java skill
- [ ] `GET /api/v1/developers/search?skill=NoSuchSkill`
  - Expected: `404`
- [ ] Repeat the original create email or phone
  - Expected: `409`
- [ ] `GET /api/v1/developers/999999`
  - Expected: `404`

## Project checks

- [ ] `POST /api/v1/projects`
  - Body: `projectTitle`, `description`, `ownerId`, `githubUrl`, `techStack`
  - Expected: `201` with a project response DTO
- [ ] `GET /api/v1/projects/{id}`
  - Expected: `200` for the created ID
- [ ] `GET /api/v1/projects`
  - Expected: `200` list
- [ ] `PUT /api/v1/projects/{id}`
  - Body: all project fields and `techStack`
  - Expected: `200`; ID and `createdAt` remain server-managed
- [ ] `PATCH /api/v1/projects/{id}`
  - Body: one permitted field, for example `{ "description": "Patched description" }`
  - Expected: `200`; other fields remain unchanged
- [ ] `GET /api/v1/projects/search?skill=Java`
  - Expected: `200` when a project uses Java
- [ ] `GET /api/v1/projects/search?skill=NoSuchSkill`
  - Expected: `404`
- [ ] `GET /api/v1/projects/developers/{developerId}`
  - Expected: `200` for projects owned by or containing the developer
- [ ] `GET /api/v1/projects/999999`
  - Expected: `404`

## Database and restart checks

- [ ] Query PostgreSQL and confirm created/updated developer and project rows.
- [ ] Stop and restart Spring Boot.
- [ ] Retrieve the same developer and project IDs and confirm values persist.
- [ ] Confirm response JSON contains DTO fields only and no nested entity graphs or recursive relationships.
