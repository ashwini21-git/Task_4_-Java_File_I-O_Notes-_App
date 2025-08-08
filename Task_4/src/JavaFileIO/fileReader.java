package JavaFileIO;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class fileReader {

	    public static void readNotes(String filename) 
	    {
	        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) 
	        {
	            String line;
	            System.out.println("Notes from " + filename + ":");
	            while ((line = reader.readLine()) != null) 
	            {
	                System.out.println(line);
	            }
	        }
	        catch (IOException e) 
	        {
	            System.err.println("Error reading notes: " + e.getMessage());
	        }
	    }

	    public static void main(String[] args) 
	    {
	        readNotes("my_notes.txt");
	    }
	}

