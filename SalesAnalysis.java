import java.io.*;
import java.util.Scanner;

/**
 * reads weekly sales CSV lines, totals each week, and prints weekly + overall summary
 * @author Divyan Patel
 * @version v1.0
 * @since 11/30/2026
 */

public class SalesAnalysis
{
    public static final int WEEKS_IN_MONTH = 4;
    private double[] weeklyNumber;
    private int lineNumber = 0;
    private String inputFile;

    /**
     * sets input file path and allocates weeklyNumber array to WEEKS_IN_MONTH
     * @param inputFile path to the sales data file
     */
    public SalesAnalysis(String inputFile)
    {
        this.inputFile = inputFile;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }

    /**
     * opens input file, splits each CSV line, and passes tokens to setArrayElement
     * @throws IOException if the input file cannot be opened or read
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine())
        {
            String line = fileScanner.nextLine();
            String[] tokens = line.split(",");
            setArrayElement(tokens);
        }

        fileScanner.close();
    }

    /**
     * parses 7 daily sales values from a split line and stores the weekly total
     * @param inArray string array of daily sales amounts for one week
     */
    private void setArrayElement(String[] inArray)
    {
        double total = 0.0;

        for (String value : inArray)
        {
            total += Double.parseDouble(value);
        }

        weeklyNumber[lineNumber] = total;
        lineNumber++;
    }

    /**
     * prints per-week totals/daily averages and overall monthly summary with min/max weeks
     */
    public void writeOutput()
    {
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        double totalSales = 0.0;
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyNumber.length; i++)
        {
            double weekTotal = weeklyNumber[i];
            double dailySales = weekTotal / 7.0;
            totalSales += weekTotal;

            if (weekTotal < min)
            {
                min = weekTotal;
                minWeek = i;
            }
            if (weekTotal > max)
            {
                max = weekTotal;
                maxWeek = i;
            }

            System.out.println("Week" + (i + 1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n", weekTotal);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", dailySales);
        }

        double avgWeeklySales = totalSales / WEEKS_IN_MONTH;

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", avgWeeklySales);
        System.out.println("Week" + (maxWeek + 1) + " had the highest amount of sales");
        System.out.println("Week" + (minWeek + 1) + " had the lowest amount of sales");
    }
}