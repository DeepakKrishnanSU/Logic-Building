package LC3;
import java.util.*;

public class Activity4 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Declaring arrays
		int[] marks = new int[30];
		int[] count = new int[101];
		
		//Reading input and making frequency count of marks
		System.out.println("\nEnter the array elements:");
		for (int i = 0; i < 30; i++) {
			marks[i] = in.nextInt();
			count[marks[i]]++;
		}
		
		//Displaying the count of existing marks
		System.out.println("\nCount of Marks:");
		for (int i = 0; i < 101; i++) {
			if (count[i] == 1) {
				System.out.println("Mark " + i + "/100 : " + count[i] + " Student");
			}
			else if (count[i] > 1) {
				System.out.println("Mark " + i + "/100 : " + count[i] + " Students");
			}
		}
		in.close();
	}
}