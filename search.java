import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;


public class search {
	

	public static List<String> MatchLines(String content, String pattern)
	{

		List<String> lines = content.lines().collect(Collectors.toList());

		List<String> matchedLines = new ArrayList<>();

		for (String line : lines)
		{
			if (line.contains(pattern))
			{
				matchedLines.add(line);
			}
		}

		return matchedLines;

	}

    public static void main (String [] args) {
	
		// See if we have the correct number of input parameters
		if (args.length != 2) {
		    System.err.println ("You must provide 2 arguments, a pattern and a file");
		    System.exit(1);
		}


		String pattern = args[0];
		String filePath = args[1];

		String content = "";

		try 
		{
			content = Files.readString(Paths.get(filePath));
		}
		catch (IOException e) 
		{
			System.err.println("The file could not be read");
		    System.exit(1);
		}
		
		List<String> lines = MatchLines(content, pattern);

		for (String line : lines)
		{
			System.out.println(line);
		}

		
    }

}
