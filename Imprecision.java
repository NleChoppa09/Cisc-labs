/**
 * Demonstrates floating-point precision loss when multiplying and dividing
 * very large double values.
 * 
 * @author Divyan Patel
 * @version v1.0
 * @since 10/11/2026
 */
public class Imprecision
{
    public static void main (String[] args)
    {
        double x = 12345.6789e200;
        //create double vars for y and z
        
        double y = 1.0 / x;
        double z = x * y;  
      
        System.out.println("The value of x is: " + x);
        //Do the same for y, z, and (1-z) 
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of 1 - z is: " + (1 - z));
    }
}