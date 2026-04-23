import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {
	public static void main(String[] args)
	{
		try
		{
			FileWriter writer = new FileWriter("Sample.txt");
			writer.write("First file \n written by me \n in java");
			writer.append("\n\nTesting append method");
			writer.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}
