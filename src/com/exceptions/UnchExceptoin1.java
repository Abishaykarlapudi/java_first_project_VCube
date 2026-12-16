package com.exceptions;

class A{
	
}

class B extends A{
	
}

public class UnchExceptoin1 {

	public static void main(String[] args) {
		System.out.println("Main method stated..!!");
		
		int a =100;
		int b=10;
		int[] arr = new int[3];
		String s=null;
		
		try {
			
			System.out.println("in try..!");
//			System.out.println(s.charAt(1));
			System.out.println(a/b);
			System.out.println(arr[1]);
			B b1 = (B) new A();
			
			
		}catch(ArithmeticException ae) {
			
			System.err.println("In catch");
			System.err.println(ae.getMessage());
		
		}catch(NullPointerException ne) {
		
			System.err.println("In catch");
			System.err.println(ne.getMessage());
		
		}catch(ArrayIndexOutOfBoundsException aie) {
		
			System.err.println("In catch");
			System.err.println(aie.getMessage());
		
		}catch(ClassCastException ce) {
		
			System.err.println("In catch");
			System.err.println(ce.getMessage());
		
		}finally {
			
			System.out.println("In finally");
		
		}
		
		System.out.println("Main method stated..!!");
	}

}
