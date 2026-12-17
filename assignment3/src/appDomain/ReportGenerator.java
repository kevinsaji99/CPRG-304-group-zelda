package appDomain;

/**
 * Builds the -pf (in-order), -pl (pre-order) and -po (post-order) reports and prints them to the console or the -f output file.
 * <p>
 * TODO: full Javadoc description.
 * </p>
 *
 * @author Tejanpreet Singh Dherdi 
 */

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import utilities.BSTreeADT;
import utilities.Iterator;

public class ReportGenerator
{
	public void generate(BSTreeADT tree, String option, String outputFile)
            throws FileNotFoundException {
        if (outputFile == null) {
            write(tree, option, System.out);
            return;
        }
        try (PrintStream out = new PrintStream(outputFile)) {
            write(tree, option, out);
        }
    }

    private void write(BSTreeADT tree, String option, PrintStream out) {
        Iterator it = switch (option) {
            case "-pf" -> tree.inorderIterator();
            case "-pl" -> tree.preorderIterator();
            case "-po" -> tree.postorderIterator();
            default -> throw new IllegalArgumentException("Unknown option: " + option);
        };
        while (it.hasNext()) {
            String code = it.next();
            out.println(format(code, tree.search(code).getOccurrences(), option));
        }
    }

    private String format(String code, Map<String, List<Integer>> occurrences, String option) {
        StringBuilder line = new StringBuilder(code).append(" ->");
        int frequency = 0;

        for (Map.Entry<String, List<Integer>> file : occurrences.entrySet()) {
            line.append(" [").append(file.getKey());
            if (!option.equals("-pf")) {
                line.append(": ").append(file.getValue().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(", ")));
            }
            line.append("]");
            frequency += file.getValue().size();
        }

        if (option.equals("-po")) {
            line.append(" (Frequency: ").append(frequency).append(")");
        }
        return line.toString();
    }
}
