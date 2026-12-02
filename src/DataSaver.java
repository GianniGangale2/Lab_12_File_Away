import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        int idCounter = 1;
        boolean more;

        do
        {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            String lastName  = SafeInput.getNonZeroLenString(in, "Enter last name");

            // ID is zero padded to 6 digits: 000001, 000002, ...
            String idNum = String.format("%06d", idCounter);
            System.out.println("Assigned ID number: " + idNum);
            idCounter++;

            String email = SafeInput.getNonZeroLenString(in, "Enter email");
            int yearOfBirth = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 9999);

            String record = firstName + ", " + lastName + ", " + idNum + ", " + email + ", " + yearOfBirth;
            records.add(record);

            more = SafeInput.getYNConfirm(in, "Do you want to enter another record");
        }
        while (more);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter the file name (without extension)");
        if (!fileName.toLowerCase().endsWith(".csv"))
        {
            fileName = fileName + ".csv";
        }

        // Save in the src directory of the IntelliJ project
        File outFile = new File(System.getProperty("user.dir") + File.separator + "src" + File.separator + fileName);

        try
        {
            Files.write(outFile.toPath(), records, StandardCharsets.UTF_8);
            System.out.println();
            System.out.println("Saved " + records.size() + " record(s) to " + outFile.getPath());
        }
        catch (IOException e)
        {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}