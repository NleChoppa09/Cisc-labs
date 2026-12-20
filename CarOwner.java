/**
 * Represents a registered car owner extending Citizen with license and expiration details.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * Creates a CarOwner with default name, license, and expiration values.
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Creates a CarOwner with full name, license plate, and expiration month/year.
     *
     * @param inFirst the owner's first name
     * @param inLast the owner's last name
     * @param inLicense the vehicle license plate number
     * @param inMonth the registration expiration month
     * @param inYear the registration expiration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the vehicle license plate number.
     *
     * @param inLicense the new license plate number
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }

    /**
     * Returns the vehicle license plate number.
     *
     * @return the license plate number
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets the registration expiration month.
     *
     * @param inMonth the expiration month
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Returns the registration expiration month.
     *
     * @return the expiration month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets the registration expiration year.
     *
     * @param inYear the expiration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }

    /**
     * Returns the registration expiration year.
     *
     * @return the expiration year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Formats the owner's name, license plate, and expiration month/year with tab alignment.
     *
     * @return formatted owner registration string
     */
    @Override
    public String toString()
    {
        String fullName = super.toString();
        String tabs = fullName.length() < 16 ? "\t\t" : "\t";
        return fullName + tabs + license + "\t\t" + month + "/" + year;
    }
}