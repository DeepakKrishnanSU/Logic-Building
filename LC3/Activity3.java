package LC3;
import java.util.*;

public class Activity3 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Declare array
		int[] reverseArray = new int[10];
		
		//Read input and store in the array
		System.out.println("Enter the array elements:");
		for (int i = 0; i < 10; i++) {
			reverseArray[i] = in.nextInt();
		}
		
		//Swap element till middle
		for(int i = 0; i < 5; i++) {
			int temp = reverseArray[9 - i];
			reverseArray[9 - i] = reverseArray[i];
			reverseArray[i] = temp;
		}
		
		//Display the reversed array in order
		System.out.print("\nReversed array: ");
		for (int i = 0; i < 10; i++) {
			if (i == 9)
				System.out.print(reverseArray[i]);
			else
				System.out.print(reverseArray[i] + ", ");
		}
		in.close();
	}
}