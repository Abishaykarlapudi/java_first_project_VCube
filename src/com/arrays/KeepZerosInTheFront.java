package com.arrays;

import java.util.Arrays;

public class KeepZerosInTheFront {

	public static void main(String[] args) {
		int a[] = { 0, 0, 2, 0, 0, 2, 0, 6, 0, 1, 3, 0, 1, 4 };
		int index = 0;

//		all zeros at the front
		for (int i = 0; i < a.length; i++) {
			if (a[i] == 0) {
				for (int j = i; j > 0; j--) {
					int temp = a[j];
					a[j] = a[j - 1];
					a[j - 1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));

		int j = a.length - 1;
		for (int i = a.length - 1; i >= 0; i--) {
			if (a[i] != 0) {
				int temp = a[j];
				a[j] = a[i];
				a[i] = temp;
				j--;
			}
		}
		System.out.println(Arrays.toString(a));

		// all zeros at the end
		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				int temp = a[i];
				a[i] = a[index];
				a[index] = temp;
				index++;
			}
		}

		System.out.println(Arrays.toString(a));
	}

}
