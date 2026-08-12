package javaBasicProblems;
import java.util.Scanner;
public class ProductOfTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program that takes two numbers as input and displays the product of two numbers.
		Scanner inputVariable = new Scanner(System.in);
		System.out.println("Product of two numbers");
		System.out.println("Enter the number 1");
		int x=inputVariable.nextInt();
		System.out.println("Enter the number 2");
		int y=inputVariable.nextInt();
		System.out.println("Product is:"+(x*y));
		inputVariable.close();
	}

}
