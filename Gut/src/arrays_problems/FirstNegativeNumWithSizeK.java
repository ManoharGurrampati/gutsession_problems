package arrays_problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class FirstNegativeNumWithSizeK {
//	Brute - force : Time Complexity -> O(n X k).
	public static void firstNegativeNum1(int[] array, int k) {
		int n = array.length;
		for (int i = 0; i <= n - k; i++) {
			int firstNegativeNum = 0;
			for (int j = i; j < k + i; j++) {
				if (array[j] < 0) {
					firstNegativeNum = array[j];
					break;
				}
			}
			System.out.print(firstNegativeNum + " ");
		}
		System.out.println();
	}

//  Optimized Solution : time complexity : O(n).
	public static int[] firstNegativeNum2(int[] array, int k) {
		int n = array.length;
		int[] res = new int[array.length - k + 1];
		Deque<Integer> dq = new ArrayDeque<>();
		for (int i = 0; i < n; i++) {
//			 add new negative's indexs
			if (array[i] < 0) {
				dq.addLast(i);
			}
//			 front index left the window
			if (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
				dq.pollFirst();
			}
//			 a full window exists
			if (i >= k - 1) {
				res[i - k + 1] = dq.isEmpty() ? 0 : array[dq.peekFirst()];
			}
		}
		return res;
	}

	public static void main(String[] args) {
		int[] array = { 12, -1, -7, 8, -15, 30, 16, 28 };
		int k = 3;
		firstNegativeNum1(array, k);
		System.out.println(Arrays.toString(firstNegativeNum2(array, k)));
	}
}
