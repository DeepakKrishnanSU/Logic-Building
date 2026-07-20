package LC2;
import java.util.*;

public class Activity4 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Read input and declaring variables
		System.out.print("Enter the Number: ");
		int number = in.nextInt();
		int unsignedNumber = Math.abs(number);
		int power = 0;
		int decimal = 0;
		
		//Converting to decimal
		while(unsignedNumber != 0) {
			decimal += (int) ((unsignedNumber % 10) * Math.pow(2, power));
			unsignedNumber /= 10;
			power++;
		}
		
		//Checking for the sign
		if(number < 0)
			decimal *= -1;
		
		//Display the digits count
		System.out.println("Decimal Equivalent of "+number+": "+decimal);
		in.close();
	}
}