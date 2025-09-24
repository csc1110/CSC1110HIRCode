/*
 * Course: CSC-1110
 * High Impact Review Week 4
 * Conditionals, Boolean Logic, and Strings
 * Name: Sean Jones
 * Last Updated: 09-24-25
 */
package week4;

import java.util.Scanner;

/**
 * Conditionals, Boolean Logic, and String methods
 */
public class HIRConditionals {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); // System.in = keyboard
        System.out.print("How much did you make last year? ");
        int input = in.nextInt(); // gets an int from the user
        if(input < 10_000 && input > 5_000) {
            System.out.println("You're poor.");
        } else if(input <= 5_000) {
            System.out.println("You're really poor.");
        } else {
            System.out.println("Did you even work?");
        }
        System.out.print("Enter a word: ");
        String word = in.next(); // gets a single word from the user
        System.out.print("Enter another word: ");
        String word2 = in.next();
        /*
         * length - returns the number of characters in the String
         * charAt - returns the character at a given index, starts counting at 0
         * substring - returns a portion of the String. Two ways to call the method
         *     substring(start, end) - returns the substring that starts at 'start' and
         *                             ends at one BEFORE 'end', so substring(1, 4) will
         *                             return the substring from index 1 to index 3
         *     substring(start) - returns the substring that starts at 'start' and goes to
         *                        the end of the String.
         *                        Identical to s.substring(start, s.length())
         */
        System.out.println("The length of word is: " + word.length());
        System.out.println("The length of word2 is: " + word2.length());
        System.out.println("The second letter of word is: " + word.charAt(1));
        System.out.println("The second letter of word2 is: " + word2.charAt(1));
        System.out.println("The characters 2-4 of word are: " + word.substring(1, 4));
        System.out.println("The characters 3-end of the word2 are: "+ word2.substring(2));

    }
}
