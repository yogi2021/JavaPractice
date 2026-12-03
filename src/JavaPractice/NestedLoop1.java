package JavaPractice;

public class NestedLoop1 {
    public static void main(String[] args) {
		for(int i=1; i<4; i++) {
			System.out.println("Person :"+ i);
			
			for(int j=1; j<6; j++) {
				System.out.println("The Person gave at: "+j+ "Chocolates");
			}
		}
	}
}
