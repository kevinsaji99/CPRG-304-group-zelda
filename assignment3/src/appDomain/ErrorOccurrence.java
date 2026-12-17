package appDomain;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represents one appearance of an error code in a log file.
 * <p>An occurrence records the name of the source file and the one-based
 * physical line number on which the error code was found.</p>
 *
 * @author Gaurab Sapkota
 * @since 2026-12-12
 */
public class ErrorOccurrence implements Serializable
{
    private static final long serialVersionUID = 1L;

    private final String fileName;
    private final int lineNumber;

    /**
     * Creates occurrence metadata.
     *
     * @param fileName name or path of the log file
     * @param lineNumber one-based line number in the log file
     * @throws IllegalArgumentException if fileName is blank or lineNumber is less than 1
     */
    public ErrorOccurrence(String fileName, int lineNumber)
    {
        if (fileName == null || fileName.isBlank())
        {
            throw new IllegalArgumentException("File name cannot be null or blank.");
        }
        if (lineNumber < 1)
        {
            throw new IllegalArgumentException("Line number must be at least 1.");
        }
        this.fileName = fileName;
        this.lineNumber = lineNumber;
    }

    /** @return the log file name or path */
    public String getFileName()
    {
        return fileName;
    }

    /** @return the one-based line number */
    public int getLineNumber()
    {
        return lineNumber;
    }

    @Override
    public String toString()
    {
        return fileName + ":" + lineNumber;
    }

    @Override
    public boolean equals(Object other)
    {
        if (this == other) return true;
        if (!(other instanceof ErrorOccurrence)) return false;
        ErrorOccurrence that = (ErrorOccurrence) other;
        return lineNumber == that.lineNumber && fileName.equals(that.fileName);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(fileName, lineNumber);
    }
}
