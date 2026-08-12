package controlStatement;

import java.util.Scanner;

public class If_Else_Ladder {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Percentage:");
		double per=sc.nextDouble();
		if(per>=75 && per<=100) {
			System.out.println("A1 Grade");
		}
		else if(per>=65) {
			System.out.println("A2 Grade");
		}
		else if(per>=55) {
			System.out.println("B1 Grade");
		}
		else if(per>=45) {
			System.out.println("B2 Grade");
		}
		else if(per>=35) {
			System.out.println("C Grade");
		}
		else {
			System.out.println("Fail");
		}
	}
}
