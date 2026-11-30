package strings;

import java.util.HashMap;

public class IsAnagram {

	public static boolean isAnagram(String str1, String str2) {
		if (str1 == null || str2 == null || (str1.length() != str2.length())) {
			return false;
		}

		HashMap<Character, Integer> map = new HashMap<>();

		char letter;

		for (int i = 0; i < str1.length(); i++) {
			letter = str1.charAt(i);
			map.put(letter, map.getOrDefault(letter, 0) + 1);
		}

		for (int i = 0; i < str2.length(); i++) {
			letter = str2.charAt(i);
			if (!map.containsKey(letter) || map.get(letter) == 0) {
				return false;
			} else {
				map.put(letter, map.get(letter) - 1);
			}
		}

		return true;
	}

	public static boolean findAnagram(String word1, String word2) {
		boolean status = true;

		int[] array = new int[26];

		word1 = word1.toLowerCase();
		word2 = word2.toLowerCase();

		for (int i = 0; i < word1.length(); i++) {
			char letter = word1.charAt(i);
			int index = letter - 'a';
			array[index]++;
		}

		for (int i = 0; i < word2.length(); i++) {
			char letter = word2.charAt(i);
			int index = letter - 'a';
			array[index]--;
		}

		for (int i = 0; i < array.length; i++) {
			if (array[i] != 0) {
				status = false;
				break;
			}
		}

		return status;
	}

	public static void main(String[] args) {
		boolean status = isAnagram("m", "mm");
//		boolean status = findAnagram("ate", "tea");
		System.out.println(status);
		if (status) {
			System.out.println("Both Strings are Anagrams !");
		} else {
			System.out.println("Both Strings are not Anagrams !");
		}
	}
}
