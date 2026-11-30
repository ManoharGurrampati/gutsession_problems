package strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {

	public static void main(String[] args) {
		String[] words = { "eat", "ate", "tea", "ant", "tan", "bat" };

		List<List<String>> list = findGroupAnagrams(words);
		System.out.println(list);

	}

	public static List<List<String>> findGroupAnagrams(String[] words) {
		HashMap<String, List<String>> map = new HashMap<String, List<String>>();

//		Time Complexity : O(n) we need to traverse the string[] to make all anagrams into a group. 
//		And we also use Arrays.sort() -> O(k log k) -> O(n . k log k)
//		Space complexity : O(n) in the worst case if there are no anagrams, 
//		then we need to create 3 list for different signature words with O(k) -> O(n.k).
		for (int i = 0; i < words.length; i++) {
			char[] arr = words[i].toCharArray();
			Arrays.sort(arr);
			String keyWord = new String(arr);
			if (map.containsKey(keyWord)) {
				map.get(keyWord).add(words[i]);
			} else {
				List<String> list = new ArrayList<String>();
				list.add(words[i]);
				map.put(keyWord, list);
			}
		}
		return new ArrayList<>(map.values());
	}
}