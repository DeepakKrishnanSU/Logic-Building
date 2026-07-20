package LC5;
import java.util.*;

public class Activity1 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Reading input
		System.out.print("Enter the array elements(separated by space): ");
		int[] numbers = new int[10];
		for (int i = 0; i < 10; i++) {
			numbers[i] = in.nextInt();
		}
		
		// Using Bubble sort to sort the array
		for (int i = 0; i < 9; i++) {
			boolean swapped = false;
			
			for (int j = 0; j < 9 - i; j++) {
				if (numbers[j] < numbers[j + 1]) {
					int temp = numbers[j];
					numbers[j] = numbers[j + 1];
					numbers[j + 1] = temp;
					swapped = true;
				}
			}
			
			if (!swapped) {
				break;
			}
		}
		
		// Display the sorted array
		System.out.print("\nArray in Descending Order: ");
		for (int i = 0; i < 10; i++) {
			if (i == 9) {
				System.out.print(numbers[i]);
			}
			else {
				System.out.print(numbers[i] + ", ");
			}
		}
		
		in.close();
	}
}