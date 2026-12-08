package strings;

import java.util.ArrayList;
import java.util.List;

public class OccurenceOfPattern {

//	Using in-built methods. -> Time Complexity : O(n) 
	public static void findPatternOccurence(String word, String pattern) {
		int k = pattern.length(), n = word.length();
		for (int i = 0; i <= n - k; i++) {
			if (pattern.equals(word.substring(i, k + i))) {
				System.out.print(i + " ");
			}
		}
	}

//	Navie Approach -> Time Complexity : O(n X k)  and 
	public static List<Integer> findPatternOccurence2(String word, String pattern) {
		List<Integer> list = new ArrayList<>();

		int patternLen = pattern.length(), wordLen = word.length();

		for (int i = 0; i < wordLen - patternLen + 1; i++) {
			int left = 0;
			boolean isSubStringFound = true;
			for (int j = i; j < patternLen + i; j++) {
				if (pattern.charAt(left++) != word.charAt(j)) {
					isSubStringFound = false;
					break;
				}
			}
			if (isSubStringFound) {
				list.add(i);
			}
		}

		return list;
	}

	public static void main(String[] args) {
		String word = "AABAACAADAABAABA";
		String pattern = "AABA";
//		findPatternOccurence(word, pattern);
		System.out.println(findPatternOccurence2(word, pattern));
	}

}
