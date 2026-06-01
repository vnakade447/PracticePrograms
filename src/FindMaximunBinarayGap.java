import java.util.Scanner;

public class FindMaximunBinarayGap {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		String binaray=Integer.toBinaryString(num);
		
		int maxGap=0;
		int currentGap=0;
		
		for(char ch:binaray.toCharArray()) {
			if(ch=='0') {
				currentGap++;
			}
			else {
				maxGap=Math.max(maxGap,currentGap);
				currentGap=0;
			}
		}
		System.out.println("Binaray value is : "+binaray);
		System.out.println("Max binary gap is : "+maxGap);
	}

}
