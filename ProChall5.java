import java.util.Scanner;

/**
 * counts how many times a trimmed char shows up in a string using a loop
 * @author Divyan Patel
 * @version v1.0
 * @since 12/19/2026
 */

public class ProChall5
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String phrase = keyboard.nextLine();

        System.out.println("Enter the char to be assessed: ");
        String targetInput = keyboard.nextLine().trim();
        char target = targetInput.charAt(0);

        int count = 0;
        for (int i = 0; i < phrase.length(); i++)
        {
            if (phrase.charAt(i) == target)
            {
                count++;
            }
        }

        System.out.println("In the phrase: " + phrase);
        System.out.println("There are " + count + " " + target + "'s");
        keyboard.close();
    }
}