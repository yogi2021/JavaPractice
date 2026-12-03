package JavaPractice;

//Predict the output of the following program and explain how many times the loop executes. 

public class loopIncrementSurprise {
	public static void main(String[] args) {
		
	 for(int i=1; i<=10; i++) {
	   if(i % 3 == 0) {
		   System.out.println("Special: "+ i);
	   }else {
		   System.out.println(i);
	   }
   }
}
}