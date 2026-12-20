import java.util.Scanner;

/**
 * tests ints for primality via testForPrime() in do-while loop until user quits
 * @author Divyan Patel
 * @version v1.0
 * @since 10/12/2026
 */

public class Prime
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        String playAgain;

        do
        {
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            int number = keyboard.nextInt();

            boolean isPrime = testForPrime(number);
            if (isPrime)
            {
                System.out.println(number + " is prime");
            }
            else
            {
                System.out.println(number + " is not prime");
            }

            System.out.print("Enter yes to test another number, no to quit. ");
            playAgain = keyboard.next();
        }
        while (playAgain.equalsIgnoreCase("yes"));

        keyboard.close();
    }

    /**
     * checks if int is prime by testing divisors up to sqrt(inNumber)
     * @param inNumber whole number to test
     * @return true if prime, false otherwise
     */
    public static boolean testForPrime(int inNumber)
    {
        if (inNumber <= 1)
        {
            return false;
        }

        int inNumberSqRt = (int) Math.sqrt(inNumber);
        boolean isPrimeMeth = true;

        for (int i = 2; isPrimeMeth && i <= inNumberSqRt; i++)
        {
            if (inNumber % i == 0)
            {
                isPrimeMeth = false;
            }
        }

        return isPrimeMeth;
    }
}