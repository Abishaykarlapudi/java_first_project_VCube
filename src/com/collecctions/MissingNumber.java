package com.collecctions;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class MissingNumber {

	public static void main(String[] args) {

		List<Integer> arr = new ArrayList<>();

		arr.add(5);
		arr.add(6);
		arr.add(8);
		arr.add(10);

		int min = Collections.min(arr);
		int max = Collections.max(arr);

//		for(int a : arr) {
//			if(min>a) {
//				min=a;
//			}
//			if(max<a) {
//				max=a;
//			}
//		}

		while (min != max) {
			if (!arr.contains(min)) {
				System.out.print(min + " ");
			}
			min++;
		}

	}

}
