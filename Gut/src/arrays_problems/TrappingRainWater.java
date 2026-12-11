package arrays_problems;

public class TrappingRainWater {

//	Brute-Force Solution
	public static int maxVolume(int[] heights) {
		if (heights == null || heights.length < 3) {
			return 0;
		}
		int waterContent = 0;
		for (int i = 0; i < heights.length; i++) {
			int maxLeft = 0, maxRight = 0;
			int left = i;
			while (left >= 0) {
				maxLeft = Math.max(maxLeft, heights[left]);
				left--;
			}
			int right = i;
			while (right < heights.length) {
				maxRight = Math.max(maxRight, heights[right]);
				right++;
			}
			waterContent += Math.min(maxRight, maxLeft) - heights[i];
		}
		return waterContent;
	}

//	Optimized Solution
	public static int trap(int[] height) {
		if (height == null || height.length < 3) {
			return 0;
		}

		int left = 0, right = height.length - 1;
		int leftMax = 0, rightMax = 0;
		int water = 0;

		while (left < right) {
			if (height[left] < height[right]) {
				// left side is the small one.
				if (height[left] >= leftMax) {
					leftMax = height[left]; // new wall, no water here
				} else {
					water += leftMax - height[left]; // water level is leftMax
				}
				left++;
			} else {
				// right side is the small side (or equal)
				if (height[right] >= rightMax) {
					rightMax = height[right];
				} else {
					water += rightMax - height[right];
				}
				right--;
			}
		}
		return water;
	}

	public static void main(String[] args) {
//		int[] array = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
		int[] array = { 4, 2, 0, 3, 2, 5 };
		maxVolume(array);
	}

}
