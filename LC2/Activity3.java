package LC2;
import java.util.*;

public class Activity3 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		//Reading input and declaring variables
		System.out.print("Enter the Number: ");
		int number = in.nextInt();
		String binary = "";
		
		if(number == 0)
			binary = "0";
		else {
			int unsignedNumber = Math.abs(number);
			
			//Calculate the binary equivalent
			while(unsignedNumber != 0) {
				binary = (unsignedNumber % 2) + binary;
				unsignedNumber /= 2;
			}
			
			//Checking for the Sign
			if(number < 0)
				binary = "-" + binary;
		}
		
		//Display the binary number
		System.out.println("Binary Equivalent of " + number + ": " + binary);
		
		in.close();
	}
}