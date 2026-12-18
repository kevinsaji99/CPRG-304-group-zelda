package implementations;

import java.io.Serializable;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304
 * at SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality
 * for all standard BST operations, including insertion, search, removal of
 * minimum and maximum nodes, and three styles of tree traversal via
 * iterators. Elements are ordered using the natural lexicographic ordering
 * of {@link String} via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 *
 * @author Adrian Gorny
 */
public class BSTree implements BSTreeADT, Serializable
{
    private static final long serialVersionUID = 1L;

    private BSTreeNode root;
    private int size;

    /** Creates an empty tree. */
    public BSTree()
    {
        root = null;
        size = 0;
    }

    /**
     * Creates a tree with one element as the root.
     *
     * @param element the first value
     */
    public BSTree( String element )
    {
        this();
        add( element );
    }

    @Override
    public BSTreeNode getRoot() throws NullPointerException
    {
        if ( root == null )
        {
            throw new NullPointerException( "The tree is empty." );
        }
        return root;
    }

    /** Height counts nodes, so a tree with just a root has height 1. */
    @Override
    public int getHeight()
    {
        return height( root );
    }

    private int height( BSTreeNode node )
    {
        if ( node == null )
        {
            return 0;
        }
        return 1 + Math.max( height( node.getLeft() ), height( node.getRight() ) );
    }

    @Override
    public int size()
    {
        return size;
    }

    @Override
    public boolean isEmpty()
    {
        return size == 0;
    }

    @Override
    public void clear()
    {
        root = null;
        size = 0;
    }

    @Override
    public boolean contains( String entry ) throws NullPointerException
    {
        return search( entry ) != null;
    }

    @Override
    public BSTreeNode search( String entry ) throws NullPointerException
    {
        if ( entry == null )
        {
            throw new NullPointerException( "Cannot search for null." );
        }
        BSTreeNode current = root;
        while ( current != null )
        {
            int cmp = entry.compareTo( current.getElement() );
            if ( cmp == 0 )
            {
                return current;
            }
            current = ( cmp < 0 ) ? current.getLeft() : current.getRight();
        }
        return null;
    }

    @Override
    public boolean add( String newEntry ) throws NullPointerException
    {
        if ( newEntry == null )
        {
            throw new NullPointerException( "Cannot add null to the tree." );
        }
        if ( root == null )
        {
            root = new BSTreeNode( newEntry );
            size++;
            return true;
        }
        BSTreeNode current = root;
        while ( true )
        {
            int cmp = newEntry.compareTo( current.getElement() );
            if ( cmp == 0 )
            {
                return false; // no duplicates
            }
            if ( cmp < 0 )
            {
                if ( current.getLeft() == null )
                {
                    current.setLeft( new BSTreeNode( newEntry ) );
                    size++;
                    return true;
                }
                current = current.getLeft();
            }
            else
            {
                if ( current.getRight() == null )
                {
                    current.setRight( new BSTreeNode( newEntry ) );
                    size++;
                    return true;
                }
                current = current.getRight();
            }
        }
    }

    @Override
    public BSTreeNode findMin()
    {
        if ( root == null )
        {
            return null;
        }
        BSTreeNode current = root;
        while ( current.getLeft() != null )
        {
            current = current.getLeft();
        }
        return current;
    }

    @Override
    public BSTreeNode findMax()
    {
        if ( root == null )
        {
            return null;
        }
        BSTreeNode current = root;
        while ( current.getRight() != null )
        {
            current = current.getRight();
        }
        return current;
    }

    @Override
    public BSTreeNode removeMin()
    {
        if ( root == null )
        {
            return null;
        }
        BSTreeNode parent = null;
        BSTreeNode current = root;
        while ( current.getLeft() != null )
        {
            parent = current;
            current = current.getLeft();
        }
        // the min's right subtree takes its place
        if ( parent == null )
        {
            root = current.getRight();
        }
        else
        {
            parent.setLeft( current.getRight() );
        }
        current.setRight( null );
        size--;
        return current;
    }

    @Override
    public BSTreeNode removeMax()
    {
        if ( root == null )
        {
            return null;
        }
        BSTreeNode parent = null;
        BSTreeNode current = root;
        while ( current.getRight() != null )
        {
            parent = current;
            current = current.getRight();
        }
        // the max's left subtree takes its place
        if ( parent == null )
        {
            root = current.getLeft();
        }
        else
        {
            parent.setRight( current.getLeft() );
        }
        current.setLeft( null );
        size--;
        return current;
    }

    // TODO (Member 2): replace these placeholders with the real iterators.

    @Override
    public Iterator inorderIterator()
    {
        return new InorderIterator(root);
    }

    @Override
    public Iterator preorderIterator()
    {
        return new PreorderIterator(root);
    }

    @Override
    public Iterator postorderIterator()
    {
        return new PostorderIterator(root);
    }
}
