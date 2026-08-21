package javaBasicProblems;

import java.util.Scanner;

public class SmallestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input");
		Scanner inputVariable=new Scanner(System.in);
		int x=inputVariable.nextInt();
		int smallest=9;
		while(x>0) {
			int digit = x%10;
			if(digit<smallest) {
				smallest=digit;
			}
			x=x/10;
		}
		System.out.println("Smallest is "+smallest);
		inputVariable.close();
	}

}
