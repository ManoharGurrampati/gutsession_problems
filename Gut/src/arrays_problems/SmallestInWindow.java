package arrays_problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SmallestInWindow {

	public static int[] minInEveryWindow(int[] arr, int k) {
		int n = arr.length;
		int[] result = new int[n - k + 1];

		// indices; values decreasing front to back
		Deque<Integer> dq = new ArrayDeque<>();

		for (int i = 0; i < n; i++) {

			// 1. drop from the back: greater elements can never be the min again
			while (!dq.isEmpty() && arr[dq.peekLast()] > arr[i]) {
				dq.pollLast();
			}

			// 2. add the new index at the back
			dq.addLast(i);

			// 3. drop from the front: the oldest index has left the window
			if (dq.peekFirst() < i - k + 1) {
				dq.pollFirst();
			}

			// 4. a full window exists, so the front holds the min.
			if (i >= k - 1) {
				result[i - k + 1] = arr[dq.peekFirst()];
			}
		}
		return result;
	}

	public static void main(String[] args) {
		int[] array = { 1, 3, -1, -3, 5, 3, 6, 7 };
		int k = 3;
		System.out.println(Arrays.toString(minInEveryWindow(array, k)));
	}

}
