import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class FileInspector
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();

        // Open the chooser in the src directory of the IntelliJ project
        File srcDir = new File(System.getProperty("user.dir") + File.separator + "src");
        chooser.setCurrentDirectory(srcDir);

        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION)
        {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("===== File Contents =====");

        try (BufferedReader reader = Files.newBufferedReader(selectedFile.toPath()))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                // Echo the line
                System.out.println(line);

                lineCount++;
                charCount += line.length();

                // Count words (blank lines contain zero words)
                String trimmed = line.trim();
                if (!trimmed.isEmpty())
                {
                    wordCount += trimmed.split("\\s+").length;
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println();
        System.out.println("===== Summary Report =====");
        System.out.println("File name:           " + selectedFile.getName());
        System.out.println("Number of lines:     " + lineCount);
        System.out.println("Number of words:     " + wordCount);
        System.out.println("Number of characters: " + charCount);
    }
}