import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        boolean addMore = true;
        int recordID = 1;

        System.out.println("---- DATA ENTRY MODE ----");

        while (addMore)
        {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name");

            String idNumber = String.format("%06d", recordID);

            String email = SafeInput.getNonZeroLenString(in, "Enter Email");

            int yearOfBirth = SafeInput.getRangedInt(in, "Enter Year of Birth", 1900, 2025);

            String record = firstName + ", " + lastName + ", " + idNumber + ", " + email + ", " + yearOfBirth;

            records.add(record);

            recordID++;

            addMore = SafeInput.getYNConfirm(in, "Add another record?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name (without extension)") + ".csv";

        try
        {
            FileWriter writer = new FileWriter("./src/" + fileName);

            for (String rec : records)
            {
                writer.write(rec + "\n");
            }

            writer.close();

            System.out.println("\n---- DATA SAVED SUCCESSFULLY ----");
            System.out.println("File created: " + fileName);
            System.out.println("Records written: " + records.size());
            System.out.println("Location: project src directory");
        }
        catch (IOException e)
        {
            System.out.println("An error occured");
            e.printStackTrace();
        }

        System.out.println("\nProgram complete.");
    }
}
