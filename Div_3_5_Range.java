package controlStatement;

import java.util.Scanner;

public class Div_3_5_Range {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Lower Limit:");
		int n1=sc.nextInt();
		System.out.println("Enter the Higher Limit:");
		int n2=sc.nextInt();
		for(int i=n1;i<=n2;i++) {
			if(i%3==0 && i%5==0) {
				System.out.println("Num-:"+i);
			}
		}
	}
}
