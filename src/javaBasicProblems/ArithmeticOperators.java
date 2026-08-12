package javaBasicProblems;
import java.util.Scanner;
public class ArithmeticOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers.
		Scanner inputVariable= new Scanner(System.in);
		System.out.println("Enter the number 1");
		int x=inputVariable.nextInt();
		System.out.println("Enter the number 2");
		int y=inputVariable.nextInt();
		for(int i=x;i<=x;i++) {
			int result;
			result = x + y;
			System.out.println(x+"+"+y+"="+result);
			result = x - y;
			System.out.println(x+"-"+y+"="+result);
			result = x * y;
			System.out.println(x+"*"+y+"="+result);
			result = x / y;
			System.out.println(x+"/"+y+"="+result);
			result =x % y;
			System.out.println(x+"mod"+y+"="+result);
		}
		inputVariable.close();
	}

}
