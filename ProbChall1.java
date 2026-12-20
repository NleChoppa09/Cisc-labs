import java.util.Scanner;

/**
 * Converts an integer from 1 to 3 into its Roman numeral using a switch statement
 * Read integer from keyboard
 * Switch on 1, 2, 3 with break statements
 * Print error message in default case
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 09/25/2026
 */

public class ProbChall1
{
    public static void main(String[] args)
    {
        int number;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a number between 1 and 3: ");
        number = keyboard.nextInt();

        switch (number)
        {
            case 1:
                System.out.println("1 converted to Roman Numeral is I");
                break;
            case 2:
                System.out.println("2 converted to Roman Numeral is II");
                break;
            case 3:
                System.out.println("3 converted to Roman Numeral is III");
                break;
            default:
                System.out.println(number + " was not a valid number, must be 1->3");
                break;
        }
    }
}