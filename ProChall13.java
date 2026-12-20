import java.util.Scanner;

/**
 * reads meal price, calculates 6.75% tax & 20% tip from final constants, prints formatted total
 * @author Divyan Patel
 * @version v1.0
 * @since 12/19/2026
 */

public class ProChall13
{
    public static void main(String[] args)
    {
        double meal, total, taxAmount, tipAmount;
        final double TAX = 0.0675;
        final double TIP = 0.20;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter meal amount: $");
        meal = keyboard.nextDouble();
        taxAmount = meal * TAX;
        tipAmount = meal * TIP;
        total = meal + taxAmount + tipAmount;

        System.out.printf("\nThe tax is: $%,.2f", taxAmount);
        System.out.printf("\nThe tip amount is: $%,.2f", tipAmount);
        System.out.printf("\nThe meal cost with tax and tip is: $%,.2f", total);
        keyboard.close();
    }
}