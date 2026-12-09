package ArraysQPractice;

public class CountEvenAndOddNo7 {
	public static void main(String[] args) {
		// Count Positive and Negative Numbers
	
  int arr[] = {12, 7, 9, 20, 15, 8, 4};
  
  int evenCount = 0;
  int oddCount = 0;
  
  for(int i=0; i<arr.length; i++) {
	  if(arr[i]%2==0) {
		  evenCount++;
		  System.out.println(arr[i]);
	  }else {
		  oddCount++;
		  System.out.println(arr[i]);
	  }
  }
  
  System.out.println("Even Number: "+evenCount);
  System.out.println("Odd Number:" +oddCount);
}
}