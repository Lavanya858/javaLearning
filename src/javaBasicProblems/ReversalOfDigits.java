package javaBasicProblems;
import java.util.Scanner;
public class ReversalOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input");
		Scanner inputVariable= new Scanner(System.in);
		int x=inputVariable.nextInt();
		int reverse = 0;
		while(x>0) {
			int digit=x%10;
			reverse = reverse*10+digit;
			x=x/10;
		}
		System.out.println(reverse);
		inputVariable.close();
	}

}
