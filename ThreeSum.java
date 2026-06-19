package Pattern01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

	public static void main(String[] args) {
		List<List<Integer>> resultList = threeSum(new int[] { -1, 0, 1, 2, -1, -4 });
		System.out.println(resultList);
	}

	public static List<List<Integer>> threeSum(int[] nums) {
		List<List<Integer>> listNums = new ArrayList<>();
		Arrays.sort(nums);
		int sum = 0;
		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				for (int k = j + 1; k < nums.length; k++) {
					sum = nums[i] + nums[j] + nums[k];
					if (sum == 0) {
						List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k]);
						if (!listNums.contains(temp)) {
							listNums.add(temp);
						}
					}
				}
			}
		}
		return listNums;
	}

	// we can code the optimized solution i know the approach but no time
	public static List<List<Integer>> threeSumOpt(int[] nums) {
		Arrays.sort(nums);
		List<List<Integer>> listNums = new ArrayList<>();
		int left = 1;
		int right = nums.length - 1;
		for (int i = 0; i < nums.length; i++) {
			int sum = nums[i] + nums[left] + nums[right];
			if (sum < 0) {
				left++;
			} else if (sum > 0) {
				right--;
			}
		}

		return listNums;
	}

}
