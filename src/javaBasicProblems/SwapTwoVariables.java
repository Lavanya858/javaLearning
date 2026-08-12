package javaBasicProblems;
import java.util.Scanner;

public class SwapTwoVariables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner inputVariable= new Scanner(System.in);
		System.out.println("Enter number 1");
		double x=inputVariable.nextDouble();
		System.out.println("Enter the number 2");
		double y=inputVariable.nextDouble();
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println("number 1 "+x);
		System.out.println("number 2 "+y);
		inputVariable.close();
	}

}
