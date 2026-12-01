package com.arrays;

public class StockMarket {

	public static void main(String[] args) {
		int[] arr = { 1, 9, 7, 2, 1, 0 };
		int i = 0;
		int max = Integer.MIN_VALUE;
		int buyday = 0;
		int sellday = 0;
		for(i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(max<arr[j]-arr[i]) {
					max=arr[j]-arr[i];
					buyday=i;
					sellday=j;
				}
			}
		}
		System.out.println("best buy day :" + buyday);
		System.out.println("best sell day :" + sellday);
		System.out.println("profit :" + max);
	}

}
