/**
* File: Lab12Prob01.java
* Class: CSCI 1302
* Author: Ulyses Ponce, Sam Lewis
* Created on: 11/21/25
* Last Modified: 11/21/25
* Description: create a recursive method that operates as given problem.
*/
public class Lab12Prob01 {
	public static int recursiveAbstract(int n) {
		if (n == 0) {
			return 1;
		} else if (n == 1) {
			return 3;
		} else if (n == 2) {
			return 4;
		} else {
			return recursiveAbstract(n-3) * (recursiveAbstract(n-2) - recursiveAbstract(n-1));
		}
	}
	public static void main(String[] args) {
		System.out.println(recursiveAbstract(0));
		System.out.println(recursiveAbstract(1));
		System.out.println(recursiveAbstract(2));
		System.out.println(recursiveAbstract(3));
	}
}
