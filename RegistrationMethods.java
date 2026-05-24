import java.io.*;
import java.util.Scanner;
import java.util.Arrays;
/**
 * Handles the file I/O and array logic for the DMV.
 * @author David A. Rivera Ortiz
 * @version 1.0
 * @since 2026-05-23
 */
public class RegistrationMethods {
    private String inputFileName;
    private String outputFileName;
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Prompts user for input and output file paths and validates input file.
     * 
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the path to the registration.csv file: ");
        inputFileName = keyboard.nextLine();
        File file = new File(inputFileName);
        while (!file.exists()) {
            System.out.println("Error: File not found.");
            System.out.print("Enter the correct path to the registration.csv file: ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }
        System.out.print("Enter the path for the desired output file (e.g., output.txt): ");
        outputFileName = keyboard.nextLine();
    }
    /**
     * Counts the number of valid data lines in the CSV file.
     * 
     * @return The number of records.
     * 
     * @throws IOException If file reading fails.
     * 
     */
    public int getArraySize() throws IOException {
        File file = new File(inputFileName);
        Scanner inputFile = new Scanner(file);
        int count = 0;
        if (inputFile.hasNextLine()) {
            inputFile.nextLine();
        }
        while (inputFile.hasNextLine()) {
            inputFile.nextLine();
            count++;
        }
        inputFile.close();
        return count;
    }
    /**
     * Reads the CSV and loads CarOwner objects into the array.
     * 
     * @param inArray The array to populate.
     * 
     * @throws IOException If file reading fails.
     * 
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File file = new File(inputFileName);
        Scanner inputFile = new Scanner(file);
        
        if (inputFile.hasNextLine()) {
            inputFile.nextLine(); 
        }
        
        int element = 0;
        while (inputFile.hasNextLine()) {
            String line = inputFile.nextLine();
            String[] tokens = line.split(","); 
            String lastName = tokens[0].trim();
            String firstName = tokens[1].trim();
            String license = tokens[2].trim();
            int month = Integer.parseInt(tokens[3].trim());
            int year = Integer.parseInt(tokens[4].trim());
            inArray[element] = new CarOwner(firstName, lastName, license, month, year);
            element++;
        }
        inputFile.close();
    }
    /**
     * Prints a header message and the contents of the array to the output file.
     * @param inMsg The header message.
     * @param inArray The array to print.
     * @throws IOException If file writing fails.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter pw = new PrintWriter(fw);
        
        pw.println(inMsg);
        pw.println("--------------------------------------------------");

        for (CarOwner owner : inArray) {
            pw.println(owner.toString());
        }
       
        pw.println(); 
        
        pw.close();
    }
    /**
     * Finds all car owners whose registration is over 12 months old.
     * 
     * 
     * @param inArray The source array.
     * 
     * @return An array of overdue CarOwners.
     * 
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int totalMonths = (REG_YEAR * 12) + REG_MONTH;
        int counter = 0;
        

        
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = (inArray[i].getYear() * 12) + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 12) {
                counter++;
            }
        }
        CarOwner[] overdue = new CarOwner[counter];
        int index = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = (inArray[i].getYear() * 12) + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 12) {
                overdue[index] = inArray[i];
                index++;
            }
        }
        return overdue;
    }

    /**
     * Finds all car owners whose registration is due in 3 months or less.
     * 
     * @param inArray The source array.
     * 
     * @return An array of almost due CarOwners.
     * 
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int totalMonths = (REG_YEAR * 12) + REG_MONTH;
        int counter = 0;
    
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = (inArray[i].getYear() * 12) + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) {
                counter++;
            }
        }
        CarOwner[] almostDue = new CarOwner[counter];
        int index = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = (inArray[i].getYear() * 12) + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) {
                almostDue[index] = inArray[i];
                index++;
            }
        }
        return almostDue;
    }
    /**
     * Gets the output file name path.
     * 
     * @return The output file path.
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}