# Invoice Spring Boot Application

Package structure: `com.klef.fsad.exam`

Database name: `fsadendexam`

## Run

Create the MySQL database first:

```sql
CREATE DATABASE fsadendexam;
```

Set your MySQL password before running. In PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Then run:

```bash
mvn spring-boot:run
```

## Open In Eclipse IDE

1. Open Eclipse IDE.
2. Go to `File` > `Import`.
3. Select `Maven` > `Existing Maven Projects`.
4. Browse to this folder: `C:\Users\Admin\Documents\New project\invoice-springboot`.
5. Select the `pom.xml` file and click `Finish`.
6. Open `src/main/resources/application.properties` and update the MySQL username/password if needed.
7. Right-click `FsadExamApplication.java` and choose `Run As` > `Spring Boot App` or `Java Application`.

## Postman API Requests

### Add Invoice

`POST http://localhost:8080/api/invoices`

```json
{
  "invoiceId": 101,
  "name": "Laptop Purchase",
  "date": "2026-05-02",
  "status": "PAID",
  "amount": 55000,
  "description": "Dell laptop invoice"
}
```

The `invoiceId` must be provided manually and cannot be null.

### Get All Invoices

`GET http://localhost:8080/api/invoices`

### Get Invoice By ID

`GET http://localhost:8080/api/invoices/101`
