import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Concrete Iterator (Iterator design pattern): walks through a
 * FibonacciSequence one number at a time.
 *
 * DESIGN DECISION - where is the state of the calculation kept?
 *
 * The state (the two numbers needed to compute the next one) is kept HERE,
 * in the iterator, and not in FibonacciSequence. Reasons:
 *
 *  - Independence: every call to sequence.iterator() creates a new iterator
 *    with its own state, starting from the beginning. Two iterators over the
 *    same sequence never affect each other.
 *  - No shared state: if the sequence held the state, all its iterators would
 *    share one position. Advancing one would make the others skip numbers,
 *    and a second iterator could not start from the beginning.
 *  - The sequence stays stateless: it only describes the rule (first numbers
 *    and how to compute the next one), so one FibonacciSequence object can be
 *    shared safely by any number of iterators.
 *
 * STOP CONDITION: the sequence itself is endless. The client decides when to
 * stop (for example after 10 numbers). The only built-in limit is the type
 * Integer: hasNext() returns false once the next number no longer fits in an
 * int (the 47th Fibonacci number is larger than Integer.MAX_VALUE).
 */
public class FibonacciIterator implements Iterator<Integer> {

    private final FibonacciSequence sequence;

    // State of this iterator. long is used so that the number AFTER the last
    // one that fits in an int can still be computed without overflowing.
    private long upcoming;    // the number next() returns
    private long following;   // the number after it

    public FibonacciIterator(FibonacciSequence sequence) {
        this.sequence = sequence;
        this.upcoming = sequence.getFirst();
        this.following = sequence.getSecond();
    }

    /** True while the next Fibonacci number still fits in an int. */
    @Override
    public boolean hasNext() {
        return upcoming <= Integer.MAX_VALUE;
    }

    /** Returns the next Fibonacci number and moves one step forward. */
    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException("The next Fibonacci number does not fit in an int");
        }
        int result = (int) upcoming;
        long afterFollowing = sequence.nextNumber(upcoming, following);  // ask the sequence for the rule
        upcoming = following;
        following = afterFollowing;
        return result;
    }
}
