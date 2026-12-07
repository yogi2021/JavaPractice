package StringPractice;

public class CompareToString4 {
   public static void main(String[] args) {
	   // Compare two string
	   
	   String s1 = "JAVA";
	   String s2 = "Java";
	   
	
	   System.out.println(s1==s2);                     //false
	   System.out.println(s1.equals(s2));               // false
	   System.out.println(s1.equalsIgnoreCase(s2));     // true
   }
}
