package JavaPractice;

// Wap a java program to print numbers between 1 and 50 are divisible by both 3 and 5
public class PrintDivisibleBy3and5 {
  public static void main(String[] args) {
	   for(int i=1; i<=50; i++) {
		   if(i%3==0 && i%5==0) {
			   System.out.println(i);
		   }
	   }
}
}
