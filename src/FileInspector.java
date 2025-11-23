import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.CREATE;

public class FileInspector
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            File workingDirectory = new File(System.getProperty("user.dir") + "/src");
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
                String fileName = selectedFile.getName();
                Path file = selectedFile.toPath();

                InputStream in =
                        new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(in));

                int lineNumber = 0;

                while (reader.ready())
                {
                    rec = reader.readLine();
                    lineNumber++;
                    lineCount++;

                    if (rec.trim().length() > 0)
                    {
                        String[] words = rec.trim().split("\\s+");
                        wordCount += words.length;
                    }

                    charCount += rec.length();

                    System.out.printf("Line %3d: %s%n", lineNumber, rec);
                }
                reader.close();

                System.out.println("\n------ FILE SUMMARY REPORT ------");
                System.out.println("File Name: " + fileName);
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);
                System.out.println("----------------------------------");

            }
            else
            {
                System.out.println("No file selected! Run the program again and choose a file.");
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("A file was not selected");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
