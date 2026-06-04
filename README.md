# Music Catalogue

A web app for browsing, adding, editing, and deleting musical artists and their respective albums.

Built with **Spring Boot** (backend) and **Vue** (frontend).

---

## Project Structure

```
internet-technologies-2026/
├── backend/          Spring Boot REST API
├── frontend/         Vue 3 + TypeScript SPA
└── dump.sql          MySQL database dump
```

---

## Database

### Tables

**`artist`** - `id`, `name`, `genre`, `country`, `formed_year`, `bio`

**`album`** - `id`, `title`, `release_year`, `cover_url`, `description`, `artist_id` (FK -> artist)

**Relation:** One-to-many, cascade delete

### Import into MySQL (production)

```bash
mysql -u root -p -e "CREATE DATABASE music_catalogue CHARACTER SET utf8mb4;"
mysql -u root -p music_catalogue < dump.sql
```

---

## Backend (Spring Boot)

### Requirements
- Java 21+
- Maven 3.8+

### Run in dev mode (H2 file database, data auto-seeded)

```bash
cd backend
mvn spring-boot:run
```

API runs on `http://localhost:8080`.  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/musiccatalogue`).

### Switch to MySQL (production profile)

```bash
# set environment variables
DB_URL=jdbc:mysql://localhost:3306/music_catalogue?serverTimezone=UTC 
DB_USERNAME=root 
DB_PASSWORD=yourpassword
# then
mvn spring-boot:run "-Dspring-boot.run.profiles=prod"
```

### REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/artists` | List all artists (optional `?search=` or `?genre=`) |
| GET | `/api/artists/genres` | List distinct genres |
| GET | `/api/artists/{id}` | Get artist with albums |
| POST | `/api/artists` | Create artist |
| PUT | `/api/artists/{id}` | Update artist |
| DELETE | `/api/artists/{id}` | Delete artist (cascades albums) |
| GET | `/api/albums` | List all albums (optional `?artistId=` or `?search=`) |
| GET | `/api/albums/{id}` | Get single album |
| POST | `/api/albums` | Create album |
| PUT | `/api/albums/{id}` | Update album |
| DELETE | `/api/albums/{id}` | Delete album |

---

## Frontend (Vue)

### Requirements
- Node 18+ with Bun (or npm/pnpm)

### Install & run

```bash
cd frontend
bun install        # or: npm install
bun run dev        # or: npm run dev
```

App runs on `http://localhost:5173`. API calls are proxied to `localhost:8080` automatically via Vite.

### Build for production

```bash
bun run build
```

Output goes to `frontend/dist/`.

---
