/**
 * Represents an adjunct employee paid by hours and hourly rate.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * Creates an Adjunct employee with default values.
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /**
     * Creates an Adjunct employee with name, hire year, ID number, hours, and hourly rate.
     *
     * @param name the employee's name
     * @param hireYear the year hired
     * @param idNum the employee's ID number
     * @param hours total hours worked
     * @param hrRate hourly pay rate
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Sets total hours worked.
     *
     * @param hours the new hours value
     */
    public void setHours(double hours)
    {
        this.hours = hours;
    }

    /**
     * Returns total hours worked.
     *
     * @return hours worked
     */
    public double getHours()
    {
        return hours;
    }

    /**
     * Sets the hourly rate.
     *
     * @param hrRate the new hourly rate
     */
    public void setHrRate(double hrRate)
    {
        this.hrRate = hrRate;
    }

    /**
     * Returns the hourly rate.
     *
     * @return hourly rate
     */
    public double getHrRate()
    {
        return hrRate;
    }

    /**
     * Calculates total salary as hours multiplied by hourly rate.
     *
     * @return calculated salary
     */
    public double getSalary()
    {
        return hours * hrRate;
    }

    /**
     * Formats adjunct employee details including hours, rate, and formatted salary.
     *
     * @return formatted Adjunct string
     */
    @Override
    public String toString()
    {
        return super.toString()
            + "\nHours: " + hours
            + ", Hourly Rate: " + hrRate
            + ", Salary: " + String.format("$%,.2f", getSalary());
    }
}