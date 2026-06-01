import java.util.Arrays;
import java.util.Scanner;

public class FindKthSmallextAndLargestElement {
	
	public static void main(String[] args) {
		int[] arr={7, 10, 4, 3, 20, 15};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the k value");
		int k=sc.nextInt();
		
		int samallest=arr[k-1];
		int largest=arr[arr.length-k];
		
		Arrays.sort(arr);
		System.out.println(arr);
		System.out.println("smallest "+k+"th value is " + samallest);
		System.out.println("largest "+k+"th value is " + largest);
	}

}
