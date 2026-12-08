package strings;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfCharacter {

	public static void main(String[] args) {
		findFrequencyCount("banana");
		optimizedSol("banana");
	}

//	Time complexity : O(n^2)
//	space complxity : O(n)
	public static void findFrequencyCount(String str) {
//		Handling Edge cases
		if (str == null) {
			System.out.println("No string Found");
			return;
		}

		boolean[] bool = new boolean[str.length()];
		int count;
		for (int i = 0; i < str.length(); i++) {
			count = 0;
			if (!bool[i]) {
				for (int j = i; j < str.length(); j++) {
					if (str.charAt(i) == str.charAt(j)) {
						count++;
						bool[j] = true;
					}
				}
				System.out.println(str.charAt(i) + " : " + count);
			}
		}
	}

//	Time complexity : O(n)
	public static void optimizedSol(String str) {
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			map.put(c, map.getOrDefault(c, 0) + 1);
		}
		System.out.println(map);
	}

}
