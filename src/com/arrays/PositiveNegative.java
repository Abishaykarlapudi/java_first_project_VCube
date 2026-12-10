package com.arrays;

import java.util.Scanner;

public class PositiveNegative {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] a = {10,20,30,-43,-55,-67};
		int pos=0;
		int neg = 0;
		for(int i=0;i<a.length;i++) {
			if(a[i]<0) {
				neg++;
			}else {
				pos++;
			}
		}
		System.out.println("Positive Count : "+pos);
		System.out.println("Negative Count : "+neg);
	}
	
}
