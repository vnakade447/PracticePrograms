import java.util.Scanner;

public class RemoveDuplicatesFromString {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String str=sc.nextLine();
		StringBuilder sb=new StringBuilder(str);
		for(int i=0;i<sb.length();i++) {
			int count=1;
			if(sb.charAt(i)!=' ') {
				for(int j=i+1;j<sb.length();j++) {
					if(sb.charAt(i)==sb.charAt(j)) {
						count++;
						sb.deleteCharAt(j);
						j--;
					}
				}
				System.out.println(sb.charAt(i)+" :- "+count);
			}
		}
		System.out.println(sb);
	}

}
