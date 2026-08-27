package two_pointer;

public class ReverseArray_Inplace {

	public static void main(String[] args) {
		
		int []arr = {6,4,2,3,8,9,1};
		int left = 0;
		int right = arr.length-1;
		
		while(left<right) {
			int temp = arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
			
			left++;
			right--;
		}
		for(int n : arr) {
			System.out.println(n);
		}
	}

}
