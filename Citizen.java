/**
 * Represents a citizen with first and last name attributes.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class Citizen
{
    private String firstName;
    private String lastName;

    /**
     * Creates a Citizen with default name values.
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Creates a Citizen with the specified first and last names.
     *
     * @param inFirst the citizen's first name
     * @param inLast the citizen's last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     *
     * @param inFirst the new first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }

    /**
     * Returns the citizen's first name.
     *
     * @return the first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     *
     * @param inLast the new last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }

    /**
     * Returns the citizen's last name.
     *
     * @return the last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns the citizen's full name formatted as firstName lastName.
     *
     * @return formatted full name
     */
    @Override
    public String toString()
    {
        return firstName + " " + lastName;
    }
}