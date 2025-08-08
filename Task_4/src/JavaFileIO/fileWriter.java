package JavaFileIO;
import java.io.FileWriter;
import java.io.IOException;

public class fileWriter {
	
	    public static void writeNote(String filename, String noteContent) 
	    {
	        try (FileWriter writer = new FileWriter(filename, true)) 
	        { 
	            writer.write(noteContent + System.lineSeparator()); 
	            System.out.println("Note successfully written to Text File  " + filename);
	        } 
	        catch (IOException e) 
	        {
	            System.err.println("Error writing note text file: " + e.getMessage());
	        }
	    }

	    public static void main(String[] args) 
	    {
		       writeNote("my_notes.txt", "Another important thought.");
	    }
	}

