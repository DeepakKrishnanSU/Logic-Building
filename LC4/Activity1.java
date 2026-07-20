package LC4;
import java.util.*;

public class Activity1 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		// Read string and declare variables
		System.out.print("Enter the String: ");
		String string = in.nextLine();
		String reversedString = "";
		
		// Reversing the string
		for (char character : string.toCharArray()) {
			reversedString = character + reversedString;
		}
		
		//Displaying the reversed string
		System.out.println("\nReversed String: " + reversedString);
		
		in.close();
	}
}