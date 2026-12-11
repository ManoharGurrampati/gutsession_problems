package arrays_problems;

public class MaximumSubArraySum {

//	Optimized Solution.
	public static Integer findSubArrayMax(int[] array) {

		if (array.length == 0) {
			return null;
		}

		int sum = array[0];
		int max = array[0];
		for (int i = 1; i < array.length; i++) {
			sum += array[i];
			if (array[i] > sum) {
				sum = array[i];
			}
			max = Math.max(max, sum);
		}
		return max;
	}

//	Brutt-force Approach
	public static Integer calculateSubArrayMax(int[] array) {

		if (array.length == 0) {
			return null;
		}

		int max = Integer.MIN_VALUE;
		for (int i = 0; i < array.length; i++) {
			int sum = 0;
			for (int j = i; j < array.length; j++) {
				sum += array[j];
				max = Math.max(sum, max);
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int[] array = {};
		Integer maxSum = findSubArrayMax(array);
		System.out.println("The Maximum SubArray Sum is : " + maxSum);
		System.out.println("The Maximum SubArray Sum is : " + calculateSubArrayMax(array));
	}

}
