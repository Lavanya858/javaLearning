package javaBasicProblems;
import java.util.Scanner;
public class Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program that takes three numbers as input to calculate and print the average of the numbers.
		
		Scanner inputVariable= new Scanner(System.in);
		System.out.println("Enter the number 1");
		double x=inputVariable.nextDouble();
		System.out.println("Enter the number 2");
		double y=inputVariable.nextDouble();
		System.out.println("Enter the number 3");
		double z=inputVariable.nextDouble();
		double average=(x+y+z)/3;
		System.out.println("The Average is"+average);
		inputVariable.close();
		
	}

}
