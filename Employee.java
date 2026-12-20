/**
 * Represents an employee extending Person with hire year and ID number.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class Employee extends Person
{
    private int hireYear;
    private String idNum;

    /**
     * Creates an Employee with default hire year 0 and ID "Onboarding".
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Creates an Employee with name, hire year, and ID number.
     *
     * @param name the employee's name
     * @param hireYear the year hired
     * @param idNum the employee's ID number
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the employee's hire year.
     *
     * @param hireYear the new hire year
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }

    /**
     * Returns the employee's hire year.
     *
     * @return the hire year
     */
    public int getHireYear()
    {
        return hireYear;
    }

    /**
     * Sets the employee's ID number.
     *
     * @param idNum the new ID number
     */
    public void setIdNum(String idNum)
    {
        this.idNum = idNum;
    }

    /**
     * Returns the employee's ID number.
     *
     * @return the ID number
     */
    public String getIdNum()
    {
        return idNum;
    }

    /**
     * Calculates years of service based on CURRENT_YEAR minus hireYear.
     *
     * @return years of service
     */
    public int getServiceYears()
    {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Compares two Employee objects by ID number (case-insensitive).
     *
     * @param o the object to compare against
     * @return true if both are Employee objects with matching ID numbers
     */
    @Override
    public boolean equals(Object o)
    {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass())
        {
            Employee copy = (Employee) o;
            if (idNum.equalsIgnoreCase(copy.idNum))
            {
                isEqual = true;
            }
        }
        return isEqual;
    }

    /**
     * Formats the employee's name, ID number, hire year, and years of service.
     *
     * @return formatted employee string
     */
    @Override
    public String toString()
    {
        return super.toString()
            + "\nID Number: " + idNum
            + "\nYear Hired: " + hireYear + ", Years Of Service: " + getServiceYears();
    }
}