package ArraysQPractice;

public class CountPosAndNegNo8 {
 public static void main(String[] args) {
	int arr [] = {10, -5, 20, -8, 0, -16, -3};
	
	int countPositive = 0;
	int countNegative = 0;
	
	for(int i=0; i<arr.length; i++) {
		if(arr[i]>0 || arr[i]==0) {
			countNegative++;
		}else {
			countPositive++;
		}
	}
	
	System.out.println("Negative Number: "+countNegative);
	System.out.println("Positive Number: " + countPositive);
}
}
