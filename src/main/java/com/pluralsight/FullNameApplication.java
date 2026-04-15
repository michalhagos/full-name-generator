package com.pluralsight;
import java.util.Scanner;

public class FullNameApplication {

static Scanner theScanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Write your first name: ");
        String firstName = theScanner.nextLine().trim();

        System.out.println("Write your middle name: ");
        String middleName = theScanner.nextLine().trim();

        System.out.println("Write your Last name: ");
        String lastName = theScanner.nextLine().trim();

        System.out.println("Write your suffix :");
        String suffix = theScanner.nextLine().trim();
        // Start fullName as first name because it is a must to have a first name in the input
        String fullName = firstName;
        // checking weather middle name is empty or not and then adding it to full name
        if( !(middleName.isEmpty())){
            fullName += " " + middleName;
        }
        // Adding a space and a lastname because it must have a last name
        fullName += " " + lastName;
// adding an if condition to check if the user has Suffix  and add it to the full name
        if ( !(suffix.isEmpty())){
                fullName += ", " + suffix  ;
        }
        // print out Full name
        System.out.println("Your full name is " + fullName);









    }
}

