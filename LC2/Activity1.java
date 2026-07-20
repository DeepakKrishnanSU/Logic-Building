package LC2;
import java.util.*;

public class Activity1 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		//Read Input
		System.out.print("Enter the Number: ");
		int number = Math.abs(in.nextInt());
		int digitCount = 0;
		
		//Count the digits
		do {
			digitCount++;
			number /= 10;
		}while(number != 0);
		
		//Display the digits count
		System.out.println("\nNumber Length: " + digitCount + " digits");
		
		in.close();
	}
}