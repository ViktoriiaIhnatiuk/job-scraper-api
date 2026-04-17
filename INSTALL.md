# Installation and Setup Guide

# Prerequisites
* Java 17 or higher
* Maven 3.x
* PostgreSQL 15+

# Database Configuration
* Create a new PostgreSQL database named `jobs_db`.
* Open `src/main/resources/application.properties` and update the following:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/jobs_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password

# Google Sheets Logging Setup (Optional)
This project logs sync results to a spreadsheet. To enable:

* Create a Google Sheet and open Extensions -> Apps Script.
* Deploy the provided script as a Web App (Access: Anyone).
* Copy the Web App URL and paste it into application.properties:
   ```properties
   app.google-sheets-url=YOUR_SCRIPT_URL

# Running the Application
Navigate to the project root and run:
mvn clean install
mvn spring-boot:run

Once started, you can access:
* Swagger UI: http://localhost:8080/swagger-ui/index.html
* API Jobs List: http://localhost:8080/api/jobs