import java.util.Scanner;

/**
 * Reads three non-negative integers and displays them in increasing order using nested ifs.
 * Read n1, n2, n3 from keyboard
 * Determine low, med, and high using nested if/else blocks
 * Print sorted values
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 09/25/2026
 */

public class Sorting
{
    public static void main(String[] args)
    {
        int n1;
        int n2;
        int n3;
        int low;
        int med;
        int high;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter three non-negative integers: ");
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();

        if ((n1 <= n2) && (n1 <= n3))
        {
            low = n1;
            if (n2 <= n3)
            {
                med = n2;
                high = n3;
            }
            else
            {
                med = n3;
                high = n2;
            }
        }
        else if (n2 <= n3)
        {
            low = n2;
            if (n1 <= n3)
            {
                med = n1;
                high = n3;
            }
            else
            {
                med = n3;
                high = n1;
            }
        }
        else
        {
            low = n3;
            if (n1 <= n2)
            {
                med = n1;
                high = n2;
            }
            else
            {
                med = n2;
                high = n1;
            }
        }

        System.out.println("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);
    }
}