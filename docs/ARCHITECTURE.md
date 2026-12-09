# Architecture

The Eclipse Dynamic Web Project runs on Tomcat 10.1. [The deployment guide](FULL_PROJECT_SETUP.md) also covers the standalone PowerShell WAR build.

## Request flow

| Layer | Responsibility |
| --- | --- |
| Page servlets and JSP | Route requests and render the shared JSP shell under `WEB-INF/views`. |
| Browser JavaScript | Load the page fragment and fetch JSON for search, details, analytics, and researcher screens. |
| API and researcher servlets | Read request parameters, enforce researcher sessions, and coordinate writes. |
| Services | Assemble researcher form data and store uploaded images. |
| JDBC DAOs | Run parameterized SQL, assemble records with their classifications, and write related rows in transactions. |
| MySQL | Enforce uniqueness and references through primary keys, unique constraints, and foreign keys. |

## Main routes

| Area | Routes |
| --- | --- |
| Public | `/home`, `/search`, `/flower?id=…`, `/analytics` |
| Researcher | `/login`, `/researcher/dashboard`, `/researcher/flower-form`, `/researcher/classifications` |
| Public API | `/api/home`, `/api/search`, `/api/flower`, `/api/analytics`, `/api/session` |
| Researcher API | `/api/researcher/dashboard`, `/api/researcher/flower-form`, `/api/researcher/classifications` |

The researcher filter protects both `/researcher/*` and `/api/researcher/*`. See the [ER diagram](../README.md#er-diagram) for the table relationships.
