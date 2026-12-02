import java.util.ArrayList;
import java.util.List;

/**
 * Day-10 Memory Management lab.
 *
 * Run individual experiments with the commands in README.md.
 * The stack and heap experiments intentionally trigger their respective
 * Errors, which are caught so the lab can report the observed result.
 */
public class MemoryManagementLab {

    private static volatile long blackHole;
    private static int deepestFrame;
    private static byte[] emergencyReserve = new byte[1024 * 1024];

    private static long recurse(int depth) {
        // Keep a live local variable in each frame to make stack usage visible.
        deepestFrame = depth;
        long marker = depth * 31L;
        return marker + recurse(depth + 1);
    }

    private static void stackExperiment() {
        System.out.println("STACK OVERFLOW EXPERIMENT");
        try {
            recurse(1);
        } catch (StackOverflowError error) {
            System.out.println("Caught StackOverflowError as expected.");
            System.out.println("Deepest entered recursion frame: " + deepestFrame);
            System.out.println("The JVM stack was exhausted by recursive method frames.");
        }
    }

    private static void heapExperiment() {
        System.out.println("HEAP EXHAUSTION EXPERIMENT");
        // Fixed-size reference array avoids resizing the collection near exhaustion.
        byte[][] retained = new byte[128][];
        long allocatedMiB = 0;
        try {
            while (true) {
                retained[(int) allocatedMiB] = new byte[1024 * 1024];
                allocatedMiB++;
            }
        } catch (OutOfMemoryError error) {
            // Release a small reserve so the diagnostic output can be printed.
            emergencyReserve = null;
            retained = null;
            System.out.println("Caught OutOfMemoryError as expected.");
            System.out.println("Successfully retained approximately " + allocatedMiB
                    + " MiB of byte arrays before exhaustion.");
            System.out.println("The JVM heap limit was supplied with -Xmx64m.");
        }
    }

    private static long stringPlus(int count) {
        String value = "";
        long start = System.nanoTime();
        for (int i = 0; i < count; i++) {
            value += i;
        }
        long elapsed = System.nanoTime() - start;
        blackHole = value.length();
        return elapsed;
    }

    private static long stringBuilder(int count) {
        StringBuilder value = new StringBuilder();
        long start = System.nanoTime();
        for (int i = 0; i < count; i++) {
            value.append(i);
        }
        long elapsed = System.nanoTime() - start;
        blackHole = value.length();
        return elapsed;
    }

    private static void stringExperiment() {
        final int count = 20_000;
        System.out.println("STRING CONCATENATION EXPERIMENT");
        // Warm up both approaches before collecting a single illustrative run.
        stringPlus(2_000);
        stringBuilder(2_000);
        long plusNanos = stringPlus(count);
        long builderNanos = stringBuilder(count);
        System.out.printf("String +=       : %.3f ms%n", plusNanos / 1_000_000.0);
        System.out.printf("StringBuilder   : %.3f ms%n", builderNanos / 1_000_000.0);
        System.out.println("Timings vary by machine/JVM; compare repeated runs, not one result.");
    }

    private static void gcExperiment() {
        System.out.println("GC LOGGING EXPERIMENT");
        List<byte[]> shortLived = new ArrayList<>();
        for (int round = 0; round < 30; round++) {
            for (int i = 0; i < 200; i++) {
                shortLived.add(new byte[32 * 1024]);
            }
            shortLived.clear();
        }
        System.out.println("Created and released short-lived objects.");
        System.out.println("Inspect the JVM GC log lines printed by -Xlog:gc.");
    }

    private static void integerCacheExperiment() {
        System.out.println("INTEGER CACHE EXPERIMENT");
        Integer smallA = 127;
        Integer smallB = 127;
        Integer largeA = 128;
        Integer largeB = 128;

        System.out.println("127: a == b      -> " + (smallA == smallB));
        System.out.println("128: a == b      -> " + (largeA == largeB));
        System.out.println("128: a.equals(b) -> " + largeA.equals(largeB));
        System.out.println("Use equals() for wrapper value comparison, not ==.");
    }

    private static void usage() {
        System.out.println("Usage: java MemoryManagementLab "
                + "<stack|heap|strings|gc|integer-cache|all>");
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            usage();
            return;
        }
        switch (args[0]) {
            case "stack" -> stackExperiment();
            case "heap" -> heapExperiment();
            case "strings" -> stringExperiment();
            case "gc" -> gcExperiment();
            case "integer-cache" -> integerCacheExperiment();
            case "all" -> {
                stackExperiment();
                System.out.println();
                heapExperiment();
                System.out.println();
                stringExperiment();
                System.out.println();
                gcExperiment();
                System.out.println();
                integerCacheExperiment();
            }
            default -> usage();
        }
    }
}
