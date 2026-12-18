package appDomain;

/**
 * Builds the -pf (in-order), -pl (pre-order) and -po (post-order) reports and prints them to the console or the -f output file.
 * <p>
 * Supports an in-order report with file names, a pre-order report with
 *  line numbers, and a post-order report with line numbers and frequency.
 * </p>
 *
 * @author Tejanpreet Singh Dherdi 
 */

import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.Map;
import utilities.Iterator;

public class ReportGenerator
{
	  /**
     * Writes the report chosen by the option.
     *
     * @param repo   the repository holding the tree and occurrences
     * @param option the print option from the command line
     * @param out    where the report is written
     */
    public void generate( ErrorRepository repo, String option, PrintStream out ) {
        boolean files = option.equals(CommandLineArgs.PRINT_FILES);
        boolean lines = option.equals(CommandLineArgs.PRINT_LINES);
        boolean count = option.equals(CommandLineArgs.PRINT_OCCURRENCES);

        Iterator it;
        if (files) it = repo.getTree().inorderIterator();
        else if (lines) it = repo.getTree().preorderIterator();
        else if (count) it = repo.getTree().postorderIterator();
        else throw new IllegalArgumentException("Unknown option: " + option);

        while (it.hasNext()) {
            String code = it.next();
            Map<String, String> byFile = new LinkedHashMap<>();
            int total = 0;

            for (ErrorOccurrence o : repo.getOccurrences(code)) {
                byFile.merge(o.getFileName(), String.valueOf(o.getLineNumber()),
                        (all, next) -> all + ", " + next);
                total++;
            }

            out.print(code + " ->");
            for (Map.Entry<String, String> entry : byFile.entrySet()) {
                out.print(" [" + entry.getKey()
                        + (files ? "" : ": " + entry.getValue()) + "]");
            }
            out.println(count ? " (Frequency: " + total + ")" : "");
        }
    }
}
