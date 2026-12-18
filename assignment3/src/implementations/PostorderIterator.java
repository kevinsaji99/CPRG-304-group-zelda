package implementations;

/**
 * Post-order (left, right, root) iterator over a deep copy of a BSTree's elements.
 * <p>
 * The elements are copied when the iterator is created, so later changes
 * to the tree do not affect the iteration.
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
	
	/** The copy of the tree's elements, in traversal order. */
	private final List<String> items = new ArrayList<>();
	/** The position of the next element to return. */
    private int index = 0;
    
    /**
     * Creates the iterator and copies the elements in post-order.
     *
     * @param root the root of the tree, or null if the tree is empty
     */
    
    public PostorderIterator(BSTreeNode root) {
        copy(root);
    }
    
    /**
     * Adds a subtree's elements to the list: left, then right, then node.
     *
     * @param node the root of the subtree; may be null
     */
    
    private void copy(BSTreeNode node) {
        if (node == null) return;
        copy(node.getLeft());
        copy(node.getRight());
        items.add(node.getElement());
    }
    
    /**
     * Returns whether more elements remain.
     *
     * @return {@code true} if more elements remain; {@code false} otherwise
     */
    @Override
    public boolean hasNext()
    {
    	  return index < items.size();
    }

    /**
     * Returns the next element. 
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
