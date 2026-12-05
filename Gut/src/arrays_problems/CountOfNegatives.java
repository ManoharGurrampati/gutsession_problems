package arrays_problems;

import java.util.Arrays;

public class CountOfNegatives {

	public static int[] findNoOfNegatives(int[] array, int k) {
		int count = 0;
		int[] res = new int[array.length - k + 1];
//		First window count goes to the )th index of res[].
		for (int i = 0; i < k; i++) {
			if (array[i] < 0) {
				count++;
			}
		}
		res[0] = count;

		for (int i = k; i < array.length; i++) {
//			If the entering element is -ve then increasing the count.
			if (array[i] < 0) {
				count++;
			}
//			If the leaving  element is -ve then decreasing the count.
			if (array[i - k] < 0) {
				count--;
			}
			res[i - k + 1] = count;
		}
		return res;
	}

	public static void main(String[] args) {
		int[] array = { 4, -2, -6, 1, 9, -5, 3 };
		System.out.println(Arrays.toString(findNoOfNegatives(array, 3)));
	}

}
