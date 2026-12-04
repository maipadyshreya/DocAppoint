#Project Overview
This is  doctor appoitnment booking system developed using Java SpringBoot and MySql. Patients can book cancel and view appointments . Doctors can list their available appointments. Patients can additionally interact with AI assistant.

# Requirements
1. Java 21
2. MySql
3. Intellij,IDE to run the application

# Run application
1. Clone the repository
2. Open the project in Intellij

## Database setup
1. Start MySql
2. Create a database named doctor_appointment
3. The project already has schema.sql and seed.sql which will load the files when running SpringBoot

## Configure the Environment variables
Run -> Edit Configurations -> DocAppointmentApplication -> Environment variables
Configure the  SPRING_DATASOURCE_USERNAME = "MysQL username,usually root"
SPRING_DATASOURCE_PASSWORD = "local MySQL password"
GEMINI_API_KEY ="gemini api key"

##Start Redis
Run in the project directory
docker compose up -d redis

##Run the application
Click run and access through http://localhost:8080

##Running with Docker

# Test endpoints:
export GEMINI_API_KEY="gemini_api_key"
Build and start containers:
docker compose up -d --build
Check container status:
docker compose ps
Stop containers:
docker compose down
##Testing
To run all tests:
./mvnw test
