package ArraysQPractice;

public class CountOccurrenceOfElement10 {
  public static void main(String[] args) {
	  
	  // Count how many times a particular number appears in an array.
	  
	int arr[] = {10, 20, 10,20, 30, 10, 40};
	
	int element =10;
	
	int count =0;
	
	for(int i=0; i<arr.length; i++) {
		if(element==arr[i]) {
			count++;
		}
	}
	System.out.println(count);
}
}
