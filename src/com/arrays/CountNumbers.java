package com.arrays;

public class CountNumbers {

	public static void main(String[] args) {
		
		int[] arr = {1,2,42,13,423,5,2,3,1,3,2,3};
		boolean[] flag =new boolean[arr.length];
		int count=0;
		int first=1;

		for(int i =0;i<arr.length;i++) {
			count=1;
			if(flag[i]==true) {
				continue;
			}
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					flag[j]=true;
					count++;
				}
			}
			if(count == 1 && first ==1) {
				System.out.println(arr[i]+" count is " + count);
				first++;
			}
		}
		
	}

}
