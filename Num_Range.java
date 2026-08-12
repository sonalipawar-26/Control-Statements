package controlStatement;

import java.util.Scanner;

public class Num_Range {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Lower Limit:");
		int n1=sc.nextInt();
		System.out.println("Enter the Higher Limit:");
		int n2=sc.nextInt();
		for(int i=n1;i<=n2;i++) {
			System.out.println("Number-:"+i);
		}
		
	}
}
