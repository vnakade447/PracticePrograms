package StarPatternProgram;

import java.util.Scanner;

public class ReversePyramid {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter number of rows");
		int row=sc.nextInt();
		for(int i=row;i>=1;i--) {
			for(int s=1;s<=row-i;s++) {
				System.out.print(" ");
			}
			for(int j=1;j<=(2*i-1);j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
