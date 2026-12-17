package implementations;

/**
 * Post-order (left, right, root) iterator over a deep copy of a BSTree's elements.
 * <p>
 * TODO: full Javadoc description.
 * </p>
 *
 * @author Tejanpreet Singh Dherdi 
 */

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import utilities.Iterator;


public class PostorderIterator implements utilities.Iterator
{
	
	private final List<String> items = new ArrayList<>();
    private int index = 0;
    
    public PostorderIterator(BSTreeNode root) {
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
