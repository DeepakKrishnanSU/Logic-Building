package LC5;
import java.util.*;

public class Activity3 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Declaring variables and arrays
		int[] numbers = new int[25];
		int firstIndex = 25;
		int lastIndex = -1;
		int maximumValue = Integer.MIN_VALUE;
		
		// Read input and find maximum value
		System.out.print("Enter the array elements(separated with spaces): ");
		for (int i = 0; i < 25; i++) {
			numbers[i] = in.nextInt();
			
			if (numbers[i] > maximumValue) {
				maximumValue = numbers[i];
			}
		}
		
		// Find the first and last occurrence of the maximum value
		for (int i = 0; i < 25; i++) {
			if (maximumValue == numbers[i]) {
				if (i < firstIndex) {
					firstIndex = i;
				}
				
				if (i > lastIndex) {
					lastIndex = i;
				}
			}
		}
		
		// Display the maximum value, the first position and the last position
		System.out.println("\nMaximum Value: " + maximumValue);
		System.out.println("First Position: " + (firstIndex + 1));
		System.out.println("Last Position: " + (lastIndex + 1));
		
		in.close();
	}
}