package strings;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicates_InsertionOrder {

	public static void main(String[] args) {
		System.out.println(removeDuplicates("programming"));
		optimizedSol("programming");
	}

// Time complexity : O(n^2).
	public static String removeDuplicates(String str) {
		if (str == null || str.length() < 1) {
			return null;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < str.length(); i++) {
			boolean isduplicate = false;
			for (int j = 0; j < i; j++) {
				if (str.charAt(i) == str.charAt(j)) {
					isduplicate = true;
					break;
				}
			}
			if (!isduplicate) {
				sb.append(str.charAt(i));
			}
		}
		return sb.toString();
	}

	public static void optimizedSol(String str) {

		if (str == null) {
			System.out.println("no string found");
			return;
		}

		HashSet<Character> hashset = new LinkedHashSet<>();

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (!hashset.contains(c)) {
				hashset.add(c);
			}
		}
		String str1 = hashset.toString();
		System.out.println(str1);
	}

}
