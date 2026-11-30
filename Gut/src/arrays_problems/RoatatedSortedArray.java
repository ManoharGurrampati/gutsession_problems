package arrays_problems;

public class RoatatedSortedArray {

	public static int search(int[] nums, int target) {
		int index = -1;

		int low = 0, high = nums.length - 1, mid;
		while (low <= high) {
			mid = low + (high - low) / 2;
			if (nums[mid] == target) {
				return mid;
			} else if (nums[low] <= nums[mid]) {
				if ((nums[low] <= target && target < nums[mid])) {
					high = mid - 1;
				} else {
					low = mid + 1;
				}
			} else {
				if (nums[mid] <= target && target <= nums[high]) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}

		}
		return index;
	}

	public static void main(String[] args) {
		int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
		int target = 0;
		int targetIndex = search(nums, target);
		if (targetIndex >= 0) {
			System.out.println("Target : " + target + " is found at : " + targetIndex);
		} else {
			System.out.println("Target : " + target + " is not found !");
		}
	}

}
