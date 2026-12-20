import java.io.IOException;

/**
 * Runs the Looney Tunes vehicle registration analysis workflow.
 *
 * @author Divyan Patel
 * @version v1.0
 * @since 12/16/2026
 */

public class RegistrationDemo
{
    /**
     * Executes the registration loading, reporting, and expiration flagging steps.
     *
     * @param args command-line arguments (unused)
     * @throws IOException if an I/O error occurs during file processing
     */
    public static void main(String[] args) throws IOException
    {
        RegistrationsMethods dmv = new RegistrationsMethods();
        dmv.setFileNames();

        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}