package controlStatement;

public class Continue_State {
	public static void main(String[] args) {
		for(int k=1;k<=30;k++) {
			if(k%3==0) {
				continue;
			}
			System.out.println("K-:"+k);
		}
	}
}
