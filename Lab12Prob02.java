/**
* File: Lab12Prob02.java
* Class: CSCI 1302
* Author: Ulyses Ponce, Sam Lewis
* Created on: 11/21/25
* Last Modified: 11/21/25
* Description: create recursive method that reverses a given string.
*/
public class Lab12Prob02 {

	public static String reverseString(String text) {
		if (text.length() == 1) {
			return text;
		} else {
			return reverseString(text.substring(1)) + text.charAt(0);
		}
	}

	public static void main(String[] args) {
		// create string data member
		String test = "Hello";

		System.out.println(reverseString(test));

	}

}
