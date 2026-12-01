import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.Optional;

public class SubscriptionCalculator {
    record Subscription(String id, String customer, LocalDate startDate, int termDays,
                        int graceDays) {
        Subscription {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Subscription id is required");
            }
            if (customer == null || customer.isBlank()) {
                throw new IllegalArgumentException("Customer name is required");
            }
            if (startDate == null || termDays <= 0 || graceDays < 0) {
                throw new IllegalArgumentException("Invalid subscription dates or duration");
            }
        }

        LocalDate expiryDate() {
            return startDate.plusDays(termDays);
        }

        LocalDate graceEndDate() {
            return expiryDate().plusDays(graceDays);
        }
    }

    static class SubscriptionNotFoundException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        SubscriptionNotFoundException(String id) {
            super("Subscription not found: " + id);
        }
    }

    static class SubscriptionRepository {
        private final Map<String, Subscription> subscriptions;

        SubscriptionRepository(Map<String, Subscription> subscriptions) {
            this.subscriptions = Map.copyOf(subscriptions);
        }

        Optional<Subscription> findById(String id) {
            return Optional.ofNullable(subscriptions.get(id));
        }
    }

    public static void main(String[] args) {
        SubscriptionRepository repository = new SubscriptionRepository(Map.of(
                "SUB-1001", new Subscription("SUB-1001", "Asha",
                        LocalDate.of(2026, 11, 1), 30, 5),
                "SUB-1002", new Subscription("SUB-1002", "Bala",
                        LocalDate.of(2026, 11, 20), 90, 7)
        ));

        LocalDate today = LocalDate.of(2026, 12, 1);
        Subscription subscription = repository.findById("SUB-1001")
                .orElseThrow(() -> new SubscriptionNotFoundException("SUB-1001"));

        LocalDate expiry = subscription.expiryDate();
        LocalDate graceEnd = subscription.graceEndDate();
        long daysRemaining = ChronoUnit.DAYS.between(today, expiry);
        long graceDaysRemaining = ChronoUnit.DAYS.between(today, graceEnd);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM uuuu");
        System.out.println("Customer: " + subscription.customer());
        System.out.println("Expiry date: " + expiry.format(formatter));
        System.out.println("Days remaining: " + daysRemaining);
        System.out.println("Grace period ends: " + graceEnd.format(formatter));
        System.out.println("Days until grace ends: " + graceDaysRemaining);

        String optionalCustomer = repository.findById("SUB-9999")
                .map(Subscription::customer)
                .orElseGet(() -> "Unknown customer");
        System.out.println("Missing lookup fallback: " + optionalCustomer);

        ZonedDateTime istTime = ZonedDateTime.of(2026, 12, 1, 10, 30, 0, 0,
                ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utcTime = istTime.withZoneSameInstant(ZoneId.of("UTC"));
        System.out.println("IST: " + istTime);
        System.out.println("UTC: " + utcTime);
        System.out.println("Time difference: "
                + Duration.between(utcTime.toLocalDateTime(), istTime.toLocalDateTime()).toHours() + " hours");
    }
}
