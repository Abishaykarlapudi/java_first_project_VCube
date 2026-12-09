package com.arrays;

import java.util.Arrays;

public class SelectionSort1 {

	public static void main(String[] args) {
		int[] arr = { 1, 7, 3, 57, 3, 47, 7, 82, 9 };
		for (int i = 0; i < arr.length; i++) {
			int min =i;
			for (int j = i + 1; j < arr.length; j++) {
				if(arr[min]>arr[j]) {
					min =j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}
