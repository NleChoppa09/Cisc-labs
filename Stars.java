import java.util.Scanner;

/**
 * gets max width, bumps even width up by 1, prints diamond w/ nested loops
 * @author Divyan Patel
 * @version v1.0
 * @since 09/29/2026
 */

public class Stars
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter max width for stars: ");
        int width = keyboard.nextInt();

        if (width % 2 == 0)
        {
            width++;
        }

        int maxLine = width / 2 + 1;

        for (int line = 1; line <= maxLine; line++)
        {
            for (int spaces = 1; spaces <= maxLine - line; spaces++)
            {
                System.out.print(" ");
            }
            for (int stars = 1; stars <= line * 2 - 1; stars++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int line = maxLine - 1; line >= 1; line--)
        {
            for (int spaces = 1; spaces <= maxLine - line; spaces++)
            {
                System.out.print(" ");
            }
            for (int stars = 1; stars <= line * 2 - 1; stars++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        keyboard.close();
    }
}