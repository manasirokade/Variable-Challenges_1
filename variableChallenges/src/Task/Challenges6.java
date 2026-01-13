package Task;
import java.util.Scanner;
public class Challenges6 {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		
		int age =sc.nextInt();
		double salary=sc.nextDouble();
		int creditScore=sc.nextInt();
		
		if(age>=21) {
			if(salary >= 25000 && creditScore >=700) {
				System.out.println("LOAN APPROVED");
		}
		else {
				System.out.println("LOAN REJECTED");
				}
		
		}
			else{
				System.out.println("LOAN REJECTED");
				}
		
	
		sc.close();

}
}
