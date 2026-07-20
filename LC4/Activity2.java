package LC4;
import java.util.*;

public class Activity2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Read input and declare variables
		System.out.print("Enter the String: ");
		String string = in.nextLine();
		String vowels = "AEIOUaeiou";
		boolean vowelPresent = false;
		
		// Replace all vowels in the string based on their case
		for (char character : vowels.toCharArray()) {
			
			if (string.indexOf(character) != -1) {
				vowelPresent = true;
				
				// Check for UpperCase or LowerCase replacement
				if (Character.isUpperCase(character)) {
					string = string.replace(String.valueOf(character), "Z");
				}
				else {
					string = string.replace(String.valueOf(character), "z");
				}
			}
		}
		
		if (vowelPresent) {
			// Display the replaced string 
			System.out.println("\nReplaced String: " + string);
		}
		else {
			// Display the original string as no vowels are present
			System.out.println("\nNo vowels present");
			System.out.println("Original String: " + string);
		}
		
		in.close();
	}
}