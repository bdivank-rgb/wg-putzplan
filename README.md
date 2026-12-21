# WG Putzplan – Backend

A fair cleaning rotation for shared flats (WGs). Everyone sees their chores for the week,
ticks them off, and the plan rotates automatically every Monday.

🔗 **Live app:** https://wg-putzplan-frontend.vercel.app
🖥️ **Frontend repo:** https://github.com/bdivank-rgb/wg-putzplan-frontend

## Screenshots

| This week | Rotation |
|---|---|
| ![This week](docs/this-week.png) | ![Rotation](docs/rotation.png) |

## Features
- Create a WG and invite flatmates with an invite link / code
- Add chores, see "This week", a 4-week rotation preview and stats
- Tick off chores, rename or leave the WG
- **Edit week:** set who does which chore in a week (e.g. to match an existing plan) –
  the rotation then continues from that week

## Tech stack
- **Java 21, Spring Boot** (Spring Web, Spring Data JPA, Bean Validation)
- **MySQL** with Hibernate
- **Deployment:** Railway (backend + MySQL), Vercel (React frontend)
- Configuration via environment variables (no secrets in the code)

## Architecture
```
Controller  →  Service  →  Repository  →  MySQL
   (REST)     (business      (Spring
   + DTOs      logic)       Data JPA)
```
- DTOs with validation for all requests and responses
- Central error handling (`@RestControllerAdvice`) with clear JSON errors (400 / 404)
- CORS restricted to the frontend URL

## How the rotation works
Each week, every chore moves to the **next person** in the WG:

| Week | Kitchen | Bathroom | Trash  |
|------|---------|----------|--------|
| 1    | Divank  | Aryan    | Aqib   |
| 2    | Aryan   | Aqib     | Divank |
| 3    | Aqib    | Divank   | Aryan  |

- A new week is built from the **previous week's plan**, so manual edits are respected.
- For a brand-new WG (no previous week) a formula based on the week number is used.
- When someone joins/leaves or a chore is added, the current week is recalculated –
  but only if nobody has ticked anything off yet.

## A real bug I fixed: duplicate weekly plans
After going live, two flatmates opened the app at the same moment. Both requests
checked "does this week have a plan?", both got "no", and both created one –
every chore showed up twice (a classic *check-then-act* race condition).

**Fix:**
1. `getPlan()` is `synchronized`, so only one request at a time can check and create the plan.
2. A **unique constraint** on (household, week, chore) in the database as a safety net.

## API overview
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/households` | Create a WG |
| GET | `/api/households/{id}` | Get a WG |
| POST | `/api/households/join` | Join with invite code |
| GET | `/api/flatmates?householdId=` | List flatmates |
| PUT / DELETE | `/api/flatmates/{id}` | Rename / leave |
| GET / POST | `/api/tasks` | List / add chores |
| PUT / DELETE | `/api/tasks/{id}` | Rename / delete chore |
| GET | `/api/plan?householdId=&date=` | Plan for a week |
| GET | `/api/plan/preview?householdId=` | Next 4 weeks |
| PUT | `/api/plan/week` | Edit a week |
| PUT | `/api/assignments/{id}/done` | Mark chore as done |
| GET | `/api/stats?householdId=` | Done / open per person |

## Run locally
Requirements: Java 21, MySQL

```bash
# create the database
mysql -u root -p -e "CREATE DATABASE putzplan_db;"

# set the password and start
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```
The API runs on `http://localhost:8080`.

| Variable | Default |
|----------|---------|
| `DB_URL` | `jdbc:mysql://localhost:3306/putzplan_db` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | – (required) |
| `FRONTEND_URL` | `http://localhost:5173` |

## Known limitations / next steps
- No login yet – a user is remembered in the browser (planned: authentication)
- Leaving the WG deletes that person's history
- Next: unit tests for the rotation logic (JUnit 5 + Mockito), Docker
