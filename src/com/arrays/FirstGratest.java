package com.arrays;

import java.util.Arrays;

public class FirstGratest {

	public static void main(String[] args) {

		int[] arr = { 1, 9, 7, 13, 15, 7, 1 };
		int[] arr1 = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			int j = i + 1;
			int max = arr[i];
			boolean flag = true;
			while (i != j) {
				if (j == arr.length) {
					j = 0;
					continue;
				}
				if (max < arr[j]) {
					arr1[i] = arr[j];
					flag = false;
					break;
				}
				j++;

			}
			if (flag) {
				arr1[i] = -1;
			}
		}

		System.out.println(Arrays.toString(arr1));

	}

}
