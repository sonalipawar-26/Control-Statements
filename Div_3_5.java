package controlStatement;

import java.util.Scanner;

public class Div_3_5 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int a=sc.nextInt();
		if(a%3==0 && a%5==0) 
		{
			System.out.println("Number is Divisible by 3 and 5");
			
		}
		else 
		{
			System.out.println("Number is not Divisible by 3 and 5");
		}
	}
}
