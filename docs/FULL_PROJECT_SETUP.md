# Full Project Setup

## Database

Run the schema, seed, and verification scripts in that order using the [database setup guide](DATABASE_SETUP.md). Set these variables for the Tomcat process to match your local MySQL configuration.

| Environment variable | JVM property | Default |
| --- | --- | --- |
| `FLOWER_DB_URL` | `flower.db.url` | `jdbc:mysql://localhost:3306/flower_species_db` |
| `FLOWER_DB_USER` | `flower.db.user` | `root` |
| `FLOWER_DB_PASSWORD` | `flower.db.password` | Empty |

If you use JVM properties in Eclipse, open the Tomcat server's launch configuration and put the `-Dflower.db.user=...` and `-Dflower.db.password=...` options under **Arguments → VM arguments**.

## Deploy

Install JDK 17 or later, Apache Tomcat 10.1, and MySQL Connector/J.

- **Eclipse** — import the project through **File → Import → Existing Projects into Workspace**. Copy Connector/J into `src/main/webapp/WEB-INF/lib/`. Refresh the project, select the Tomcat 10.1 runtime, and choose **Run As → Run on Server**. If you use Eclipse's default workspace server location, the deployed copy is under the workspace server directory.
- **Windows command line** — run the following from the project root. Copy the generated WAR to Tomcat's `webapps/`, then start Tomcat.

```powershell
./scripts/build-war.ps1 -TomcatHome 'C:\path\to\tomcat' -ConnectorJar 'C:\path\to\mysql-connector-j.jar'
```

The default address is [http://localhost:8080/Flower_species/](http://localhost:8080/Flower_species/). Tomcat must unpack the application for researcher image uploads to work.

The catalog works with the bundled placeholder. To add photos for seeded flowers, put images you have permission to use in the [documented locations](FLOWER_IMAGE_NAMES.md) before building or deploying. The seed dataset and photos are independent.

## Smoke test

1. Open Home, search for Lotus, open its profile, and verify a filter returns relevant results.
2. Open Analytics and confirm its counts and charts render. The frontend loads Bootstrap and Chart.js from a CDN.
3. Sign in locally as `researcher@flowers.local` with `ChangeMe123!`.
4. Add a flower with at least one habitat, country, color, and tag. Upload a JPG or WebP up to 5 MB.
5. Edit the flower without uploading a replacement and confirm its image stays the same.
6. Delete the demo flower and check that it disappears from search.
