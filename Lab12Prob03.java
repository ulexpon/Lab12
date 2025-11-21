	/**
	* File: Lab12Prob03.java
	* Class: CSCI 1302
	* Author: Ulyses Ponce, Sam Lewis
	* Created on: 11/21/25
	* Last Modified: 11/21/25
	* Description: modify existing recursive solution so that it uses a helper method 
	*/
	
	public class Lab12Prob03 {

		public static String reverseString(String text) {
			if (text.length() == 1) {
				return text;
			} else {
				return reverseString(text.substring(1)) + text.charAt(0);
			}
		}

		// create a helper method
		public static String reverseString(String text, int num) {
			if (num == 0) {
				return text.substring(0, 1);
			} else {
				return text.charAt(num) +  reverseString(text, num - 1);
			}
		}

		public static void main(String[] args) {
			System.out.println(reverseString("reverse" , 4));

		}

	}
