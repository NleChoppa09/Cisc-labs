import java.util.Scanner;

/**
 * Square class for Midterm
 * 
 * @author Divyan Patel
 * @version 1.0
 * @since 10/24/2026
 */

public class Square 
{
    private String name;
    private double side;

    public Square() 
    {
        this.name = "Nothing";
        this.side = 0.0;
    }

    public Square(String inName, double inSide) 
    {
        this.name = inName;
        this.side = inSide;
    }

    private double getPerimeter() 
    {
        return this.side * 4;
    }

    public void getInput() 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the Square's name: ");
        this.name = scanner.nextLine();

        System.out.print("Enter the Square's side length: ");
        this.side = scanner.nextDouble();
    }

    public void postOutput() 
    {
        System.out.println("Name: " + this.name);
        System.out.println("Side length: " + this.side);
        System.out.println("Perimeter: " + (Math.round(getPerimeter() * 100.0) / 100.0));
    }

    public void setName(String newName) 
    {
        this.name = newName;
    }

    public void setSide(double newSide) 
    {
        this.side = newSide;
    }
}