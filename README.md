Spring Batch CSV-to-MySQL Processing Project
Overview
This is a Java Spring Boot application that uses Spring Batch to process user data from a CSV file and store it in a MySQL database. The application reads user records (ID, name, email) from a CSV file, transforms the email to uppercase using a processor, and writes the data to a MySQL database. A custom listener logs job completion details, such as processed user data.
Features

Reads user data from a CSV file (data.csv) in src/main/resources.
Processes user data by converting email addresses to uppercase.
Stores processed data in a MySQL database.
Logs job execution status and processed records using a custom listener.
Configured with Spring Batch for chunk-based processing and MySQL integration.

Technologies Used

Java 17
Spring Boot 3.x
Spring Batch
MySQL
Maven

Prerequisites

Java 17 or higher
Maven 3.6+
MySQL Server (configured with a database named batch_db)
A CSV file (data.csv) in src/main/resources with columns: id,name,email

Example data.csv format:
id,name,email
1,John Doe,john.doe@example.com
2,Jane Smith,jane.smith@example.com

Project Structure
src/main/java/com/ccp/
├── config/
│   └── BatchConfig.java        # Configures Spring Batch job, step, reader, processor, and writer
├── model/
│   └── User.java              # Entity class representing user data
├── processor/
│   └── UserItemProcessor.java # Processes user data (converts email to uppercase)
├── reader/
│   └── UserItemReader.java    # Reads user data from CSV file
├── writer/
│   └── UserItemWriter.java    # Writes processed data to MySQL
└── listener/
    └── JobCompletionNotificationListener.java # Logs job completion details
src/main/resources/
├── data.csv                   # Input CSV file
└── application.properties     # Application configuration

Setup Instructions

Clone the Repository:
git clone <repository-url>
cd spring-batch-csv-mysql


Configure MySQL:

Ensure MySQL is running.
Create a database named batch_db:CREATE DATABASE batch_db;


Update src/main/resources/application.properties with your MySQL credentials:spring.datasource.url=jdbc:mysql://localhost:3306/batch_db
spring.datasource.username=your-username
spring.datasource.password=your-password
spring.jpa.hibernate.ddl-auto=update
spring.batch.jdbc.initialize-schema=always




Prepare Input CSV:

Place data.csv in src/main/resources with the format shown above.


Build the Project:
mvn clean install


Run the Application:
mvn spring-boot:run



Usage

When the application starts, the Spring Batch job automatically runs.
The job reads data.csv, processes each record (converts email to uppercase), and writes the data to the users table in the batch_db database.
Console logs display:
Spring Boot startup and job execution details.
SQL statements for database operations.
Listener logs showing processed user data (e.g., ID, name, uppercase email).


Check the users table in MySQL to verify the stored data:SELECT * FROM users;



Sample Output
Console logs example:
Started BatchConfigApplication in 2.345 seconds
Starting batch job...
Processing user: User(id=1, name=John Doe, email=JOHN.DOE@EXAMPLE.COM)
Processing user: User(id=2, name=Jane Smith, email=JANE.SMITH@EXAMPLE.COM)
Job finished with status: COMPLETED

Notes

The project uses chunk-based processing with a chunk size of 10 for efficient handling of large datasets.
The UserItemProcessor transforms email addresses to uppercase; modify it to add custom processing logic.
The JobCompletionNotificationListener logs job completion; extend it for additional monitoring or notifications.
Ensure the MySQL database is accessible before running the job.

Troubleshooting

Job fails to start: Verify data.csv exists in src/main/resources and has the correct format.
Database connection issues: Check MySQL credentials in application.properties and ensure the batch_db database exists.
No data in database: Confirm spring.jpa.hibernate.ddl-auto=update and check console logs for errors.

Future Enhancements

Add support for other input formats (e.g., XML, JSON) using different ItemReader implementations.
Implement parallel processing for large datasets using Spring Batch partitioning.
Add error handling for invalid CSV data or database failures.
