package test;

import java.util.*;


class VowelException extends Exception {
    public VowelException(String message) {
        super(message);
    }
}

public class ValidString {
    public static void main(String[] args) {
        String inputString = "tvb";

        try {
            if (!vowelContainInString(inputString)) {
                throw new VowelException("Error: String contains no vowels");
            }
            System.out.println("Valid string: contains at least one vowel.");
        } catch (VowelException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    public static boolean vowelContainInString(String s) {
        List<Character> valid = Arrays.asList('a', 'e', 'i', 'o', 'u');
        String lower = s.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            for (int j = 0; j < valid.size(); j++) { 
                if (lower.charAt(i) == valid.get(j)) {
                    return true; 
                }
            }
        }
        return false; 
    }
}


/*
- Number using regex 
- Email Validation using regex 
- Asc, dec, largest, Smallest other opration using number 
- Domain name Chack using regex 

*/
