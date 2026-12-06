package arrays_problems;

//  Given an array of positive integers nums and a target K, 
//  find the length of the smallest contiguous subarray whose sum is greater than or equal to K. 
//  If no such subarray exists, return 0.
public class SlidingWindow_varLenPblm3 {
	public static int findMinSubArrayLen(int[] array, int target) {

		int min = Integer.MAX_VALUE, left = 0, sum = 0;
		for (int right = 0; right < array.length; right++) {
			sum += array[right];
			while (sum >= target) {
				min = Math.min(min, right - left + 1);
				sum -= array[left++];
			}
		}

		if (min != Integer.MAX_VALUE) {
			return min;
		} else {
			return 0;
		}

	}

	public static void main(String[] args) {
		int[] array = {};
		int len = findMinSubArrayLen(array, 5);
		System.out.println(len);
	}

}
