package LC3;
import java.util.*;

public class Activity5 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Declaring arrays
		int[] marks = new int[30];
		int[] count = new int[10];
		
		// Reading input and making frequency count of marks
		System.out.println("\nEnter the array elements:");
		for (int i = 0; i < 30; i++) {
			marks[i] = in.nextInt();
			if (marks[i] % 10 == 0 && marks[i] != 0) {
				count[(marks[i] / 10) - 1]++;
			}
			else {
				count[Math.floorDiv(marks[i], 10)]++;
			}
		}
		
		// Displaying the count
		System.out.println("\nCount of Marks:");
		
		// Display 0 to 10% students mark
		if (count[0] == 1) {
			System.out.println("0% to 10% : " + count[0] + " Student");
		}
		else {
			System.out.println("0% to 10% : " + count[0] + " Students");
		}
		
		// Handle the 0–10 range separately because it contains 11 values (0 through 10).
		
		// Display the other percentage marks
		for (int i = 1; i < 10; i++) {
			if (count[i] == 1) {
				System.out.println(((i * 10) + 1) + "% to " + ((i + 1) * 10) + "% : " + count[i] + " Student");
			}
			else {
				System.out.println(((i * 10) + 1) + "% to " + ((i + 1) * 10) + "% : " + count[i] + " Students");
			}
		}
		
		in.close();
	}
}