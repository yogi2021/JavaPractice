package JavaPractice;

//Write a Java program to print numbers from 1 to 30. Conditions: 
//• Skip numbers divisible by 3.
//• Skip numbers divisible by 5. 
//• Print all remaining numbers. 

public class FindMissingNum {
  public static void main(String[] args) {
	for(int i=1; i<=30; i++) {
		if(i%3==0) {
			continue;
		}
		
		if(i%5==0) {
			continue;
		}
		else {
			System.out.println(i);
		}
	}
}
}
