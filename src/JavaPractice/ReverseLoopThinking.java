package JavaPractice;

//Write a Java program to print numbers from 20 to 1. Apply the following conditions: 
//	• Print "Java" instead of numbers divisible by 4.
//	• Print "Full Stack" instead of numbers divisible by 6. 
//    • Print "Java Full Stack" if a number is divisible by both 4 and 6. 

public class ReverseLoopThinking {
  public static void main(String[] args) {
	for(int i=20; i>0; i--) {
		if(i%4==0 && i%6==0) {
			System.out.println("Java Full stack");
		}
			else if(i%4==0) {
			System.out.println("Java");
		}
			else if(i%6==0) {
			System.out.println("Full stack");
		}
		
		
		else {
		System.out.println(i);
	}
}
}
}