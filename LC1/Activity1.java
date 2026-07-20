package LC1;
import java.util.*;

public class Activity1{

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		//Reading Input
		System.out.print(" A = ");
		int a = in.nextInt();
		System.out.print(" B = ");
		int b = in.nextInt();
		System.out.print(" C = ");
		int c = in.nextInt();
		
		//Rotating the values
		int temp = c;
		c = b;
		b = a;
		a = temp;
		
		//Displaying the Result
		System.out.println("After rotation:");
		System.out.println("A = " + a);
		System.out.println("B = " + b);
		System.out.println("C = " + c);
		
		in.close();
	}
}