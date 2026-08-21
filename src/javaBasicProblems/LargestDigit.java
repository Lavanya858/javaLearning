package javaBasicProblems;
import java.util.Scanner;
public class LargestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input");
		Scanner inputVariable=new Scanner(System.in);
		int x=inputVariable.nextInt();
		int largest=0;
		while(x>0) {
			int digit = x%10;
			if(digit>largest) {
				largest=digit;
			}
			x=x/10;
		}
		System.out.println("Largest is "+largest);
		inputVariable.close();
	}

}
