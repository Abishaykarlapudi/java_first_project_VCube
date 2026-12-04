package com.arrays;

public class CountNumbersWithOutBoolean {

	public static void main(String[] args) {
		
		int[] arr = {1,2,42,13,423,5,2,3,1,3,2,3};
		int count=0;
		for(int i =0;i<arr.length;i++) {
			count=1;
			boolean flag=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					flag=true;
					break;
				}
			}
			if(flag) {
				continue;
			}else {
				for(int j=i+1;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						count++;
					}
				}
			}
			
			System.out.println(arr[i]+" count is "+count);
		}

	}

}
