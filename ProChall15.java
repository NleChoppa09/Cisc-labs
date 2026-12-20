import java.util.Scanner;

/**
 * asks shares + price per share, computes stock cost, 2% broker commission (final), and total cost
 * @author Divyan Patel
 * @version v1.0
 * @since 12/19/2026
 */

public class ProChall15
{
    public static void main(String[] args)
    {
        double pricePerShare, totalCostShares, commission, total;
        int shares;
        final double COMM_RATE = 0.02;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter number of shares purchased: ");
        shares = keyboard.nextInt();
        System.out.print("Enter price per share: $");
        pricePerShare = keyboard.nextDouble();

        totalCostShares = shares * pricePerShare;
        commission = totalCostShares * COMM_RATE;
        total = totalCostShares + commission;

        System.out.printf("Total cost of shares are: $%,.2f\nCommission cost is: $%,.2f\nTotal Cost is: $%,.2f",
                totalCostShares, commission, total);
        keyboard.close();
    }
}