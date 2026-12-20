import java.io.*;
import java.util.Scanner;

/**
 * reads grade lines from file until -1 sentinel, counts A-F/min/max/avg, writes report
 * @author Divyan Patel
 * @version v1.0
 * @since 10/12/2026
 */

public class Grades
{
    public static void main(String[] args) throws IOException
    {
        String inFile = getInFile();
        String outFile = getOutFile();
        processFile(inFile, outFile);
    }

    /**
     * prompts for input file path until an existing file is found
     * @return verified input file path
     * @throws IOException if file check fails
     */
    public static String getInFile() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        String fileName = keyboard.nextLine().trim();
        File file = new File(fileName);

        while (!file.exists())
        {
            System.out.println("Input file cannot be found.");
            System.out.print("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine().trim();
            file = new File(fileName);
        }

        return fileName;
    }

    /**
     * prompts for output file path
     * @return output file path
     */
    public static String getOutFile()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine().trim();
    }

    /**
     * reads scores per line until -1, computes grade counts/min/max/avg, writes output file
     * @param inFileName path to input text file
     * @param inOutFile path to output text file
     * @throws IOException if file reading or writing fails
     */
    public static void processFile(String inFileName, String inOutFile) throws IOException
    {
        File inFile = new File(inFileName);
        Scanner inStream = new Scanner(inFile);
        PrintWriter outStream = new PrintWriter(inOutFile);

        int set = 1;

        while (inStream.hasNextLine())
        {
            String line = inStream.nextLine().trim();
            if (line.isEmpty())
            {
                continue;
            }

            Scanner lineScanner = new Scanner(line);
            int number = lineScanner.nextInt();

            int aCount = 0;
            int bCount = 0;
            int cCount = 0;
            int dCount = 0;
            int fCount = 0;
            int total = 0;
            int count = 0;
            int min = number;
            int max = number;

            while (number != -1)
            {
                if (number < min)
                {
                    min = number;
                }
                if (number > max)
                {
                    max = number;
                }

                total += number;
                count++;

                if (number >= 90)
                {
                    aCount++;
                }
                else if (number >= 80)
                {
                    bCount++;
                }
                else if (number >= 70)
                {
                    cCount++;
                }
                else if (number >= 60)
                {
                    dCount++;
                }
                else
                {
                    fCount++;
                }

                number = lineScanner.nextInt();
            }

            lineScanner.close();

            outStream.println("Set " + set + " of grades calculated");
            set++;

            if (count == 0)
            {
                outStream.println("No grades to average");
            }
            else
            {
                double avg = (double) total / count;
                outStream.println("Number of As: " + aCount);
                outStream.println("Number of Bs: " + bCount);
                outStream.println("Number of Cs: " + cCount);
                outStream.println("Number of Ds: " + dCount);
                outStream.println("Number of Fs: " + fCount);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                outStream.printf("The avg score is: %.1f%n", avg);
            }
        }

        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + inOutFile);

        inStream.close();
        outStream.close();
    }
}