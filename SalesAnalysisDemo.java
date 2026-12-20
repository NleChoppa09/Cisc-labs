import java.io.*;
import java.util.Scanner;

/**
 * prompts for SalesData.txt path until it exists, then runs SalesAnalysis
 * @author Divyan Patel
 * @version v1.0
 * @since 11/30/2026
 */

public class SalesAnalysisDemo
{
    public static void main(String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the path to the SalesData.txt file: ");
        String fileName = keyboard.nextLine().trim();
        File file = new File(fileName);

        while (!file.exists())
        {
            System.out.println("File cannot be found. Try again.");
            System.out.print("Enter the path to the SalesData.txt file: ");
            fileName = keyboard.nextLine().trim();
            file = new File(fileName);
        }

        SalesAnalysis sa = new SalesAnalysis(fileName);
        sa.processFile();
        sa.writeOutput();
        keyboard.close();
    }
}