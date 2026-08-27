package two_pointer;

public class All_Unique_Pairs {

	public static void main(String[] args) {

		int[] nums = {-4, -4, -2, -2, 0, 2, 2, 4, 4};
		int target = 0;

		int left = 0;
		int right = nums.length - 1;

		while (right > left) {
			int sum = nums[left] + nums[right];
			if (sum > target) {
				right--;
			} else if (sum < target) {
				left++;
			} else {
				System.out.println(nums[left] + "," + nums[right]);
				left++;
				right--;
				while (left < right && nums[left] == nums[left - 1]) {
					left++;
				}
				if (left < right && nums[right] == nums[right + 1]) {
					right--;
				}
			}

		}

	}

}
