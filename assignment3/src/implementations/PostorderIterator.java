package implementations;

/**
 * Post-order (left, right, root) iterator over a deep copy of a BSTree's elements.
 * <p>
 * TODO: full Javadoc description.
 * </p>
 *
 * @author TODO
 */
public class PostorderIterator implements utilities.Iterator
{
    /**
     * Returns whether more elements remain. TODO: implement.
     *
     * @return {@code true} if more elements remain; {@code false} otherwise
     */
    @Override
    public boolean hasNext()
    {
        return false;
    }

    /**
     * Returns the next element. TODO: implement.
     *
     * @return the next element in the traversal
     * @throws java.util.NoSuchElementException if no elements remain
     */
    @Override
    public String next() throws java.util.NoSuchElementException
    {
        throw new java.util.NoSuchElementException();
    }
}
