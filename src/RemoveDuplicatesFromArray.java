
public class RemoveDuplicatesFromArray {
	
	public static void main(String[] args) {
		int[]  arr= {5,3,5,6,2,4,5,6,15};
		
		for(int i=0;i<arr.length;i++) {
			boolean isDuplicate=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				System.out.print(arr[i]+",");
			}
		}
		
		System.out.println();
		String str="accommodation";
		String result="";
		for(int i=0;i<str.length();i++) {
			boolean isDuplicate=false;
			for(int j=0;j<i;j++) {
				if(str.charAt(i)==str.charAt(j)) {
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				result+=str.charAt(i);
			}
		}
		System.out.println(result);
		
	}

}
