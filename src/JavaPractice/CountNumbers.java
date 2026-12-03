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

// using array, also using single variable

//package JavaPractice;
//
//public class CountNumbers {
//    public static void main(String[] args) {
//        // Index 0: div by 2 | Index 1: div by 5 | Index 2: div by both
//        int[] counts = new int[3];
//
//        for (int i = 1; i <= 100; i++) {
//            if (i % 2 == 0) counts[0]++;
//            if (i % 5 == 0) counts[1]++;
//            if (i % 10 == 0) counts[2]++;
//        }
//
//        System.out.println("Divisible by 2: " + counts[0]);
//        System.out.println("Divisible by 5: " + counts[1]);
//        System.out.println("Divisible by both: " + counts[2]);
//    }
//}