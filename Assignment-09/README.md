# Assignment 9 - Logging and Monitoring

## Objective
Implemented SLF4J logging in a Spring Boot application, selected suitable log levels for application startup, validation failures and service failures, added request correlation IDs, reviewed log content for sensitive information, and prepared a production monitoring checklist.

## 1. SLF4J Logging
SLF4J is the logging facade used by the application. The application obtains a logger using `LoggerFactory` and writes messages through that logger. Spring Boot's default logging setup uses Logback as the logging implementation.

## 2. Appropriate Log Levels

| Event | Log level | Reason |
|---|---|---|
| Application startup | INFO | Records a normal lifecycle event |
| Validation failure | WARN | Records invalid client input without treating it as an application crash |
| Service failure | ERROR | Records an operation that failed and needs investigation |
| Detailed troubleshooting | DEBUG | Provides diagnostic details when enabled |

## 3. Request / Correlation Identifier
A servlet filter reads a valid `X-Correlation-ID` request header or creates a UUID when the header is missing or invalid. It stores the identifier in SLF4J MDC so that log events generated during the request can include the same ID. The ID is returned in the response header and removed from MDC in a `finally` block.

## 4. Sensitive Information Review
Logs must not contain passwords, access tokens, refresh tokens, API keys, authorization headers, or unnecessary personal information. Log safe identifiers and operation details instead. Email addresses should be masked before logging when they are genuinely required for troubleshooting.

## 5. Production Monitoring Checklist

### Availability
- [ ] Monitor application health endpoint and uptime.
- [ ] Alert when the application is unavailable or repeatedly restarting.
- [ ] Monitor database and other critical dependency health.

### Latency
- [ ] Track average and percentile response times (p50, p95 and p99).
- [ ] Set endpoint-specific latency thresholds.
- [ ] Investigate slow database queries and external calls.

### Errors
- [ ] Monitor HTTP 4xx and 5xx rates separately.
- [ ] Track exceptions and service failures.
- [ ] Configure alerts for sudden increases in error rates.
- [ ] Correlate related log events using the correlation ID.

### Resource Use
- [ ] Monitor JVM heap and non-heap memory.
- [ ] Monitor CPU usage and process uptime.
- [ ] Monitor garbage collection and thread usage.
- [ ] Monitor disk space and log file growth.
- [ ] Monitor database connection pool usage.

## Project Structure
```text
Assignment-09/
├── README.md
├── code/
│   ├── LoggingMonitoringApplication.java
│   ├── CorrelationIdFilter.java
│   ├── EmailMasker.java
│   ├── BookService.java
│   ├── BookController.java
│   └── application.properties
└── output/
    ├── application-logs.txt
    ├── correlation-id.txt
    ├── sensitive-log-review.txt
    └── production-monitoring-checklist.md
```

## Technologies
- Java
- Spring Boot
- SLF4J
- Logback
- Spring Web
- Jakarta Bean Validation
- Maven

## Conclusion
Implemented application logging with appropriate log levels, request correlation, and safe logging practices. Prepared a production monitoring checklist covering availability, latency, errors and resource usage.
