package controlStatement;

public class Break_State {
	public static void main(String[] args) {
		for(int i=100;i<=150;i++) {
			System.out.println("I-:"+i);
			if(i==130) {
				break;
			}
			System.out.println("Apple");
		}
	}
}
