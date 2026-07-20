package LC5;
import java.util.*;

public class Activity4 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Declaring the array and read the input
		int[] numbers = new int[15];
		System.out.print("Enter the array elements(separated wth spaces): ");
		for (int i = 0; i < 15; i++) {
			numbers[i] = in.nextInt();
		}
		
		// Read target value and declare target index
		System.out.print("Target Value: ");
		int target = in.nextInt();
		int targetIndex = -1;
		
		// Find the target using linear search
		for (int i = 0; i < 15; i++) {
			if (numbers[i] == target) {
				targetIndex = i;
				break;
			}
		}
		
		// Check if the target exists in the array and display the result
		if (targetIndex != -1) {
			System.out.println("\nPosition of element " + target + ": " + (targetIndex + 1));
		}
		else {
			System.out.println("\nElement " + target + " is not present in the array");
		}
		
		in.close();
	}
}