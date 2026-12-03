package JavaPractice;

//Write a Java program to count how many numbers between 1 and 100 are:
//	• Divisible by 2. 
//	•Divisible by 5. 
//	• Divisible by both 2 and 5. 

public class CountNumbers {
  public static void main(String[] args) {
	  int divBy2=0;
	  int divBy5 =0;
	  int divByBoth=0;
	for(int i=1; i<=100; i++) {
		if(i%2==0) {
			divBy2++;
		}
	
		if(i%5==0) {
			divBy5++;
		}
	
		if(i%2==0 && i%5==0) {
			divByBoth++;
		}
		
	}
	System.out.println("Divisible by 2: " + divBy2);
    System.out.println("Divisible by 5: " + divBy5);
    System.out.println("Divisible by both: " + divByBoth);
}
}
