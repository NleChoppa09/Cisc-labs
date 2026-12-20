import java.util.Scanner;

/**
 * asks how many seconds, loops 1..n & calls getDistance(), prints aligned table
 * @author Divyan Patel
 * @version v1.0
 * @since 10/12/2026
 */

public class FallingDistance
{
    public static final double ACCELERATION = 9.8;

    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter how many seconds to compute: ");
        int numOfSecs = keyboard.nextInt();

        System.out.println("Time (secs) | Distance (m)");
        System.out.println("------------+-------------");

        for (int sec = 1; sec <= numOfSecs; sec++)
        {
            double distance = getDistance(sec);
            System.out.printf("%-11d | %12.1f%n", sec, distance);
        }

        keyboard.close();
    }

    /**
     * computes free-fall distance for given seconds using 0.5 * g * t^2
     * @param seconds elapsed time in seconds
     * @return distance fallen in meters
     */
    public static double getDistance(int seconds)
    {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
}