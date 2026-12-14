package com.arrays;

import java.util.Arrays;

public class MergeSort1 {

	public static void main(String[] args) {
		int[] arr = {4,5,3,6,8,1,7,2};
		div(arr);
		System.out.println(Arrays.toString(arr));
	}

	private static void div(int[] arr) {
		
		if(arr.length==1) {
			return;
		}
		
		int[] left = new int[arr.length/2];
		int[] right = new int[arr.length-left.length];
		
		for(int i=0;i<left.length;i++) {
			left[i]=arr[i];
		}
		for(int j=0;j<right.length;j++) {
			right[j]=arr[j+left.length];
		}
		
		div(left);
		div(right);
		mergesort(left,right,arr);
		
	}

	private static void mergesort(int[] left, int[] right, int[] arr) {
		
		int i=0;
		int j=0;
		int k=0;
		
		while(i < left.length && j < right.length) {
			if(left[i]<right[j]) {
				arr[k++]=left[i++];
			}else {
				arr[k++]=right[j++];
			}
		}
		while(i<left.length) {
			arr[k]=left[i];
			k++;
			i++;
		}
		
		while(j<right.length) {
			arr[k]=right[i];
			k++;
			i++;
		}
		
		
	}

}
