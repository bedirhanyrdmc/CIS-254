/**
   This program asks the user for their name and year of birth,
   then calculates and prints their approximate age.
   @author Han Yardimci
   @since 02/08/2026
**/

import java.util.Calendar;
import java.util.Scanner;

public class homework4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("What is your name: ");
        String name = input.nextLine();

        System.out.print("Please enter your year of birth: ");
        int birthYear = input.nextInt();

        Calendar currentDate = Calendar.getInstance();
        int currentYear = currentDate.get(Calendar.YEAR);
        System.out.printf("Today is %02d/%02d/%d\n",currentDate.get(Calendar.MONTH)+1,currentDate.get(Calendar.DAY_OF_MONTH),currentDate.get(Calendar.YEAR));
        System.out.printf("Time now is %02d:%02d:%02d\n",currentDate.get(Calendar.HOUR),currentDate.get(Calendar.MINUTE),currentDate.get(Calendar.SECOND));

        int age = currentYear - birthYear;

        System.out.println("Hello, " + name + " You are approximately " + age + " years old.");

        input.close();
    }
}