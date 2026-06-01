import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterCountFromString {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string to character count ");
		String str=sc.nextLine();
		
		Map<Character,Integer> map=new HashMap<>();
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)!=' ') {
				if(map.containsKey(str.charAt(i))) {
					map.put(str.charAt(i), map.get(str.charAt(i))+1);
				}
				else {
					map.put(str.charAt(i), 1);
				}
			}
		}
		
		System.out.println("character count of string is as below ");
		for(Map.Entry<Character, Integer> entry:map.entrySet()) {
			System.out.println(entry.getKey()+" :- "+entry.getValue());
		}
		
	}

}
