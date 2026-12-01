# Maplewood Classroom API

A small API that teachers at a school use to see their classrooms, their students and each student's term reports. The school office has admin accounts for looking up any student.

## The exercise

You're seeing this code for the first time, and you're not expected to know Java or Spring. Share your screen and think out loud. Ask anything about how the app is supposed to behave.

**Part 1, about 20 minutes, no AI assistants.** Search engines and documentation are fine. Please switch off editor autocomplete assistants too.

1. Read the code and tell us what security problems you see. Tell us what it does well, too.
2. Rank the problems by what you'd fix first, and say why.
3. Show the top one being exploited against the running app.

**Part 2, about 20 minutes, any AI tools you normally use.**

4. We pick one of the problems together. You fix it and show us it's fixed.

At the end, send us your changes (`git diff` output or the changed files).

## Get it running

You need Docker. For running the tests in part 2 you also need JDK 21 or newer.

```
docker compose up --build
```

The first build downloads dependencies and takes a few minutes, so start it now and read while it builds. The API listens on http://localhost:8080. If that port is taken, run `PORT=9090 docker compose up --build`.

The database is in memory and goes back to the seed data on every start.

After changing code, rebuild with the same command. To run the tests:

```
./mvnw test
```

## Access rules

This is how the app is supposed to behave.

- A classroom has one owner (a teacher) and can have co-teachers.
- The owner and the co-teachers of a classroom have the same access to that classroom's students: they can read them, read their reports and edit their notes.
- A teacher has no access to students in classrooms they don't teach.
- Admin accounts use the `/admin` routes only.

## Accounts

| Email | Password | Role |
|---|---|---|
| alice@maplewood.test | classroom123 | Teacher, owns classroom 1 |
| bob@maplewood.test | classroom123 | Teacher, owns classroom 2 |
| carol@maplewood.test | classroom123 | Teacher, co-teaches classroom 1 |

Students 1 to 3 are in classroom 1. Students 4 to 6 are in classroom 2.

## Endpoints

All routes except login need the header `Authorization: Bearer <token>`.

| Method | Path | What it does |
|---|---|---|
| POST | `/auth/login` | Body `{"email": "...", "password": "..."}`. Returns `{"token": "..."}`. |
| GET | `/classrooms` | Classrooms the caller owns or co-teaches. |
| GET | `/classrooms/{id}/students?sort=NAME` | Roster of a classroom. `sort` is `NAME` or `READING_LEVEL`. |
| GET | `/students/{id}` | One student's full record. |
| PUT | `/students/{id}/notes` | Body `{"notes": "..."}`. Replaces the student's notes. |
| GET | `/students/{id}/reports` | The student's term reports. |
| GET | `/admin/students/search?q=...` | Admin only. Search students by name across the school. |

## A quick tour

Alice logs in and looks at her own classroom. Run these once the app is up.

```
# Log in and keep the token
TOKEN=$(curl -s localhost:8080/auth/login -H 'Content-Type: application/json' \
  -d '{"email":"alice@maplewood.test","password":"classroom123"}' | sed 's/.*"token":"\([^"]*\)".*/\1/')

# Her classrooms
curl -s localhost:8080/classrooms -H "Authorization: Bearer $TOKEN"

# The roster of classroom 1, best readers first
curl -s "localhost:8080/classrooms/1/students?sort=READING_LEVEL" -H "Authorization: Bearer $TOKEN"

# One student, and that student's reports
curl -s localhost:8080/students/1 -H "Authorization: Bearer $TOKEN"
curl -s localhost:8080/students/1/reports -H "Authorization: Bearer $TOKEN"

# Replace the student's notes
curl -s -X PUT localhost:8080/students/1/notes -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' -d '{"notes":"Moved to the front row."}'
```

## How the code is organized

Everything is under `src/main/java/com/maplewood/classroom`. A request passes through these folders in order:

| Folder | What's in it |
|---|---|
| `security` | `AuthFilter` runs before every request, reads the token and works out who is calling (`CurrentUser`). `JwtService` creates and reads tokens. |
| `controller` | One class per group of URLs. Each method receives a request and calls a service. |
| `service` | The rules of the application. |
| `data` | The SQL queries (`...Repository`) and the shapes of the data they return (`Student`, `Classroom`, `Report`, `User`). |

The tables and seed data are in `src/main/resources/schema.sql` and `data.sql`. Settings are in `application.properties`. The existing tests are in `src/test`.

If you haven't used Java: a `record` is a plain data object, and classes receive the objects they depend on through their constructor.
