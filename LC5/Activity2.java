package LC5;
import java.util.*;

public class Activity2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Reading array length
		System.out.print("Array Length: ");
		int length = in.nextInt();
		
		// Declaring variable and arrays
		int[] numbers = new int[length];
		int[] uniqueNumbers = new int[length];
		int uniqueNumberCount = 0;
		
		// Reading array elements and removing duplicates
		System.out.print("Enter "+ length + " array elements(separated with spaces): ");
		for (int i = 0; i < length ; i++) {
			numbers[i] = in.nextInt();
			
			// Check for first element
			if (i == 0) {
				
				// First element add as a unique element
				uniqueNumbers[uniqueNumberCount] = numbers[i];
				uniqueNumberCount++;
			}
			else {
				
				// Check if the number is same as the last unique element
				if (uniqueNumbers[uniqueNumberCount - 1] != numbers[i]) {
					uniqueNumbers[uniqueNumberCount] = numbers[i];
					uniqueNumberCount++;
				}
			}
		}
		
		// Display the array element with no duplicates
		System.out.print("\nArray with no duplicates: ");
		for (int i = 0; i < uniqueNumberCount; i++) {
			if (i == uniqueNumberCount - 1) {
				System.out.print(uniqueNumbers[i]);
			} 
			else { 
				System.out.print(uniqueNumbers[i] + ", "); 
			}
		}
		
		in.close();
	}
}