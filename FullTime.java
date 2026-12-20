/**
 * Represents a full-time salaried employee extending Employee.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class FullTime extends Employee
{
    private double salary;

    /**
     * Creates a FullTime employee with default values.
     */
    public FullTime()
    {
        super();
        salary = 0.0;
    }

    /**
     * Creates a FullTime employee with name, hire year, ID number, and salary.
     *
     * @param name the employee's name
     * @param hireYear the year hired
     * @param idNum the employee's ID number
     * @param salary the annual salary
     */
    public FullTime(String name, int hireYear, String idNum, double salary)
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Sets the annual salary.
     *
     * @param salary the new salary
     */
    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    /**
     * Returns the annual salary.
     *
     * @return the salary
     */
    public double getSalary()
    {
        return salary;
    }

    /**
     * Formats full-time employee details including currency-formatted salary.
     *
     * @return formatted FullTime string
     */
    @Override
    public String toString()
    {
        return super.toString()
            + "\nSalary: " + String.format("$%,.2f", getSalary());
    }
}