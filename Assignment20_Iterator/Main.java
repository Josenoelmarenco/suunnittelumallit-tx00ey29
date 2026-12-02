import java.util.Iterator;

/**
 * Client (Iterator design pattern): demonstrates the Fibonacci sequence
 * generator. The client only uses the Sequence and Iterator interfaces; it
 * never sees how the numbers are computed.
 */
public class Main {

    public static void main(String[] args) {
        Sequence fibonacci = new FibonacciSequence();

        printFirstTen(fibonacci);
        showIndependentIterators(fibonacci);
        printBelowLimit(fibonacci, 1000);
        runUntilIntLimit(fibonacci);
    }

    /** The assignment's demo: the first 10 Fibonacci numbers. */
    private static void printFirstTen(Sequence sequence) {
        System.out.println("=== 1) The first 10 Fibonacci numbers ===");
        Iterator<Integer> iterator = sequence.iterator();
        int count = 0;
        while (count < 10 && iterator.hasNext()) {     // stop condition chosen by the client
            count++;
            System.out.println("Fibonacci #" + count + ": " + iterator.next());
        }
        System.out.println();
    }

    /** Two iterators over the same sequence keep separate positions. */
    private static void showIndependentIterators(Sequence sequence) {
        System.out.println("=== 2) Two independent iterators over the same sequence ===");
        Iterator<Integer> a = sequence.iterator();
        Iterator<Integer> b = sequence.iterator();
        System.out.println("Iterator A, 5 numbers: " + take(a, 5));
        System.out.println("Iterator B, 3 numbers: " + take(b, 3));
        System.out.println("Iterator A, 2 more:    " + take(a, 2));
        System.out.println("Iterator B, 2 more:    " + take(b, 2));
        System.out.println();
    }

    /** A for-each loop with a different stop condition: a maximum value. */
    private static void printBelowLimit(Sequence sequence, int limit) {
        System.out.println("=== 3) Fibonacci numbers below " + limit + " (for-each loop) ===");
        StringBuilder line = new StringBuilder();
        for (int number : sequence) {
            if (number >= limit) {
                break;                                   // stop condition chosen by the client
            }
            line.append(number).append(' ');
        }
        System.out.println(line.toString().trim());
        System.out.println();
    }

    /** Without a client stop condition, iteration ends where int runs out. */
    private static void runUntilIntLimit(Sequence sequence) {
        System.out.println("=== 4) No stop condition: iterate as far as an int allows ===");
        Iterator<Integer> iterator = sequence.iterator();
        int count = 0;
        int last = 0;
        while (iterator.hasNext()) {
            last = iterator.next();
            count++;
        }
        System.out.println("hasNext() became false after " + count + " numbers.");
        System.out.println("The largest Fibonacci number that fits in an int is #" + count + ": " + last);
    }

    /** Takes the next n numbers from an iterator, as text. */
    private static String take(Iterator<Integer> iterator, int n) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < n && iterator.hasNext(); i++) {
            text.append(iterator.next()).append(' ');
        }
        return text.toString().trim();
    }
}
