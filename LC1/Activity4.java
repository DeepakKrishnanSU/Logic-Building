package LC1;
import java.util.*;

public class Activity4 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		//Reading Input
		System.out.print("Enter the Number: ");
		int number = in.nextInt();
		
		//Checking for Even or Odd or Zero and Displaying the Result
		if(number == 0)
			System.out.println("The Number " + number + " is Zero");
		
		else if(number % 2 == 0)
			System.out.println("The Number " + number + " is Even");
		
		else
			System.out.println("The Number " + number + " is Odd");
		
		in.close();
	}
}