
public class MoveZeros {
	public static void main(String[] args) {
		int []arr={3,0,2,2,0,0,4,0,0,0,1};
		int len=arr.length;
		int[] result=new int[len];
		int index=0;
		for(int i=0;i<len;i++){
			if(arr[i]!=0){
				result[index++]=arr[i];
		}
		}
		for(int i=0;i<len;i++){
		System.out.print(result[i]+" " );
		}
	}
}
