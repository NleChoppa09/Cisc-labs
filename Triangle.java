import java.util.Scanner;

/**
 * Represents a triangle with a name, base, and height, and calculates its area.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 10/20/2026
 */

public class Triangle
{
    private String name;
    private double base;
    private double height;

    /**
     * Creates a Triangle with default values (name "Unknown", base 0.0, height 0.0).
     */
    public Triangle()
    {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Creates a Triangle with the specified name, base, and height.
     *
     * @param inName the triangle's name
     * @param inBase the triangle's base dimension
     * @param inHeight the triangle's height dimension
     */
    public Triangle(String inName, double inBase, double inHeight)
    {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Sets the triangle's name.
     *
     * @param newName the new triangle name
     */
    public void setName(String newName)
    {
        name = newName;
    }

    /**
     * Sets the triangle's base dimension.
     *
     * @param newBase the new base dimension
     */
    public void setBase(double newBase)
    {
        base = newBase;
    }

    /**
     * Sets the triangle's height dimension.
     *
     * @param newHeight the new height dimension
     */
    public void setHeight(double newHeight)
    {
        height = newHeight;
    }

    /**
     * Prompts the user for the triangle's name, base, and height from the keyboard.
     */
    public void readInput()
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is the triangle's name: ");
        name = keyboard.nextLine().trim();

        System.out.print("What is the triangle's base: ");
        base = keyboard.nextDouble();

        System.out.print("What is the triangle's height: ");
        height = keyboard.nextDouble();
    }

    /**
     * Prints the triangle's name, base, height, and area rounded to one decimal place.
     */
    public void writeOutput()
    {
        System.out.println("Triangle name is: " + name);
        System.out.println("Triangle base is: " + base);
        System.out.println("Triangle height is: " + height);
        System.out.printf("Triangle area is: %.1f%n", getArea());
    }

    /**
     * Calculates the area of the triangle (0.5 * base * height).
     *
     * @return the calculated area
     */
    private double getArea()
    {
        return 0.5 * base * height;
    }
}