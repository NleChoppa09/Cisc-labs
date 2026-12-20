import java.util.Scanner;

/**
 * reads temp + unit (C/F), traps bad letters in while pit, converts w/ printf & do-while loop
 * @author Divyan Patel
 * @version v1.0
 * @since 09/29/2026
 */

public class Temperature
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        String again;

        do
        {
            System.out.print("Enter a whole number, a space, and C or F (ie 100 F converts to Cels): ");
            int inputTemp = keyboard.nextInt();
            char inputUnit = Character.toUpperCase(keyboard.next().trim().charAt(0));

            while (inputUnit != 'C' && inputUnit != 'F')
            {
                System.out.print("Enter C to convert to F or vice versa: ");
                inputUnit = Character.toUpperCase(keyboard.next().trim().charAt(0));
            }

            if (inputUnit == 'F')
            {
                double output = (inputTemp - 32) * 5.0 / 9.0;
                System.out.printf("%dF converted is: %.1fC\n", inputTemp, output);
            }
            else
            {
                double output = inputTemp * 9.0 / 5.0 + 32;
                System.out.printf("%dC converted is: %.1fF\n", inputTemp, output);
            }

            System.out.print("Do you want to calculate another temp? If so, enter yes otherwise no: ");
            again = keyboard.next();
        }
        while (again.equalsIgnoreCase("yes"));

        keyboard.close();
    }
}