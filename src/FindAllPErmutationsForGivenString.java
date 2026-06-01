import java.util.Scanner;

public class FindAllPErmutationsForGivenString {
	
	public static void swap(char[] arr,int i,int j) {
		char temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}
	
	public static void permut(char[] arr, int index) {
		if(index==arr.length-1) {
			System.out.println(String.valueOf(arr));
			return;
		}
		
		for(int i=index;i<arr.length;i++) {
			swap(arr,index,i);
			permut(arr,index+1);
			swap(arr,index,i);
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String str=sc.nextLine();
		
		permut(str.toCharArray(),0);
	}

}
