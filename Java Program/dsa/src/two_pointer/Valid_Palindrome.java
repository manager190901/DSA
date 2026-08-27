package two_pointer;

import java.util.Scanner;

public class Valid_Palindrome {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		sc.close();

		int left = 0;
		int right = str.length() - 1;
		boolean bool = true;

		while (left < right) {
			if (!Character.isLetterOrDigit(str.charAt(left))) {
				left++;
				continue;
			}
			if (!Character.isLetterOrDigit(str.charAt(right))) {
				right--;
				continue;
			}
			if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
				bool = false;
				break;
			}
			left++;
			right--;
		}
		if (bool) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}

}
