package StringPractice;

public class CheckStrtAndEnd {
 public static void main(String[] args) {
	// Wap to replace to check wheather a String strats with "Java" and ends with "ing"
	// "Java Prgramming"
	 
	 String s1 = "Java Programming";
	 System.out.println(s1.startsWith("Java"));
	 System.out.println(s1.endsWith("ing"));
	 System.out.println(s1.endsWith("Java"));
	 System.out.println(s1.endsWith("Java Programming"));
	 System.out.println(s1.startsWith("Java Pr"));
	 System.out.println(s1.endsWith("Progr"));
	 System.out.println(s1.startsWith("Progr"));
}
}
