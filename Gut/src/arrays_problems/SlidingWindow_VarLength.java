package arrays_problems;

public class SlidingWindow_VarLength {

	public static void findMaxSubStringLen(int[] array, int k) {
		int left = 0, sum = 0, len = 0;

		for (int right = 0; right < array.length; right++) {
			sum += array[right];
			while (sum > k) {
				sum -= array[left];
				left++;
			}
			len = Math.max(len, right - left + 1);
		}
		System.out.println(len);
	}

	public static void main(String[] args) {
		int[] array = { 2, 1, 3, 1, 1, 4 };
		findMaxSubStringLen(array, 6);

	}

}
