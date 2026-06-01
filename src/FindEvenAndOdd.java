
public class FindEvenAndOdd {
	
	public static void main(String[] args) {
		int num=87530;
		
		while(num>0) {
			int temp=num%10;
			if(temp%2==0) {
				System.out.println(temp+" is even number");
			}
			else {
				System.out.println(temp+" is odd number");
			}
			num=num/10;
		}
	}

}
