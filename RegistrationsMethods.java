import java.io.*;
import java.util.Scanner;

/**
 * Provides file I/O, parsing, and registration expiration filtering for CarOwner records.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class RegistrationsMethods
{
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2026;

    private String inputFileName;
    private String outputFileName;

    /**
     * Prompts the user for valid input CSV and output text file paths.
     */
    public void setFileNames()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String inPath = keyboard.nextLine().trim();
        File inFile = new File(inPath);

        while (!inFile.exists())
        {
            System.out.println("File not found. Please enter a valid path.");
            System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            inPath = keyboard.nextLine().trim();
            inFile = new File(inPath);
        }

        inputFileName = inPath;

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine().trim();
    }

    /**
     * Counts the number of data rows in the CSV file, skipping the header row.
     *
     * @return the number of car owner records in the file
     * @throws IOException if the input file cannot be opened or read
     */
    public int getArraySize() throws IOException
    {
        int count = 0;
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);

        if (input.hasNextLine())
        {
            input.nextLine();
        }

        while (input.hasNextLine())
        {
            String line = input.nextLine();
            if (!line.trim().isEmpty())
            {
                count++;
            }
        }

        input.close();
        return count;
    }

    /**
     * Reads registration records from the CSV file and populates the provided CarOwner array.
     *
     * @param inArray the array to populate with CarOwner objects
     * @throws IOException if the input file cannot be opened or read
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);
        int element = 0;

        if (inputStream.hasNextLine())
        {
            inputStream.nextLine();
        }

        while (inputStream.hasNextLine() && element < inArray.length)
        {
            String input = inputStream.nextLine();
            if (input.trim().isEmpty())
            {
                continue;
            }
            String[] parts = input.split(",");
            String lastName = parts[0].trim();
            String firstName = parts[1].trim();
            String license = parts[2].trim();
            int month = Integer.parseInt(parts[3].trim());
            int year = Integer.parseInt(parts[4].trim());

            inArray[element] = new CarOwner(firstName, lastName, license, month, year);
            element++;
        }

        inputStream.close();
    }

    /**
     * Appends a section header and all CarOwner entries to the output file.
     *
     * @param inMsg the section header message
     * @param inArray the array of CarOwner objects to write
     * @throws IOException if the output file cannot be written
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter out = new PrintWriter(fw);

        out.println(inMsg);
        for (CarOwner owner : inArray)
        {
            out.println(owner.toString());
        }
        out.println();

        out.close();
    }

    /**
     * Returns owners whose registrations are more than 12 months old as of REG_MONTH/REG_YEAR.
     *
     * @param inArray the full array of CarOwner objects
     * @return array of overdue CarOwner objects
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12)
            {
                count++;
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int idx = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12)
            {
                overdue[idx] = inArray[i];
                idx++;
            }
        }

        return overdue;
    }

    /**
     * Returns owners whose registrations are 10 to 12 months old as of REG_MONTH/REG_YEAR.
     *
     * @param inArray the full array of CarOwner objects
     * @return array of CarOwner objects expiring in 3 months or less
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12)
            {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int idx = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12)
            {
                almostDue[idx] = inArray[i];
                idx++;
            }
        }

        return almostDue;
    }

    /**
     * Returns the configured output file path.
     *
     * @return output file path
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}