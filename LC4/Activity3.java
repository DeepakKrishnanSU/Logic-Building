package LC4;
import java.util.*;

public class Activity3 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Reading input strings
		System.out.print("Enter String 1: ");
		String string1 = in.nextLine();
		
		System.out.print("\nEnter String 2: ");
		String string2 = in.nextLine();
		
		// Concatenating Strings
		String concatenatedString = string1 + string2;
		
		// Display the concatenated string
		System.out.println("\nConcatenated String: " + concatenatedString);
		
		in.close();
	}
}