package AdvStringPractice;

public class CountVowels1 {
    public static void main(String[] args) {
		// Count the total number of vowels in "Application"
    	
    	String vowels =  "Application";
    	
    	int count=0;
    	
    	
    	
    	
    	for(int i=0; i<vowels.length(); i++) {
    		char original = vowels.charAt(i);
//    		System.out.println(original);
    		

    		if(original =='A' || original == 'a' || original=='E' || original == 'e'|| 
    				original=='I' || original == 'i'|| original=='O' || original == 'o' || original=='U' || original == 'u') {
    			count++;
    		}
    		
    		
    		
    	}
    	System.out.println(count);
	}
}
