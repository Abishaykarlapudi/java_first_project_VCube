package com.arrays;

public class SumOfNumbersInObjectArray {
	
	private static int instaceOfInner(Object[] arr) {
		
	  Integer sum=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] instanceof Object[]) {
				sum+=instaceOfInner((Object[]) arr[i]);
			}else {
				sum+=(Integer)arr[i];
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		
		Object[] arr = {10,20,30,new Object[]{10,20,new Object[] {1,2,3,4},30},50};
		System.out.println(instaceOfInner(arr));
		
	}

	

}
