
package appDomain;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reads log files and collects error codes and their occurrence locations.
 * <p>A valid error code must begin at the start of a line and have the form
 * three uppercase letters, a hyphen, and four digits (for example,
 * {@code ABC-1234}). Blank lines and lines without a valid leading code are
 * ignored. Line numbers refer to physical lines in the original file.</p>
 *
 * @author Gaurab Sapkota
 * @since 2026-12-17
 */
public class LogFileReader
{
    private static final Pattern ERROR_CODE_PATTERN =
            Pattern.compile("^([A-Z]{3}-[0-9]{4})(?:\\s|$).*");

    /** Creates a log file reader. */
    public LogFileReader()
    {
    }

    /**
     * Reads a log file and groups occurrences by error code.
     *
     * @param file log file to read
     * @return insertion-ordered map of error codes to their occurrences
     * @throws IOException if the file cannot be read
     * @throws IllegalArgumentException if file is null or is not a regular file
     */
    public Map<String, List<ErrorOccurrence>> readLogFile(File file) throws IOException
    {
        if (file == null || !file.isFile())
        {
            throw new IllegalArgumentException("A valid log file is required.");
        }

        Map<String, List<ErrorOccurrence>> found = new LinkedHashMap<>();
        String displayName = file.getName();

        BufferedReader reader = new BufferedReader(new FileReader(file));

        try
        {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null)
            {
                lineNumber++;

                Matcher matcher = ERROR_CODE_PATTERN.matcher(line);

                if (!line.isBlank() && matcher.matches())
                {
                    String code = matcher.group(1);

                    List<ErrorOccurrence> list = found.get(code);

                    if (list == null)
                    {
                        list = new ArrayList<>();
                        found.put(code, list);
                    }

                    list.add(new ErrorOccurrence(displayName, lineNumber));
                }
            }
        }
        finally
        {
            reader.close();
        }

        return found;
    }

    /**
     * Reads a log file using its path.
     *
     * @param filePath path to the log file
     * @return insertion-ordered map of error codes to their occurrences
     * @throws IOException if the file cannot be read
     * @throws IllegalArgumentException if the path is null, blank, or not a file
     */
    public Map<String, List<ErrorOccurrence>> readLogFile(String filePath) throws IOException
    {
        if (filePath == null || filePath.isBlank())
        {
            throw new IllegalArgumentException("Log file path cannot be blank.");
        }

        return readLogFile(new File(filePath));
    }
}
