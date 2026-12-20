import java.util.Scanner;

/**
 * Calculates the average of three exam scores and determines the letter grade.
 * Read three exam scores using Scanner
 * Compute average using double division
 * Display average to one decimal place with printf and print letter grade
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 09/25/2026
 */

public class ProbChall4
{
    public static void main(String[] args)
    {
        int exam1;
        int exam2;
        int exam3;
        double avg;
        char grade;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter Exam 1 score: ");
        exam1 = keyboard.nextInt();

        System.out.print("Enter Exam 2 score: ");
        exam2 = keyboard.nextInt();

        System.out.print("Enter Exam 3 score: ");
        exam3 = keyboard.nextInt();

        avg = (double) (exam1 + exam2 + exam3) / 3;

        if (avg >= 90)
        {
            grade = 'A';
        }
        else if (avg >= 80)
        {
            grade = 'B';
        }
        else if (avg >= 70)
        {
            grade = 'C';
        }
        else if (avg >= 60)
        {
            grade = 'D';
        }
        else
        {
            grade = 'F';
        }

        System.out.printf("With an avg score of %.1f%n", avg);
        System.out.println("Your grade is: " + grade);
    }
}