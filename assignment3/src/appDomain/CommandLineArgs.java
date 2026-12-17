package appDomain;

/**
 * Helper class that reads and checks the command-line arguments of the
 * Tracker application.
 * <p>
 * The program is run as:
 * {@code java -jar Tracker.jar <input.txt> -pf/-pl/-po [-f<output.txt>]}
 * where {@code <input.txt>} is the log file to process, {@code -pf},
 * {@code -pl} or {@code -po} chooses the report, and the optional
 * {@code -f<output.txt>} sends the report to a file instead of the console.
 * </p>
 * <p>
 * The arguments are assumed to be in the order shown, as the assignment
 * allows. If they are not valid, {@link #isValid()} returns {@code false} and
 * {@link #getError()} describes what is wrong.
 * </p>
 *
 * @author Kevin Saji
 */
public class CommandLineArgs
{
	/** Option that prints each error code in-order, with the files it occurs in. */
	public static final String PRINT_FILES = "-pf";

	/** Option that prints each error code in pre-order, with its files and line numbers. */
	public static final String PRINT_LINES = "-pl";

	/** Option that prints each error code in post-order, with its files, line numbers and frequency. */
	public static final String PRINT_OCCURRENCES = "-po";

	/** Usage line shown when the arguments are not valid. */
	public static final String USAGE = "Usage: java -jar Tracker.jar <input.txt> -pf/-pl/-po [-f<output.txt>]";

	/** Path of the log file to process. */
	private String inputFile;

	/** Report option chosen by the user (-pf, -pl or -po). */
	private String option;

	/** Path of the output file, or {@code null} if the report goes to the console. */
	private String outputFile;

	/** Description of what is wrong with the arguments, or {@code null} if they are valid. */
	private String error;

	/**
	 * Reads and checks the command-line arguments.
	 *
	 * @param args the arguments passed to {@code main}
	 */
	public CommandLineArgs( String[] args )
	{
		error = parse( args );
	}

	/**
	 * Stores the input file, report option and optional output file, checking
	 * each one in order and stopping at the first problem.
	 *
	 * @param args the arguments passed to {@code main}
	 * @return a message describing the problem, or {@code null} if the
	 *         arguments are valid
	 */
	private String parse( String[] args )
	{
		if( args.length < 2 || args.length > 3 )
		{
			return "expected 2 or 3 arguments but got " + args.length + ".";
		}

		inputFile = args[0].trim();
		if( inputFile.startsWith( "-" ) )
		{
			return "the first argument must be the input file, not \"" + args[0] + "\".";
		}

		option = args[1].trim().toLowerCase();
		if( !option.equals( PRINT_FILES ) && !option.equals( PRINT_LINES )
				&& !option.equals( PRINT_OCCURRENCES ) )
		{
			return "unknown option \"" + args[1] + "\". Use -pf, -pl or -po.";
		}

		if( args.length == 3 )
		{
			// The output file name is attached to the flag, for example -freport.txt
			String arg = args[2].trim();
			if( arg.length() < 3 || !arg.substring( 0, 2 ).toLowerCase().equals( "-f" ) )
			{
				return "the third argument must be -f followed by the output file name, for example -freport.txt";
			}
			outputFile = arg.substring( 2 );
		}

		return null;
	}

	/**
	 * Returns whether the arguments are valid.
	 *
	 * @return {@code true} if the arguments are valid, {@code false} otherwise
	 */
	public boolean isValid()
	{
		return error == null;
	}

	/**
	 * Returns the description of what is wrong with the arguments.
	 *
	 * @return the error message, or {@code null} if the arguments are valid
	 */
	public String getError()
	{
		return error;
	}

	/**
	 * Returns the path of the log file to process.
	 *
	 * @return the input file path
	 */
	public String getInputFile()
	{
		return inputFile;
	}

	/**
	 * Returns the report option chosen by the user.
	 *
	 * @return {@link #PRINT_FILES}, {@link #PRINT_LINES} or
	 *         {@link #PRINT_OCCURRENCES}
	 */
	public String getOption()
	{
		return option;
	}

	/**
	 * Returns the path of the output file given with {@code -f}.
	 *
	 * @return the output file path, or {@code null} if the report goes to the
	 *         console
	 */
	public String getOutputFile()
	{
		return outputFile;
	}

	/**
	 * Returns whether the report should be written to a file instead of the
	 * console.
	 *
	 * @return {@code true} if {@code -f<output.txt>} was given, {@code false}
	 *         otherwise
	 */
	public boolean hasOutputFile()
	{
		return outputFile != null;
	}
}
