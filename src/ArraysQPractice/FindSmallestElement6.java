package ArraysQPractice;

public class FindSmallestElement6 {
   public static void main(String[] args) {
	   
	   // Find the Smallest Element
	  
	int arr[] = {12,-2, 76, 4,65};
	int smallest = arr[0];
	
	for(int i=0; i<arr.length; i++) {
		
		if(smallest>arr[i]) {
			
			smallest=arr[i];
		}
	}
	  System.out.println(smallest);
}
}
