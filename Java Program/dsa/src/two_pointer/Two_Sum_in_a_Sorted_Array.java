package two_pointer;

public class Two_Sum_in_a_Sorted_Array {

	public static void main(String[] args) {

		int[] nums = { 1, 2, 4, 6, 8, 9, 14 };
		int target = 13;
		
		int left = 0;
		int right = nums.length-1;
		boolean bool = false;
		
		while(right>left) {
			int sum = nums[left]+nums[right];
			if(sum<target) {
				left++;
			}
			else if(sum>target) {
				right--;
			}
			else {
				bool = true;
				break;
			}
		}
		if(bool) {
			System.out.println("the index is = "+left+" and "+right);
		}
		else {
			System.out.println("Not Found");
		}
	}

}
