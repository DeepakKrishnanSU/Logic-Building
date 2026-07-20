package LC4;
import java.util.*;

public class Activity4 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Read input
		System.out.print("Enter the String: ");
		String string = in.nextLine();
		
		// Declare variables and arrays
		int stringLength = string.length();
		char[] characters = new char[stringLength];
		int[] count = new int[stringLength];
		int uniqueCharacterCount = 0;
		
		// Loop each character
		for (char character : string.toCharArray()) {
			
			// Declare variables to check the character presents and position
			boolean characterPresent = false;
			int characterPresentIndex = 0;
			
			// Check the previous existence of a character
			for (characterPresentIndex = 0; characterPresentIndex < uniqueCharacterCount; characterPresentIndex++) {
				if (characters[characterPresentIndex] == character) {
					characterPresent = true;
					break;
				}
			}
			
			// Check for presence
			if (characterPresent) {
				// Increment the count of the already present character
				count[characterPresentIndex]++;
			}
			else {
				// Add the new character to the array, make it's count 1 and increment the unique character count
				characters[uniqueCharacterCount] = character;
				count[uniqueCharacterCount] = 1;
				uniqueCharacterCount++;
			}
		}
		
		// Display the characters with their frequency
		System.out.println("\nCharacter Count:");
		for (int i = 0; i < uniqueCharacterCount; i++) {
			System.out.println(characters[i] + " - " + count[i]);
		}
		
		in.close();
	}
}