package two_pointer;

public class Remove_Duplicates {

	public static void main(String[] args) {

		int[] input = { 1, 1, 2, 2, 3, 4, 4 };
		int left = 0;
		int right = 1;
		int counter = 1;

		for (int i = 0; i < input.length - 1; i++) {
			if (input[left] == input[right]) {
				right++;
			} else {
				left++;
				right++;
				counter++;
			}
		}
		System.out.println(counter);
	}

}
