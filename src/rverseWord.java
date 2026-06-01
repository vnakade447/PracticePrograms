import java.util.Scanner;

public class rverseWord {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string ");
		String str=sc.nextLine();
		
		String word[]=str.split(" ");
		for(int i=0;i<=word.length-1;i++) {
			StringBuilder sb=new StringBuilder(word[i]);
			sb.reverse().toString();
			System.out.print(sb);
			if(i<word.length) {
				System.out.print(" ");
			}
			
		}
	}

}
