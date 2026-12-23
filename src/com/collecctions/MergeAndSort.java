package com.collecctions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MergeAndSort {

	private static void merge(List<Integer> list1, List<Integer> list2, List<Integer> arr) {

		Iterator<Integer> it1 = list1.iterator();
		Iterator<Integer> it2 = list2.iterator();
		while (it1.hasNext()) {
			arr.add(it1.next());
		}
		while (it2.hasNext()) {
			arr.add(it2.next());
		}

	}

	private static void sort(List<Integer> arr) {

		
		for (int i = 0; i < arr.size(); i++) {
			for (int j = i+1; j < arr.size(); j++) {
				if (arr.get(i) > arr.get(j)) {
					int temp = arr.get(j);
					arr.set(j,arr.get(i));
					arr.set(i,temp);
				}
			}
		}
	}

	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();
		List<Integer> list2 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(5);
		list2.add(2);
		list2.add(4);
		list2.add(6);

		List<Integer> arr = new ArrayList<>();
		int n = 0;
		merge(list1, list2, arr);
		System.out.println(arr);

		sort(arr);
		System.out.println(arr);

	}

}
