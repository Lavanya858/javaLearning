package javaBasicProblems;
import java.util.Scanner;
public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input digit");
		Scanner inputVariable = new Scanner(System.in);
		int x=inputVariable.nextInt();
		int sum =0;
		while(x>0) {
			int digit=x%10;
			sum=sum+digit;
			x=x/10;
			
		}
		System.out.println("the sum is "+sum);
		inputVariable.close();
	}

}
