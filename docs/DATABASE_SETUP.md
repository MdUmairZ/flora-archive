# Database Setup

Use **MySQL 8**. The seed script uses `JSON_TABLE` to turn arrays of habitats, countries, colors, and tags into normalized junction rows.

## Import the demo

Open each file in MySQL Workbench and execute it, in this order, against a fresh local database.

1. [Create the schema](../src/main/webapp/WEB-INF/sql/01_schema.sql).
2. [Load the demo data](../src/main/webapp/WEB-INF/sql/02_seed_data.sql) once.
3. [Verify the result](../src/main/webapp/WEB-INF/sql/03_verify_database.sql). A fresh seed contains **99 flowers** and **one researcher**.

For the command-line client, start MySQL from `src/main/webapp/WEB-INF/sql` and run `SOURCE 00_run_all.sql;`. The source paths are relative to that directory.

The schema script creates missing tables. Existing tables and data stay in place. For an intentional demo reset, use a disposable MySQL instance or back up the existing database before recreating it.

## Demo researcher

- Email — `researcher@flowers.local`
- Password — `ChangeMe123!`

The seed creates this local demo account with a salted SHA-256 hash. Existing researcher accounts use the same format. Keep the seeded app on a local classroom instance.
