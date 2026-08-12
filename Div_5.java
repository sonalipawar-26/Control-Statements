package controlStatement;

import java.util.Scanner;

public class Div_5 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int a=sc.nextInt();
		if(a%5==0) 
		{
			System.out.println("Number is Divisible by 5");
			
		}
		else 
		{
			System.out.println("Number is not Divisible by 5");
		}
	}
}
