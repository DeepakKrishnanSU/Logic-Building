package LC1;
import java.util.*;

public class Activity3 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		int nonNegativeCount=0;
		
		
		System.out.println("Enter the 5 Numbers: ");
		for(int i = 0;i < 5;i++) {
			
			//Reading the Numbers
			int n = in.nextInt();
			
			//Checking for Positive
			if(n >= 0)
				nonNegativeCount++;
		}
		
		//Displaying the Results
		System.out.println("\nNumber of Positive Numbers: "+nonNegativeCount);
		System.out.println("Number of Negative Numbers: "+(5-nonNegativeCount));
		
		in.close();
	}
}