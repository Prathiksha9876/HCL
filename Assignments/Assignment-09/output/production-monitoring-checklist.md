# Production Monitoring Checklist

## Availability
- [ ] Monitor application health and uptime.
- [ ] Alert on application downtime and repeated restarts.
- [ ] Check database and critical dependency availability.

## Latency
- [ ] Track average response time.
- [ ] Track p50, p95 and p99 response times.
- [ ] Set and review endpoint latency thresholds.
- [ ] Investigate slow queries and external service calls.

## Errors
- [ ] Monitor HTTP 4xx and 5xx rates.
- [ ] Track application exceptions and service failures.
- [ ] Alert on sudden increases in error rates.
- [ ] Use correlation IDs to trace requests across logs.

## Resource Use
- [ ] Monitor CPU usage.
- [ ] Monitor JVM heap and non-heap memory.
- [ ] Monitor garbage collection and thread usage.
- [ ] Monitor disk space and log growth.
- [ ] Monitor database connection pool usage.
