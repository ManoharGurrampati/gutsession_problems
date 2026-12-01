package arrays_problems;

public class MaxSumSubArrayOfSizeK {

	public static Integer optimizedSol(int[] array, int k) {
		if (array.length < k) {
			return null;
		}
		int window_sum = 0;

		for (int i = 0; i < k; i++) {
			window_sum += array[i];
		}

		int max_sum = window_sum;
		for (int i = k; i < array.length; i++) {
			window_sum = window_sum + array[i] - array[i - k];

			max_sum = Math.max(max_sum, window_sum);
		}

		return max_sum;
	}

	public static void main(String[] args) {
		int[] array = { 2, 1, 5, 1, 3, 2 };

		Integer num = optimizedSol(array, 3);

		if (num != null) {
			System.out.println("Maximum Sub Array Sum With Size K : " + num);
		} else {
			System.out.println("Array size should be greater than window size k.!");
		}

	}

}
