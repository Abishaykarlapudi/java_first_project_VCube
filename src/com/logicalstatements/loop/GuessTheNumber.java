package com.logicalstatements.loop;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		Random rs = new Random();
		int ran = 0;
		String yn = "";
		do {
			ran = rs.nextInt(1, 101);
			boolean guss=false;
			for (int i = 0; i < 3; i++) {
				System.out.println("Guessn the number: ");
				int gus = sc.nextInt();
				if (gus < ran && i != 2) {
					System.out.println("Number is too low ");
				} else if (gus > ran && i != 2) {
					System.out.println("Number is too high ");
				} else if (gus == ran) {
					System.out.println("You guessed correctly");
					guss=true;
					break;
				}
			}
			System.out.println("Game over !!");
			if(!guss) {
				System.out.println("Correct Number is :"+ran);
			}
			System.out.println("Do you want to continue..!!");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));
//		int ran =(int) Math.random();		

		if(yn.equalsIgnoreCase("n")) {
			System.out.println("The game is close..!!");
		}
	}
}
