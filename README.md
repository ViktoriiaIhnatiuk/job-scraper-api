# Jobs_scraper_app
It is a simple Spring Boot application designed to automatically scrape, synchronize,and monitor job listings from the Techstars platform.

Project structure
-----------
Application is designed according to SOLID, REST principles with next layers:
* controllers layer;
* services layer;
* repositories layer;

Features
-----------
* Automated Scraping: Periodically fetches the latest job openings using Jsoup.
* Smart Synchronization: Automatically updates existing records, adds new listings, and removes expired jobs to keep the database clean.
* External Logging: Integrated with Google Sheets API (via Apps Script) to track sync history, job counts, and execution performance.
* RESTful API: Provides endpoints to access the synchronized data.
* API Documentation: Fully documented with Swagger UI.

Technologies
-----------
* Backend: Java 17, Spring Boot 3.x, Spring Data JPA
* Database: PostgreSQL
* Scraping: Jsoup
* External Integration: Google Apps Script
* Documentation: SpringDoc OpenAPI


Monitoring & Evidence
-----------
* Google Sheets Synchronization Log
<img width="1728" height="1117" alt="Знімок екрана 2026-04-17 о 14 41 01" src="https://github.com/user-attachments/assets/6bca0bcb-4a3a-4039-9bf7-47defafaec72" />
* Database State<img width="1728" height="1117" alt="Знімок екрана 2026-04-17 о 14 42 15" src="https://github.com/user-attachments/assets/bb3d197f-0e28-4689-b8be-7283fe4486d1" />
* API Endpoints <img width="1728" height="1117" alt="Знімок екрана 2026-04-17 о 15 18 09" src="https://github.com/user-attachments/assets/78c0621c-d407-46d3-b219-237db68502c3" />



