
public class reverseEveryWord {
	public static void main(String[] args) {
		
		String str="java is good language";
		
		String arr[]=str.split(" ");
		for(int i=0;i<=arr.length-1;i++) {
			
			StringBuilder sb=new StringBuilder(arr[i]);
			sb.reverse();
			System.out.print(sb);
			if(i<arr.length-1){
				System.out.print(" ");
			}
		}
		
	}

}
