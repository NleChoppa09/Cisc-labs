import java.util.Random;

/**
 * generates 3 random ints 0-999, prints bar chart w/ 1 star per 100 using method
 * @author Divyan Patel
 * @version v1.0
 * @since 09/30/2026
 */

public class BarChartMethods
{
    public static void main(String[] args)
    {
        Random generator = new Random();
        int first = generator.nextInt(1000);
        int second = generator.nextInt(1000);
        int third = generator.nextInt(1000);

        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println();

        System.out.println("NUMBER BAR CHART");
        System.out.print("Number 1: ");
        printStars(first);
        System.out.print("Number 2: ");
        printStars(second);
        System.out.print("Number 3: ");
        printStars(third);
    }

    /**
     * prints horizontal stars for each hundred or message if under 100
     * @param input number to scale into stars
     */
    public static void printStars(int input)
    {
        if (input < 100)
        {
            System.out.print("<100 no stars");
        }
        else
        {
            for (int i = 0; i < input / 100; i++)
            {
                System.out.print("*");
            }
        }
        System.out.println();
    }
}