package LC2;
import java.util.*;

public class Activity5 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Reading input and declaring variables
		System.out.print("Enter the Number: ");
		int number = in.nextInt();
		
		if(number <= 1) {
			System.out.println("Invald Input");
			in.close();
			return;
		}
		int smallestDivisor = 0;
		
		//Getting the smallest divisor
		for(int i = 2;i <= number / 2;i++)
			if(number % i == 0) {
				smallestDivisor=i;
				break;
			}
		
		//Checking for no divisors and displaying
		if(smallestDivisor == 0)
			System.out.println("The Samllest Exact Divisor of " + number + ": " + number);
		else
			System.out.println("The Samllest Exact Divisor of " + number + ": " + smallestDivisor);
		
		in.close();
	}
}