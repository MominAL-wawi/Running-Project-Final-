# Running-Project-Final-
# Microservices: Customer Service & Car Catalog Service

## Structure
- customer-service: Spring Boot application (port 8082)
- car-catalog-service: Spring Boot application (port 8083)
- docker-compose.yml to run both services with a MySQL instance.

## Quick start
1. Edit `docker-compose.yml` and set `your_mysql_password`.
2. From project root run:
   docker-compose up --build
3. Endpoints:
   - Customers: POST/GET/PUT/DELETE http://localhost:8082/customers
   - Cars: POST/GET/PUT/DELETE http://localhost:8083/cars
   - Available cars: GET http://localhost:8083/cars/available

Note: Change datasource passwords in `application.properties` if not using docker-compose.

