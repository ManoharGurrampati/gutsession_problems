package arrays_problems;

import java.util.HashMap;
import java.util.Map;

public class SubArraySumEqualsK {

//	brute- force approach.
	public static int findSubArraySum(int[] array, int k) {
		int count = 0;
		int[] prefix = new int[array.length + 1];
		prefix[0] = 0;
		for (int i = 1; i <= array.length; i++) {
			prefix[i] = prefix[i - 1] + array[i - 1];
		}

		for (int i = prefix.length - 1; i >= 0; i--) {
			for (int j = 0; j < i; j++) {
				if (prefix[i] - prefix[j] == k) {
					count++;
				}
			}
		}

		return count;
	}

	public static int findSubArraySumOptimized(int[] array, int k) {
		int count = 0;
		int sum = 0;
		Map<Integer, Integer> map = new HashMap<>();
		int compliment;
		map.put(0, 1);

		for (int i = 0; i < array.length; i++) {
			sum += array[i];
			compliment = sum - k;
			if (map.containsKey(compliment)) {
				count += map.get(compliment);
			}
			map.put(sum, map.getOrDefault(sum, 0) + 1);
		}
		return count;
	}

	public static void main(String[] args) {
		int[] array = { 1, 4, 8, 6, 3, 2, 3, 2 };
		int k = 5;
		System.out.println("Total no.of sub arrays whose sum equals to k : " + findSubArraySumOptimized(array, k));

	}

}
