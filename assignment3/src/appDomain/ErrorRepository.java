
package appDomain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import implementations.BSTree;

/**
 * Stores unique error codes in a BST and stores every file/line occurrence
 * associated with each code. The repository can be serialized so processing
 * additional log files extends the existing data rather than replacing it.
 *
 * @author Gaurab Sapkota
 * @since 2026-12-17
 */
public class ErrorRepository implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** Default persistence file required by the assignment. */
    public static final String DEFAULT_REPOSITORY_FILE = "repository.ser";

    private final BSTree errorCodes;
    private final Map<String, List<ErrorOccurrence>> occurrences;

    /** Creates an empty repository. */
    public ErrorRepository()
    {
        errorCodes = new BSTree();
        occurrences = new LinkedHashMap<>();
    }

    /**
     * Adds one occurrence for an error code, inserting the code into the BST
     * only when it has not already been stored.
     *
     * @param errorCode error code in XXX-1234 format
     * @param occurrence occurrence metadata
     * @throws IllegalArgumentException if the code or occurrence is invalid
     */
    public void addOccurrence(String errorCode, ErrorOccurrence occurrence)
    {
        if (errorCode == null || !errorCode.matches("[A-Z]{3}-[0-9]{4}"))
        {
            throw new IllegalArgumentException("Invalid error code: " + errorCode);
        }

        if (occurrence == null)
        {
            throw new IllegalArgumentException("Occurrence cannot be null.");
        }

        errorCodes.add(errorCode);

        List<ErrorOccurrence> list = occurrences.get(errorCode);

        if (list == null)
        {
            list = new ArrayList<>();
            occurrences.put(errorCode, list);
        }

        list.add(occurrence);
    }

    /**
     * Adds every occurrence from a log-reader result without clearing existing data.
     *
     * @param newOccurrences map of error codes to occurrences
     * @throws IllegalArgumentException if the map is null
     */
    public void addOccurrences(Map<String, List<ErrorOccurrence>> newOccurrences)
    {
        if (newOccurrences == null)
        {
            throw new IllegalArgumentException("Occurrences map cannot be null.");
        }

        for (Map.Entry<String, List<ErrorOccurrence>> entry : newOccurrences.entrySet())
        {
            if (entry.getValue() == null)
            {
                continue;
            }

            for (ErrorOccurrence occurrence : entry.getValue())
            {
                addOccurrence(entry.getKey(), occurrence);
            }
        }
    }

    /** @return the BST containing each distinct error code once */
    public BSTree getTree()
    {
        return errorCodes;
    }

    /** @return the number of distinct error codes */
    public int size()
    {
        return errorCodes.size();
    }

    /**
     * Returns all occurrences for one code.
     *
     * @param errorCode code to look up
     * @return list of occurrences, or a new empty list if the code is unknown
     */
    public List<ErrorOccurrence> getOccurrences(String errorCode)
    {
        List<ErrorOccurrence> result = occurrences.get(errorCode);

        if (result == null)
        {
            return new ArrayList<>();
        }
        else
        {
            return result;
        }
    }

    /**
     * Returns a read-only view of all code-to-occurrence entries.
     *
     * @return unmodifiable map whose occurrence lists are also unmodifiable
     */
    public Map<String, List<ErrorOccurrence>> getAllOccurrences()
    {
        Map<String, List<ErrorOccurrence>> copy = new LinkedHashMap<>();

        for (Map.Entry<String, List<ErrorOccurrence>> entry : occurrences.entrySet())
        {
            copy.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
        }

        return Collections.unmodifiableMap(copy);
    }

    /** Saves this repository to {@code repository.ser} in the working directory. */
    public void save() throws IOException
    {
        save(new File(DEFAULT_REPOSITORY_FILE));
    }

    /**
     * Saves this repository to the specified file.
     *
     * @param file destination file
     * @throws IOException if serialization or file writing fails
     * @throws IllegalArgumentException if file is null
     */
    public void save(File file) throws IOException
    {
        if (file == null)
        {
            throw new IllegalArgumentException("Repository file cannot be null.");
        }

        File parent = file.getAbsoluteFile().getParentFile();

        if (parent != null && !parent.exists() && !parent.mkdirs())
        {
            throw new IOException("Could not create repository directory: " + parent);
        }

        ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(file));

        try
        {
            output.writeObject(this);
        }
        finally
        {
            output.close();
        }
    }

    /**
     * Loads {@code repository.ser}, or returns an empty repository if it does not exist.
     *
     * @return loaded repository or a new empty repository
     * @throws IOException if the file exists but cannot be read
     * @throws ClassNotFoundException if a serialized class is unavailable
     */
    public static ErrorRepository loadOrCreate() throws IOException, ClassNotFoundException
    {
        return loadOrCreate(new File(DEFAULT_REPOSITORY_FILE));
    }

    /**
     * Loads a repository, or creates an empty one when the file is absent.
     *
     * @param file repository file
     * @return loaded repository or a new empty repository
     * @throws IOException if an existing file cannot be read
     * @throws ClassNotFoundException if a serialized class is unavailable
     */
    public static ErrorRepository loadOrCreate(File file)
            throws IOException, ClassNotFoundException
    {
        if (file == null)
        {
            throw new IllegalArgumentException("Repository file cannot be null.");
        }

        if (file.exists())
        {
            return load(file);
        }
        else
        {
            return new ErrorRepository();
        }
    }

    /**
     * Loads a previously saved repository.
     *
     * @param file repository file
     * @return deserialized repository
     * @throws IOException if reading fails or the file contains the wrong object type
     * @throws ClassNotFoundException if a serialized class is unavailable
     */
    public static ErrorRepository load(File file)
            throws IOException, ClassNotFoundException
    {
        if (file == null || !file.isFile())
        {
            throw new IOException("Repository file does not exist: " + file);
        }

        ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file));

        try
        {
            Object saved = input.readObject();

            if (!(saved instanceof ErrorRepository))
            {
                throw new IOException("The file does not contain an ErrorRepository.");
            }

            return (ErrorRepository) saved;
        }
        finally
        {
            input.close();
        }
    }

    /** Loads the default {@code repository.ser} file. */
    public static ErrorRepository load() throws IOException, ClassNotFoundException
    {
        return load(new File(DEFAULT_REPOSITORY_FILE));
    }
}
