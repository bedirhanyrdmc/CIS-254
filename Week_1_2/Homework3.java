/**
 This program prints the total number of seconds in a day and calculates the number of seconds with entered input
 @author Han Yardimci
 @since 02/01java Homework3 12 30 30/2026
**/
public class Homework3 {
    public static void main(String[] args) {

        int secondsInADay = 86400;
        System.out.println("There are " + secondsInADay + " seconds in a day");

        int hours = Integer.valueOf(args[0]);
        int minutes = Integer.valueOf(args[1]);
        int seconds = Integer.valueOf(args[2]);

        int totalSecondsPassed = (hours * 60 * 60) + (minutes * 60) + seconds;
        double percentage = (totalSecondsPassed / (double) secondsInADay) * 100;

        System.out.println("Total seconds passed since midnight = " + totalSecondsPassed);
        System.out.println("Seconds remaining in a day = " + (secondsInADay - totalSecondsPassed));
        System.out.println(String.format("Percentage of the day that passed: %.02f%%", percentage));
    }
}
