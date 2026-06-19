package Pattern01;

public class MaximumAverageSubarray {

	public static void main(String[] args) {
		System.out.println(brutForce(new int[] { 1, 2, 3, 4, 5, 6 }, 5));
	}

	public static double brutForce(int nums[], int target) {
		int maxVal = 0;
		for (int i = 0; i <= nums.length - target; i++) {
			int sum = 0;
			for (int j = i; j < i + target; j++) {
				sum = sum + nums[j];
			}
			maxVal = Math.max(maxVal, sum);
		}

		return (double) maxVal / target;
	}
}
