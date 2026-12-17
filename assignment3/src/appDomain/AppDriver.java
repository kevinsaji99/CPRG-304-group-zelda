package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.Map;

/**
 * Entry point for the Tracker application, which keeps track of the error
 * codes found in log files using a binary search tree.
 * <p>
 * Each run checks the command-line arguments, restores the tree saved by
 * earlier runs from {@code repository.ser} (or starts a new one), adds every
 * error code in the input file, saves the tree again, and prints the chosen
 * report to the console or to the output file.
 * </p>
 * <p>
 * Problems such as invalid arguments, a missing input file or a damaged
 * {@code repository.ser} are reported with a message instead of an exception.
 * </p>
 *
 * @author Kevin Saji
 */
public class AppDriver
{
	/** Name of the file the repository is saved to between runs. */
	private static final String REPOSITORY_FILE = ErrorRepository.DEFAULT_REPOSITORY_FILE;

	/**
	 * Runs the Tracker application and reports any unexpected error with a
	 * message instead of a stack trace.
	 *
	 * @param args the command-line arguments:
	 *             {@code <input.txt> -pf/-pl/-po [-f<output.txt>]}
	 */
	public static void main( String[] args )
	{
		try
		{
			run( args );
		}
		catch( RuntimeException e )
		{
			System.out.println( "Error: the program stopped unexpectedly: " + e );
		}
	}

	/**
	 * Checks the arguments, adds the error codes in the input file to the
	 * repository, saves it and prints the report.
	 * <p>
	 * Stops with a message at the first problem.
	 * </p>
	 *
	 * @param args the command-line arguments
	 */
	private static void run( String[] args )
	{
		CommandLineArgs arguments = new CommandLineArgs( args );
		if( !arguments.isValid() )
		{
			System.out.println( "Error: " + arguments.getError() );
			System.out.println( CommandLineArgs.USAGE );
			return;
		}

		File inputFile = new File( arguments.getInputFile() );
		String error = validate( inputFile );
		if( error != null )
		{
			System.out.println( "Error: " + error );
			return;
		}

		ErrorRepository repository = loadRepository();
		if( repository == null )
		{
			return;
		}

		Map<String, List<ErrorOccurrence>> found;
		try
		{
			found = new LogFileReader().readLogFile( inputFile );
		}
		catch( IOException e )
		{
			System.out.println( "Error: could not read \"" + inputFile.getPath() + "\": " + e.getMessage() );
			return;
		}

		repository.addOccurrences( found );
		System.out.println( "Processed " + inputFile.getName() + ": "
				+ countOccurrences( found ) + " error codes found." );

		// Save before printing so this file is included in the next run.
		saveRepository( repository );
		printReport( repository, arguments );
	}

	/**
	 * Checks that the input file exists, is not a folder, and can be read.
	 *
	 * @param file the input file
	 * @return a message describing the problem, or {@code null} if the file
	 *         can be read
	 */
	private static String validate( File file )
	{
		if( !file.exists() )
		{
			return "file \"" + file.getPath() + "\" does not exist.";
		}
		if( file.isDirectory() )
		{
			return "\"" + file.getPath() + "\" is a folder, not a file.";
		}
		if( !file.canRead() )
		{
			return "file \"" + file.getPath() + "\" cannot be read.";
		}
		return null;
	}

	/**
	 * Restores the repository saved by earlier runs, or creates an empty one
	 * if {@code repository.ser} does not exist yet.
	 *
	 * @return the repository, or {@code null} if {@code repository.ser} could
	 *         not be read
	 */
	private static ErrorRepository loadRepository()
	{
		try
		{
			return ErrorRepository.loadOrCreate( new File( REPOSITORY_FILE ) );
		}
		catch( IOException e )
		{
			System.out.println( "Error: could not read " + REPOSITORY_FILE + ": " + e.getMessage() );
			System.out.println( "The file may be damaged. Delete it to start a new repository." );
		}
		catch( ClassNotFoundException e )
		{
			System.out.println( "Error: " + REPOSITORY_FILE + " was saved by a different version of the program." );
			System.out.println( "Delete it to start a new repository." );
		}
		return null;
	}

	/**
	 * Saves the repository so the next run includes this file. If saving
	 * fails, a warning is shown and the report is still printed.
	 *
	 * @param repository the repository to save
	 */
	private static void saveRepository( ErrorRepository repository )
	{
		try
		{
			repository.save( new File( REPOSITORY_FILE ) );
		}
		catch( IOException e )
		{
			System.out.println( "Warning: could not save " + REPOSITORY_FILE + ": " + e.getMessage() );
			System.out.println( "This file will not be included next time." );
		}
	}

	/**
	 * Counts the error code occurrences found in the input file, including
	 * repeated codes.
	 *
	 * @param found each error code found, with its list of occurrences
	 * @return the total number of occurrences
	 */
	private static int countOccurrences( Map<String, List<ErrorOccurrence>> found )
	{
		int count = 0;
		for( List<ErrorOccurrence> occurrences : found.values() )
		{
			count += occurrences.size();
		}
		return count;
	}

	/**
	 * Prints the chosen report to the console, or to the output file if
	 * {@code -f<output.txt>} was given.
	 *
	 * @param repository the error codes and their occurrences
	 * @param arguments the checked command-line arguments
	 */
	private static void printReport( ErrorRepository repository, CommandLineArgs arguments )
	{
		ReportGenerator generator = new ReportGenerator();

		if( !arguments.hasOutputFile() )
		{
			generator.generate( repository, arguments.getOption(), System.out );
			return;
		}

		try
		{
			PrintStream out = new PrintStream( arguments.getOutputFile() );
			generator.generate( repository, arguments.getOption(), out );
			out.close();
			System.out.println( "Report saved to " + arguments.getOutputFile() );
		}
		catch( FileNotFoundException e )
		{
			System.out.println( "Error: could not create the output file \"" + arguments.getOutputFile() + "\"." );
		}
	}
}
