package LC3;
import java.util.*;

public class Activity2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		//Declare arrays
		int[] nums = new int[20];
		int[] max = new int[3];
		int[] min = new int[3];
		
		//Reading the inputs and assign values to arrays
		System.out.println("Enter the array elements:");
		for (int i = 0; i < 20; i++) {
			nums[i] = in.nextInt();
			if (i < 3) {
				max[i] = i;
				min[i] = i;
			}
		}
		
		//Maximum array swapping
		if (nums[max[0]] > nums[max[1]]) {
			int temp = max[0];
			max[0] = max[1];
			max[1] = temp;
		}
		if (nums[max[0]] > nums[max[2]]) {
			int temp = max[0];
			max[0] = max[2];
			max[2] = temp;
		}
		if (nums[max[1]] > nums[max[2]]) {
			int temp = max[1];
			max[1] = max[2];
			max[2] = temp;
		}
		
		//Minimum array swapping
		if (nums[min[0]] < nums[min[1]]) {
			int temp = min[0];
			min[0] = min[1];
			min[1] = temp;
		}
		if (nums[min[0]] < nums[min[2]]) {
			int temp = min[0];
			min[0] = min[2];
			min[2] = temp;
		}
		if (nums[min[1]] < nums[min[2]]) {
			int temp = min[1];
			min[1] = min[2];
			min[2] = temp;
		}
		
		//Finding by updating the Maximum and Minimum arrays
		for (int i = 3; i < 20; i++) {
			if (nums[i] > nums[max[0]]) {
				max[2] = max[1];
				max[1] = max[0];
				max[0] = i;
			}
			else if (nums[i] > nums[max[1]]) {
				max[2] = max[1];
				max[1] = i;
			}
			else if (nums[i] > nums[max[2]]) {
				max[2] = i;
			}
			
			if (nums[i] < nums[min[0]]) {
				min[2] = min[1];
				min[1] = min[0];
				min[0] = i;
			}
			else if (nums[i] < nums[min[1]]) {
				min[2] = min[1];
				min[1] = i;
			}
			else if (nums[i] < nums[min[2]]) {
				min[2] = i;
			}
		}
		
		//Displaying the Maximum and Minimum 3 elements
		System.out.println("\nTop 3 Maximum array elements: " + nums[max[0]] + ", " + nums[max[1]] + ", " + nums[max[2]]);
		System.out.println("Top 3 Minimum array elements: " + nums[min[0]] + ", " + nums[min[1]] + ", " + nums[min[2]]);
		
		in.close();
	}
}