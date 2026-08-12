package javaBasicProblems;
import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program that takes a number as input and prints its multiplication table up to 10
		Scanner inputVariable = new Scanner(System.in);
		System.out.println("Enter the input");
		int x= inputVariable.nextInt();
		System.out.println("Multiplication table of "+x);
		int result;
		for(int i=1; i<11 ; i++) {
			result = x*i;
			System.out.println(x+" * "+i+" = "+result);
			
		}
		
		
		inputVariable.close();
	}

}
