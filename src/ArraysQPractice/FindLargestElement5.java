package ArraysQPractice;

public class FindLargestElement5 {
  public static void main(String[] args) {
	  
	  // Find the maximum element present in an array.
	 
	int arr[] = {10, 90, 30, 40, 25};
	 int max=0;
	
	for(int i=0; i<arr.length; i++) {
		if(max<arr[i]) {
			max=arr[i];
		}
	}
	System.out.println(max);
}
}
