import java.util.Scanner;

/**
 * asks for first, middle, last name w/ Scanner, grabs 1st letter of each w/ charAt(0), prints full name & initials
 * @author Divyan Patel
 * @version v1.0
 * @since 12/19/2026
 */

public class ProChall2
{
    public static void main(String[] args)
    {
        String firstName, middleName, lastName;
        char firstInit, middleInit, lastInit;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        firstName = keyboard.nextLine();
        System.out.print("Enter your middle name: ");
        middleName = keyboard.nextLine();
        System.out.print("Enter your last name: ");
        lastName = keyboard.nextLine();

        firstInit = firstName.charAt(0);
        middleInit = middleName.charAt(0);
        lastInit = lastName.charAt(0);

        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);
        keyboard.close();
    }
}