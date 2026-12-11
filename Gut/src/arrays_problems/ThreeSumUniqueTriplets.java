package arrays_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSumUniqueTriplets {
	
	public static List<List<Integer>> threeSum(int[] nums) {
	    List<List<Integer>> result = new ArrayList<>();
	    if (nums == null || nums.length < 3) {
	        return result;
	    }
	    Arrays.sort(nums);     // sorting makes two pointers and duplicate-skipping possible
	    
	    for (int i = 0; i < nums.length - 2; i++) {
	    	
	        if (nums[i] > 0) {
	            break;                              // sorted: all remaining numbers are positive, sum can't be 0
	        }
	        if (i > 0 && nums[i] == nums[i - 1]) {
	            continue;                           // skip duplicate fixed number
	        }
	        
	        int left = i + 1, right = nums.length - 1;
	        while (left < right) {
	            int sum = nums[i] + nums[left] + nums[right];
	            if (sum < 0) {
	                left++;
	            } else if (sum > 0) {
	                right--;
	            } else {
	                result.add(Arrays.asList(nums[i], nums[left], nums[right]));
	                left++;
	                right--;
	                while (left < right && nums[left] == nums[left - 1]) {
	                    left++;                     // skip duplicate left values
	                }
	                while (left < right && nums[right] == nums[right + 1]) {
	                    right--;                    // skip duplicate right values
	                } } } }
	    return result;
	}

	public static void main(String[] args) {


	}

}
