package controlStatement;

/*
 * Difference between for & while
 * whenever programmer knows the number of iterations then programmer prefer FOR LOOP
 * if number of iteration are not fix then use while loop
 */
public class While_Loop {
	public static void main(String[] args) {
		int k=1;
		while(k<=10) {
			System.out.println("K-:"+k);
			k++;
		}
		System.out.println();
		k=30;
		while(k>=21) {
			System.out.println("K-:"+k);
			k--;
		}
	}
}
