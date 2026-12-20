import java.util.Scanner;

/**
 * Validates a date entered in mm/dd/yyyy format, accounting for month lengths and leap years.
 * Parse month, day, and year using Scanner delimiter and substring
 * Validate day bounds and month/leap-year rules
 * Display whether the date is valid or why it is invalid
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 09/25/2026
 */

public class ValidDate
{
    public static void main(String[] args)
    {
        int month;
        int day;
        int year;
        String temp;
        String output = "";
        boolean isValid = false;

        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");

        System.out.print("Enter a date in mm/dd/yyyy format: ");
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1).trim();
        year = Integer.parseInt(temp);

        if (day < 1)
        {
            output = "Cannot have less than 1 day in a month.";
        }
        else if (day > 31)
        {
            output = "Cannot have more than 31 days in a month.";
        }
        else
        {
            switch (month)
            {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    isValid = true;
                    break;

                case 4:
                case 6:
                case 9:
                case 11:
                    if (day <= 30)
                    {
                        isValid = true;
                    }
                    else
                    {
                        output = "Cannot have 31 days for this month.";
                    }
                    break;

                case 2:
                    boolean isLeapYear = (year % 400 == 0) || ((year % 4 == 0) && !(year % 100 == 0));
                    if (isLeapYear)
                    {
                        if (day <= 29)
                        {
                            isValid = true;
                        }
                        else
                        {
                            output = "Cannot have 30 or more days in a leap year.";
                        }
                    }
                    else
                    {
                        if (day <= 28)
                        {
                            isValid = true;
                        }
                        else
                        {
                            output = "Cannot have 29 or more days in a non-leap year.";
                        }
                    }
                    break;

                default:
                    output = "Months must be btw 1 and 12.";
                    break;
            }
        }

        String dateStr = month + "/" + day + "/" + year;
        if (isValid)
        {
            System.out.println(dateStr + " is a valid date.");
        }
        else
        {
            System.out.println(dateStr + " is not a valid date. " + output);
        }
    }
}