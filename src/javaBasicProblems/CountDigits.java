package javaBasicProblems;
import java.util.Scanner;
public class CountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the input");
		Scanner inputVariable=new Scanner(System.in);
		int x=inputVariable.nextInt();
		int count =0;
		do {
			x=x/10;
			count=count+1;
		}while(x>0);
		System.out.println("Count is "+count);
		inputVariable.close();
	}

}
