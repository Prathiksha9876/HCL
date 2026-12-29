# Day 37 - Structured Logging and Monitoring

## Objective
Implemented structured JSON logging, correlation ID tracking, email masking, rolling file logging and application monitoring concepts for the Books API using Spring Boot.

## Topics Covered
1. Structured logging using SLF4J and Logback
2. JSON log formatting
3. Logging levels: TRACE, DEBUG, INFO, WARN and ERROR
4. Correlation ID filter and MDC
5. Rolling file appender
6. Email masking
7. Spring Boot Actuator
8. Health and metrics endpoints
9. Custom health indicator

## Implementation

### 1. Structured JSON Logging
Configured Logback to write structured JSON logs containing timestamps, log levels, logger names, messages and correlation IDs.

### 2. Correlation ID Filter
Implemented a servlet filter that accepts a valid `X-Correlation-ID` request header or generates a UUID. The ID is stored in MDC for the duration of the request and returned in the response header. MDC is cleared in a finally block to prevent request data leaking between servlet threads.

### 3. Rolling File Appender
Configured a Logback rolling file appender with time- and size-based rotation:
- Active log file: `logs/books-api.log`
- Maximum archived file size: 10 MB
- Archive retention: 30 days
- Total archive size cap: 500 MB
- Archived files are compressed.

### 4. Email Masking
Added an `EmailMasker` utility to mask email addresses before they are passed to the logger.

Example:
- Original: `john@gmail.com`
- Masked: `j***@gmail.com`

Passwords, access tokens, authorization headers and other secrets must not be logged.

### 5. Spring Boot Actuator
Configured the following monitoring endpoints:
- `/actuator/health`
- `/actuator/metrics`
- `/actuator/metrics/jvm.memory.used`
- `/actuator/metrics/http.server.requests`

### 6. Custom Health Indicator
Added a `BooksHealthIndicator` implementing Spring Boot's `HealthIndicator` interface. It reports the Books API catalogue component as UP and provides service details. A production implementation should check a real dependency, such as the database or catalogue service, before reporting health.

## Dependencies

Add Spring Boot Actuator and the Logstash Logback Encoder to the existing Maven project. Spring Boot's default logging starter already provides SLF4J and Logback in a typical Spring Boot application.

## Technologies Used
- Java
- Spring Boot
- Spring Boot Actuator
- SLF4J
- Logback
- Logstash Logback Encoder
- Maven
- Postman

## Security Considerations
- Mask email addresses before logging.
- Never log passwords, JWTs, API keys or authorization headers.
- Validate externally supplied correlation IDs.
- Clear MDC values after request processing.
- Restrict actuator endpoint access appropriately in deployed environments.

## Conclusion
Added structured logging and monitoring configuration for the Books API, including request correlation, email masking, rolling log files, Actuator endpoints and a custom health indicator.
