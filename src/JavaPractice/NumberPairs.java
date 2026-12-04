package JavaPractice;

//Problem: Print all possible pairs of numbers between 1 and 4. Output: - 
//1 1 
//1 2
//1 3
//1 4
//2 1
//2 2
//2 3
//2 4
//3 1
//3 2 and so on  

public class NumberPairs {
public static void main(String[] args) {
	for(int i=1; i<=4; i++) {
		for(int j=1; j<=4; j++) {
			System.out.println(i+" "+j);
		}
		System.out.println();
	}
}
}
