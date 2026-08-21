package javaBasicProblems;
import java.util.Scanner;
public class CheckPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input");
		Scanner inputVariable = new Scanner(System.in);
		int original=inputVariable.nextInt();
		int reverse =0;
		int x=original;
		while(x>0) {
			int digit=x%10;
			reverse= reverse*10+digit;
			x=x/10;
		}
		System.out.println();
		System.out.println(reverse);
		if(original ==reverse) 
			System.out.println("Input is a palindrome");
		else
			System.out.println("Input is not a palindrome");	
				
		inputVariable.close();
		
	}

}
