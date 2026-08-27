package two_pointer;

public class Remove_The_Duplicates_In_Place {

	public static void main(String[] args) {
		
		int[] nums = {1, 1, 2, 2, 3, 3, 4};
		int slow = 0;
		int fast = 1;
		int count = slow;
		
		while(fast<nums.length) {
			if(nums[slow]==nums[fast]) {
				fast++;
			}
			else {
				nums[slow+1]=nums[fast];
				slow++;
				fast++;
				count++;
			}
		}
		for(int i=0; i<count+1; i++) {
			System.out.println(nums[i]);
		}
	}

}
