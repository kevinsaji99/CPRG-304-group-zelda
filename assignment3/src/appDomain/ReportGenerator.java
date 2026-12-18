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
import java.util.ArrayList;
import java.util.List;

import utilities.Iterator;

public class ReportGenerator
{
	/**
	 * Prints the report for the chosen option, one line per error code.
	 *
	 * @param repo the error codes and their occurrences
	 * @param option the report option: {@code -pf}, {@code -pl} or {@code -po}
	 * @param out where to print the report (the console or the output file)
	 */
	public void generate( ErrorRepository repo, String option, PrintStream out )
	{
		Iterator it;
		if( option.equals( CommandLineArgs.PRINT_FILES ) )
		{
			it = repo.getTree().inorderIterator();
		}
		else if( option.equals( CommandLineArgs.PRINT_LINES ) )
		{
			it = repo.getTree().preorderIterator();
		}
		else
		{
			it = repo.getTree().postorderIterator();
		}

		while( it.hasNext() )
		{
			String code = it.next();
			out.println( formatLine( code, repo.getOccurrences( code ), option ) );
		}
	}

	/**
	 * Builds the report line for one error code, for example
	 * {@code QTR-4821 -> [log1.txt: 1, 8] (Frequency: 2)}.
	 *
	 * @param code the error code
	 * @param occurrences every place the error code was found
	 * @param option the report option, which decides what is included
	 * @return the report line
	 */
	private String formatLine( String code, List<ErrorOccurrence> occurrences, String option )
	{
		String line = code + " ->";

		for( String file : getFileNames( occurrences ) )
		{
			line += " [" + file;
			if( !option.equals( CommandLineArgs.PRINT_FILES ) )
			{
				line += ": " + getLineNumbers( occurrences, file );
			}
			line += "]";
		}

		if( option.equals( CommandLineArgs.PRINT_OCCURRENCES ) )
		{
			line += " (Frequency: " + occurrences.size() + ")";
		}
		return line;
	}

	/**
	 * Returns each file an error code occurs in, listed once, in the order
	 * the files were first found.
	 *
	 * @param occurrences every place the error code was found
	 * @return the file names, without repeats
	 */
	private List<String> getFileNames( List<ErrorOccurrence> occurrences )
	{
		List<String> files = new ArrayList<String>();
		for( ErrorOccurrence occurrence : occurrences )
		{
			if( !files.contains( occurrence.getFileName() ) )
			{
				files.add( occurrence.getFileName() );
			}
		}
		return files;
	}

	/**
	 * Returns the line numbers where an error code occurs in one file,
	 * separated by commas, for example {@code 1, 8}.
	 *
	 * @param occurrences every place the error code was found
	 * @param file the file to list line numbers for
	 * @return the line numbers in that file
	 */
	private String getLineNumbers( List<ErrorOccurrence> occurrences, String file )
	{
		String numbers = "";
		for( ErrorOccurrence occurrence : occurrences )
		{
			if( occurrence.getFileName().equals( file ) )
			{
				if( !numbers.isEmpty() )
				{
					numbers += ", ";
				}
				numbers += occurrence.getLineNumber();
			}
		}
		return numbers;
	}
}
