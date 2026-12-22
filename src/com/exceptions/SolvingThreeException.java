package com.exceptions;

import java.util.Scanner;

public class SolvingThreeException {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number :");
		String s = sc.next();
		System.out.println("Enter b number :");
		String s1=sc.next();
		System.out.println("Enter index of array :");
		int n=sc.nextInt();
		int[] arr = {1,2,3,4,5,6};
		try {
		int a = Integer.parseInt(s);
		int b = Integer.parseInt(s1);
		System.out.println("divide is :"+a/b);
		System.out.println("number at "+n+" is :"+arr[n]);
		}catch(ArithmeticException ae) {
			System.err.println(ae.getMessage());
		}catch(NumberFormatException ne) {
			System.err.println(ne.getMessage());
		}catch(ArrayIndexOutOfBoundsException aie) {
			System.err.println(aie.getMessage());
		}finally {
			sc.close();
		}
		
	}

}
