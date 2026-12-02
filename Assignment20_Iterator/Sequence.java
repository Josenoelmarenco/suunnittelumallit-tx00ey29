import java.util.Iterator;

/**
 * Aggregate (Iterator design pattern), called Sequence in this assignment.
 *
 * A sequence can create iterators that walk through its elements. It extends
 * java.lang.Iterable, so any Sequence can also be used in a for-each loop.
 */
public interface Sequence extends Iterable<Integer> {

    /** Creates a new, independent iterator that starts from the first element. */
    @Override
    Iterator<Integer> iterator();
}
