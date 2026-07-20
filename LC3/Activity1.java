package LC3;
import java.util.*;

public class Activity1 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Declaring variables
		int[] num = new int[10];
		int sum = 0;
		
		//Getting input into the array and adding the elements
		System.out.println("Enter the Array Elements:");
		for(int i = 0;i < 10;i++) {
			num[i] = in.nextInt();
			sum += num[i];
		}
		
		//Displaying the sum
		System.out.println("Sum of array elements: " + sum);
		
		in.close();
	}
}