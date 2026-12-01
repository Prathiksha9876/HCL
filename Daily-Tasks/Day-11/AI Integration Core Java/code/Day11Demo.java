import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class Day11Demo {
    // Specific-prompt Student POJO: immutable, validated, defensive copy, value equality.
    public static final class Student {
        private final String id;
        private final String name;
        private final List<String> enrolledCourses;
        public Student(String id, String name, List<String> enrolledCourses) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
            this.id = id;
            this.name = name;
            this.enrolledCourses = List.copyOf(Objects.requireNonNull(enrolledCourses, "enrolledCourses"));
        }
        public String getId() { return id; }
        public String getName() { return name; }
        public List<String> getEnrolledCourses() { return enrolledCourses; }
        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Student student)) return false;
            return id.equals(student.id) && name.equals(student.name)
                    && enrolledCourses.equals(student.enrolledCourses);
        }
        @Override public int hashCode() { return Objects.hash(id, name, enrolledCourses); }
        @Override public String toString() {
            return "Student{id='%s', name='%s', enrolledCourses=%s}".formatted(id, name, enrolledCourses);
        }
    }

    public interface StudentRepository {
        void save(Student student);
        Optional<Student> findById(String id);
    }
    public static final class InMemoryStudentRepository implements StudentRepository {
        private final Map<String, Student> students = new HashMap<>();
        @Override public void save(Student student) {
            if (student == null) throw new IllegalArgumentException("student must not be null");
            students.put(student.getId(), student);
        }
        @Override public Optional<Student> findById(String id) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
            return Optional.ofNullable(students.get(id));
        }
    }
    public static final class StudentService {
        private final StudentRepository repository;
        public StudentService(StudentRepository repository) {
            this.repository = Objects.requireNonNull(repository, "repository");
        }
        public void register(Student student) {
            Objects.requireNonNull(student, "student");
            if (repository.findById(student.getId()).isPresent())
                throw new IllegalStateException("Student already exists: " + student.getId());
            repository.save(student);
        }
        public Optional<Student> find(String id) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
            return repository.findById(id);
        }
    }

    // Additional hotel-domain entity/repository; identity-document data is deliberately excluded.
    public record GuestProfile(String guestId, String displayName, String email) {
        public GuestProfile {
            if (guestId == null || guestId.isBlank()) throw new IllegalArgumentException("guestId must not be blank");
            if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("displayName must not be blank");
            Objects.requireNonNull(email, "email");
            if (!email.contains("@")) throw new IllegalArgumentException("email must contain @");
        }
    }
    public interface GuestProfileRepository {
        void save(GuestProfile guest);
        Optional<GuestProfile> findById(String guestId);
    }
    public static final class InMemoryGuestProfileRepository implements GuestProfileRepository {
        private final Map<String, GuestProfile> guests = new HashMap<>();
        @Override public void save(GuestProfile guest) {
            if (guest == null) throw new IllegalArgumentException("guest must not be null");
            guests.put(guest.guestId(), guest);
        }
        @Override public Optional<GuestProfile> findById(String guestId) {
            if (guestId == null || guestId.isBlank()) throw new IllegalArgumentException("guestId must not be blank");
            return Optional.ofNullable(guests.get(guestId));
        }
    }

    // FR7: taxRate is a fraction (0.12 means 12%).
    public static final class InvoiceCalculator {
        public record Invoice(BigDecimal subtotal, BigDecimal taxRate, BigDecimal taxAmount, BigDecimal total) { }
        public Invoice calculate(BigDecimal roomCharges, BigDecimal addOnCharges, BigDecimal taxRate) {
            Objects.requireNonNull(roomCharges, "roomCharges");
            Objects.requireNonNull(addOnCharges, "addOnCharges");
            Objects.requireNonNull(taxRate, "taxRate");
            if (roomCharges.signum() < 0 || addOnCharges.signum() < 0)
                throw new IllegalArgumentException("Charges cannot be negative");
            if (taxRate.signum() < 0 || taxRate.compareTo(BigDecimal.ONE) > 0)
                throw new IllegalArgumentException("taxRate must be between 0 and 1");
            BigDecimal subtotal = roomCharges.add(addOnCharges).setScale(2, RoundingMode.HALF_UP);
            BigDecimal tax = subtotal.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
            return new Invoice(subtotal, taxRate, tax, subtotal.add(tax).setScale(2, RoundingMode.HALF_UP));
        }
    }

    // FR8: occupancy = sold/available room-nights; ADR = room revenue/sold room-nights.
    public static final class OccupancyReport {
        public record Metrics(BigDecimal occupancyPercent, BigDecimal adr,
                              long availableRoomNights, long soldRoomNights) { }
        public Metrics calculate(long availableRoomNights, long soldRoomNights, BigDecimal roomRevenue) {
            Objects.requireNonNull(roomRevenue, "roomRevenue");
            if (availableRoomNights < 0 || soldRoomNights < 0 || soldRoomNights > availableRoomNights)
                throw new IllegalArgumentException("Room-night counts are invalid");
            if (roomRevenue.signum() < 0) throw new IllegalArgumentException("roomRevenue cannot be negative");
            BigDecimal occupancy = availableRoomNights == 0 ? BigDecimal.ZERO
                    : BigDecimal.valueOf(soldRoomNights).multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(availableRoomNights), 2, RoundingMode.HALF_UP);
            BigDecimal adr = soldRoomNights == 0 ? BigDecimal.ZERO.setScale(2)
                    : roomRevenue.divide(BigDecimal.valueOf(soldRoomNights), 2, RoundingMode.HALF_UP);
            return new Metrics(occupancy, adr, availableRoomNights, soldRoomNights);
        }
    }

    public static void main(String[] args) {
        StudentService students = new StudentService(new InMemoryStudentRepository());
        students.register(new Student("S-101", "Anu", List.of("Java", "SQL")));
        System.out.println("Student found: " + students.find("S-101").orElseThrow());
        GuestProfileRepository guests = new InMemoryGuestProfileRepository();
        guests.save(new GuestProfile("G-501", "Guest One", "guest@example.com"));
        System.out.println("Guest found: " + guests.findById("G-501").orElseThrow());
        InvoiceCalculator.Invoice invoice = new InvoiceCalculator().calculate(
                new BigDecimal("12000.00"), new BigDecimal("1500.00"), new BigDecimal("0.12"));
        System.out.println("FR7 invoice: subtotal=" + invoice.subtotal() + ", tax="
                + invoice.taxAmount() + ", total=" + invoice.total());
        OccupancyReport.Metrics report = new OccupancyReport().calculate(
                300, 225, new BigDecimal("450000.00"));
        System.out.println("FR8 report: occupancy=" + report.occupancyPercent() + "%, ADR=" + report.adr());
    }
}
