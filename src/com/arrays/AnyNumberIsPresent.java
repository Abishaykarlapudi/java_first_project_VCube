package com.arrays;

public class AnyNumberIsPresent {

	public static void main(String[] args) {
		
		int[][] arr = {
				{1,3},
				{2,5},
				{1,9},
				{5,6},
				{1,10}
		};
		
		for(int i=0;i<arr.length;i++) {
			int start = arr[i][0];
			int end = arr[i][1];
			boolean flag=false;
			for(int j=0;j<arr.length;j++) {
				if(arr[j][0]>=start && arr[j][1]<=end && i!=j) {
					flag=true;
					break;
				}
			}
			if(flag) {
				System.out.println("1");
			}else {
				System.out.println("0");
			}
		}
		
	}

}
