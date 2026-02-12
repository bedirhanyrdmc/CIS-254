/**
 * This program prints the first letter of my first name
 * and the first letter of my last name using command line arguments
 * @author Han Yardimci
 * @since 02/12/2024
 */

public class initialPrinter{
    public static void main(String[] args) {

        printH(args[0]);
        System.err.println("****************************");
        printY(args[1]);
        }

    /** This method prints a letter of the alphabet using the character
        passed as a parameter
        @param c the character used to print the letter
    */
    static void printH(String chr) {
        // Prints letter H
        System.out.println(chr + "   " + chr);
        System.out.println(chr + "   " + chr);
        System.out.println(chr + chr + chr + chr + chr);
        System.out.println(chr + "   " + chr);
        System.out.println(chr + "   " + chr);
    }
    /** This method prints a letter of the alphabet using the character
        passed as a parameter
        @param c the character used to print the letter
    */
    static void printY(String chr) {
        // Prints letter Y
        System.out.println(chr + "   " + chr);
        System.out.println(" " + chr + " " + chr);
        System.out.println("  " + chr);
        System.out.println("  " + chr);
        System.out.println("  " + chr);
    }
}