/**
 * Represents a person with a name and a shared current year constant.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class Person
{
    public static final int CURRENT_YEAR = 2026;
    private String name;

    /**
     * Creates a Person with default name "No name yet".
     */
    public Person()
    {
        name = "No name yet";
    }

    /**
     * Creates a Person with the specified name.
     *
     * @param name the person's name
     */
    public Person(String name)
    {
        this.name = name;
    }

    /**
     * Updates the person's name.
     *
     * @param name the new name
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * Returns the person's name.
     *
     * @return the name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns a formatted string containing the person's name.
     *
     * @return formatted name string
     */
    @Override
    public String toString()
    {
        return "Name: " + name;
    }
}