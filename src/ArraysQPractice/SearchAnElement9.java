package ArraysQPractice;

public class SearchAnElement9 {
   public static void main(String[] args) {
	   
	   //Check whether a given element is present in an array.
	   
	int arr[] = {10,20, 30,40,50};
	
	int search = 40;
	
	for(int i=0; i<arr.length; i++) {
		if(search == arr[i]) {
			System.out.println("Element Found at: "+ i);
		}
	}
}
}
