package Patterns;

public class ReverseStringPattern {
   public static void main(String[] args) {
	String input = "JAVA";
	for(int i=input.length(); i>=1; i--) {
		for(int j=0; j<i; j++) {
			System.out.print(input.charAt(j));
		}
		System.out.println();
	}
}
}
