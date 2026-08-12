package controlStatement;

/*
 * do while will iterate the loop at least once with out checking any condition
 * on words it will check the condition
 */
public class Do_While {
	public static void main(String[] args) {
		int k=101;
		do {
			System.out.println("K-:"+k);
			k++;
		}while(k<=110);
		System.out.println("-------------");
		int i=130;
		do {
			System.out.println("I-:"+i);
			k--;
		}while(k>=121);
	}
}
