package JavaPractice;

public class ReverseLoopThinking {
  public static void main(String[] args) {
	for(int i=20; i>0; i--) {
		if(i%4==0 && i%6==0) {
			System.out.println("Java Full stack");
		}
			else if(i%4==0) {
			System.out.println("Java");
		}
			else if(i%6==0) {
			System.out.println("Full stack");
		}
		
		
		else {
		System.out.println(i);
	}
}
}
}