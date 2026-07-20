package LC2;
import java.util.*;

public class Activity2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Reading the input
		System.out.print("Enter the Number: ");
		int number = Math.abs(in.nextInt());
		int sum = 0;
		
		//Extracting and adding the digits
		while(number != 0) {
			sum += number % 10;
			number /= 10;
		}
		
		//Displaying the resultant sum
		System.out.println("Sum of the Digits: " + sum);
		
		in.close();
	}
}