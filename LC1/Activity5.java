package LC1;
import java.util.*;

public class Activity5 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		int sum = 0;
		
		//Reading Input and Adding
		for(int i = 0;i < 3;i++) {
			System.out.print("Enter number " + (i + 1) + ": ");
			sum += in.nextInt();
		}
		
		//Displaying the Sum
		System.out.println("\nThe Resultant Sum = " + sum);
		
		in.close();
	}
}