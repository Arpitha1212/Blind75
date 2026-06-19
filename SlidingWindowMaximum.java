package Pattern01;

import java.util.Arrays;

public class SlidingWindowMaximum {
	public static void main(String[] args) {
		System.out.println(Arrays.toString(brutForce(new int[] {1,3,-1,-3,5,3,6,7},3)));
	}

	public static int[] brutForce(int[] nums, int k) {
		int[] arr = new int[nums.length-k+1];
		
		for(int i =0;i<=nums.length-k;i++) {
			int max = nums[i];
			for(int j=i;j<i+k;j++) {
				max = Math.max(max, nums[j]);
			}
			arr[i] = max;
		}
		
		return arr;
	}

}
