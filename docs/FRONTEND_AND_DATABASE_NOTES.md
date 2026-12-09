# Frontend and Database Notes

The project uses a shared JSP shell in `src/main/webapp/WEB-INF/views/app.jsp`. Page fragments live under `src/main/webapp/pages/`, and the corresponding JavaScript lives under `src/main/webapp/assets/js/pages/`. Shared styling and request helpers are in `assets/css/` and `assets/js/`.

For example, the `/search` servlet opens the shell, and the search script calls `/api/search`. The API servlet calls `FlowerDao`, which executes a parameterized query and returns results as JSON for the browser to render.

When a researcher creates or edits a species, the DAO writes the flower and the related habitat, country, color, and tag rows in one transaction. MySQL enforces classification references and unique common and scientific names. The image is stored on disk, and its filename is stored in `flowers.image_path`. See the [ER diagram](../README.md#er-diagram).
