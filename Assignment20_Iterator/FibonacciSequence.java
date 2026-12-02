import java.util.Iterator;

/**
 * Concrete Aggregate (Iterator design pattern): the Fibonacci sequence
 * 1, 1, 2, 3, 5, 8, 13, ...
 *
 * The numbers are not stored anywhere: they are computed on demand. This class
 * only knows the RULE of the sequence (how it starts and how the next number
 * is obtained). It keeps NO iteration state; see FibonacciIterator for why.
 */
public class FibonacciSequence implements Sequence {

    private static final long FIRST = 1;
    private static final long SECOND = 1;

    public long getFirst() {
        return FIRST;
    }

    public long getSecond() {
        return SECOND;
    }

    /**
     * Generates the next Fibonacci number from the two preceding ones.
     * Called by the iterator whenever it needs a new number.
     */
    public long nextNumber(long previous, long current) {
        return previous + current;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new FibonacciIterator(this);
    }
}
