import java.util.Scanner;

/**
 * takes city input, trims blank, prints char count, upper/lower case, and 1st char
 * @author Divyan Patel
 * @version v1.0
 * @since 12/19/2026
 */

public class ProChall12
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a city: ");
        String city = keyboard.nextLine().trim();

        if (city.isEmpty())
        {
            System.out.println("No city entered.");
            keyboard.close();
            return;
        }

        System.out.println("The city entered has: " + city.length() + " chars");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
        keyboard.close();
    }
}