package LC5;
import java.util.*;

public class Activity5 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Reading first array length
		System.out.print("Array 1 Length: ");
		int length1 = in.nextInt();
		
		// Declaring the first array and reading the inputs
		int[] numbers1 = new int[length1];
		System.out.print("\nEnter the array 1 elements(separated with spaces): ");
		for (int i = 0; i < length1; i++) {
			numbers1[i] = in.nextInt();
		}
		
		// Reading second array length
		System.out.print("\nArray 2 Length: ");
		int length2 = in.nextInt();
		
		// Declaring the second array and reading the inputs
		int[] numbers2 = new int[length2];
		System.out.print("Enter the array 2 elements(separated with spaces): ");
		for (int i = 0; i < length2; i++) {
			numbers2[i] = in.nextInt();
		}
		
		// Using Bubble sort to sort the array
		for (int i = 0; i < length1 - 1; i++) {
			boolean swapped = false;
			for (int j = 0; j < length1 - 1 - i; j++) {
				if (numbers1[j] < numbers1[j + 1]) {
					int temp = numbers1[j];
					numbers1[j] = numbers1[j + 1];
					numbers1[j + 1] = temp;
					swapped = true;
				}
			}
			if (!swapped) {
				break;
			}
		}
		
		for (int i = 0; i < length2 - 1; i++) {
			boolean swapped = false;
			for (int j = 0; j < length2 - 1 - i; j++) {
				if (numbers2[j] < numbers2[j + 1]) {
					int temp = numbers2[j];
					numbers2[j] = numbers2[j + 1];
					numbers2[j + 1] = temp;
					swapped = true;
				}
			}
			if (!swapped) {
				break;
			}
		}
		
		// Merging the two sorted arrays
		int[] mergedNumbers = new int[length1+length2];
		
		for (int i = 0; i < mergedNumbers.length; i++) {
			if (i < length1) {
				mergedNumbers[i] = numbers1[i];
			}
			else {
				mergedNumbers[i] = numbers2[i - length1];
			}
		}
		
		// Displaying the merged array
		System.out.print("\nMerged Array: ");
		for (int i = 0; i < mergedNumbers.length; i++) {
			if (i == mergedNumbers.length - 1) {
				System.out.print(mergedNumbers[i]);
			}
			else {
				System.out.print(mergedNumbers[i] + ", ");
			}
		}
		
		in.close();
	}
}