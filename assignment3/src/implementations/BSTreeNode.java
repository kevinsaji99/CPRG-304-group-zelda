package implementations;

import java.io.Serializable;

/**
 * A single node in a Binary Search Tree (BST), used as the building block
 * for BST implementations in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} element and maintains references to its
 * left and right child nodes. The left child holds a value that is
 * lexicographically less than this node's element, and the right child holds
 * a value that is lexicographically greater, consistent with BST ordering
 * via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTreeNode<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the node. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its usages.
 * </p>
 *
 * @author Adrian Gorny
 */
public class BSTreeNode implements Serializable
{
    private static final long serialVersionUID = 1L;

    private String element;
    private BSTreeNode left;
    private BSTreeNode right;

    /**
     * Creates a node with no children.
     *
     * @param element the value to store
     */
    public BSTreeNode( String element )
    {
        this( element, null, null );
    }

    /**
     * Creates a node with the given children.
     *
     * @param element the value to store
     * @param left    the left child
     * @param right   the right child
     */
    public BSTreeNode( String element, BSTreeNode left, BSTreeNode right )
    {
        this.element = element;
        this.left = left;
        this.right = right;
    }

    /** @return the stored value */
    public String getElement()
    {
        return element;
    }

    /** @param element the new value to store */
    public void setElement( String element )
    {
        this.element = element;
    }

    /** @return the left child, or null */
    public BSTreeNode getLeft()
    {
        return left;
    }

    /** @param left the new left child */
    public void setLeft( BSTreeNode left )
    {
        this.left = left;
    }

    /** @return the right child, or null */
    public BSTreeNode getRight()
    {
        return right;
    }

    /** @param right the new right child */
    public void setRight( BSTreeNode right )
    {
        this.right = right;
    }

    /** @return true if there is a left child */
    public boolean hasLeftChild()
    {
        return left != null;
    }

    /** @return true if there is a right child */
    public boolean hasRightChild()
    {
        return right != null;
    }

    /** @return true if the node has no children */
    public boolean isLeaf()
    {
        return left == null && right == null;
    }

    @Override
    public String toString()
    {
        return element;
    }
}
