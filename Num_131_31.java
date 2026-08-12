package controlStatement;

public class Num_131_31 {
	public static void main(String[] args) {
		for(int i=131;i>=31;i--) {
			
			if(i%4==0 && i%7==0) {
				continue;
			}
			System.out.println("Num-:"+i);
		}
	}
}
