package Pattern01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllAnagramsInAString {
	public static void main(String[] args) {
		System.out.println(optimizedSol("cbaebabacd", "abc"));

	}

	public static List<Integer> optimizedSol(String s, String p) {

		List<Integer> resultList = new ArrayList<>();
		int n = s.length();
		int m = p.length();

		int[] countP = new int[26];
		int[] windowSum = new int[26];

		for (int i = 0; i < m; i++) {
			countP[p.charAt(i) - 'a']++;
		}

		for (int i = 0; i < m; i++) {
			windowSum[s.charAt(i) - 'a']++;
		}

		if (Arrays.equals(countP, windowSum)) {
			resultList.add(0);
		}

		for (int i = m; i < n; i++) {
			windowSum[s.charAt(i) - 'a']++;
			windowSum[s.charAt(i-m) - 'a']--;
			if (Arrays.equals(countP, windowSum)) {
				resultList.add(i - m + 1);

			}
		}

		return resultList;
	}
}
