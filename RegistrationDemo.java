import java.io.IOException;

/**
 * Driver program for the Looney Tunes DMV.
 * @author David A. Rivera Ortiz
 * @version 1.0
 * @since 2026-05-23
 */
public class RegistrationDemo {
    
    
    public static void main(String[] args) throws IOException {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
        System.out.println("Processing complete. Output saved to: " + dmv.getOutputFileName());
    }
}