package com.arrays;

import java.util.Arrays;

public class InserctionSort {

	public static void main(String[] args) {
		
		int[] arr = {100,1,2,4,6,8,9,32,5};
		
		int temp;
		for(int i =1;i<arr.length;i++) {
			temp=arr[i];// 1 2
			int j=i;// j=1 , 2
			if(j>0&&arr[j-1]>temp) {
				arr[j]=arr[j-1]; // 1=>100 2=>100
				j=j-1;// j=0 ,(1, ) ,
			}
			arr[j]=temp;// 0=>1 
		}
		System.out.println(Arrays.toString(arr));
		
	}

}
