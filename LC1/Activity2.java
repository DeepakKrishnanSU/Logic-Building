package LC1;
import java.util.*;

public class Activity2 {
	public static void main(String [] args) {
		Scanner in = new Scanner(System.in);
		int passCount = 0;
		
		//Loop for 3 Student input
		for(int i = 0;i < 3;i++) {
			
			//Reading student marks
			System.out.print("Mark of Student " + (i + 1) + ": ");
			int mark = in.nextInt();
			
			//Checking and display student pass or fail
			if(mark >= 35) {
				System.out.println("The Student " + (i + 1) + " has Passed\n");
				passCount++;
			}
			else
				System.out.println("The Student " + (i + 1) + " has Failed\n");
		}
		
		//Displaying the count of passed students
		System.out.println("Number of Students Passed = "+ passCount);
		in.close();
	}
}