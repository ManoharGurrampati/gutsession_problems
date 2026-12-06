package arrays_problems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//   Given a string s, find the length of the longest substring in which every character is unique (no character repeats). 
//   A substring is contiguous, so "pwke" is not a substring of "pwwkew".
public class SlidingWindow_VarLen_pblm2 {

//	HashSet -> Time complexity : O(n).
	public static int findLongestSubString(String str) {

		if (str == null || str.length() <= 0) {
			return 0;
		}

		int right = 0, left = 0, max = 0;
		Set<Character> set = new HashSet<Character>();
		for (right = 0; right < str.length(); right++) {
			while (set.contains(str.charAt(right))) {
				set.remove(str.charAt(left++));
			}
			set.add(str.charAt(right));
			max = Math.max(max, (right - left + 1));
		}
		return max;
	}

//	HashMap -> Time complexity : O(n); space complexity : O(min(n,k)) -> map grows with size of unique characters.
	public static int findLongestSubString2(String str) {
		if (str == null) {
			return 0;
		}
		int left = 0, max = 0;
		Map<Character, Integer> map = new HashMap<>(max);
		for (int right = 0; right < str.length(); right++) {
			if (map.containsKey(str.charAt(right))) {
				left = Math.max(left, map.get(str.charAt(right)) + 1);
			}
			map.put(str.charAt(right), right);
			max = Math.max(max, right - left + 1);
		}
		return max;
	}

	public static void main(String[] args) {
		String str = "abba";

		int len = findLongestSubString(str);

		System.out.println(len);

		int len1 = findLongestSubString2(str);

		System.out.println(len1);

	}

}
