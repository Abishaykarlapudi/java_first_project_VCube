package com.arrays;

public class SecondLargestElement {

	public static void main(String[] args) {
		int arr[]= {91,91,2,3,4,74,74,80,8,6,};
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				smax=max;
				max=arr[i];				
			}else if(arr[i]>smax&&arr[i]!=max) {
				smax=arr[i];
			}
		}
		System.out.println(smax);
	}

}
