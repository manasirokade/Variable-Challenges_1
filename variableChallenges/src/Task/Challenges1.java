package Task;
import java.util.Scanner;

public class Challenges1 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		
			int age = sc.nextInt();
			 
			if(age>=18) {
				System.out.println("ELIGIBLE");
			}
			else {
				System.out.println("NOT ELIGIBLE");
			}
			
			sc.close();
		
	}

}
