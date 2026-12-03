package JavaPractice;

//Write a Java program to print the multiplication table of 5 from 1 to 10, but skip the multiplication of 5 × 5.
public class MultiplicationTable {
   public static void main(String[] args) {
	   int num =5;
	   
	for(int i =1; i<=10; i++) {
		
		if(num*i == 25) {
			continue;
		}
			System.out.println(num+" X "+i+" = "+num*i);
	
	}
}
}
