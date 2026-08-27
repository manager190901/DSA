package two_pointer;

import java.util.Scanner;

public class Valid_Palindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		sc.close();
		
		int left = 0;
		int right = str.length()-1;
		boolean bool = true;
		
		while(right>left) {
			if(str.charAt(left)!=str.charAt(right)) {
				bool = false;
				break;
			}
			left++;
			right--;
		}
		if(bool) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
	}

}
