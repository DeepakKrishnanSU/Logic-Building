package LC4;
import java.util.*;

public class Activity5 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Reading input strings
		System.out.print("Enter String 1: ");
		String string1 = in.nextLine();
		
		System.out.print("\nEnter String 2: ");
		String string2 = in.nextLine();
		String reversedString = "";
		
		// Reversing the second string
		for (char character : string2.toCharArray()) {
			reversedString = character + reversedString;
		}
		
		// Concatenating Strings
		String concatenatedString = string1 + reversedString;
		
		// Display the concatenated string
		System.out.println("\nConcatenated String: " + concatenatedString);
		
		in.close();
	}
}