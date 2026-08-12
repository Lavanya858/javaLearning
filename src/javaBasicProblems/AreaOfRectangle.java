package javaBasicProblems;
import java.util.Scanner;

public class AreaOfRectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program to print the area and perimeter of a rectangle.
		Scanner inputVariable= new Scanner(System.in);
		System.out.println("Enter the Width");
		double x=inputVariable.nextDouble();
		System.out.println("Enter the Height");
		double y=inputVariable.nextDouble();
		double area = x*y;
		double perimeter = 2*(x+y);
		System.out.println("Area of Rectanle is "+area);
		System.out.println("Perimeter of REctangle is"+perimeter);
		inputVariable.close();
	}

}
