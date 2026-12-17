package implementations;

/**
 * Pre-order (root, left, right) iterator over a deep copy of a BSTree's elements.
 * <p>
 * TODO: full Javadoc description.
 * </p>
 *
 * @author tejanpreet singh dherdi 
 */

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import utilities.Iterator;

public class PreorderIterator implements utilities.Iterator
{
	private final List<Object> items = new ArrayList<>();
    private int index = 0;
    
    public PreorderIterator(BSTreeNode root) {
        copy(root);
    }
    
    private void copy(BSTreeNode node) {
        if (node == null) return;
        copy(node.getLeft());
        items.add(node.getElement());
        copy(node.getRight());
    }
    
    
    /**
     * Returns whether more elements remain. TODO: implement.
     *
     * @return {@code true} if more elements remain; {@code false} otherwise
     */
    @Override
    public boolean hasNext()
    {
    	return index < items.size();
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
    	 if (!hasNext()) throw new NoSuchElementException();
         return items.get(index++);
    }
}
