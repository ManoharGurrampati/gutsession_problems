package collections;

import java.util.HashMap;
import java.util.Map;

public class CustomerIDsCount {

	public static Map<Integer, Integer> countIds(int[] arrays) {
		Map<Integer, Integer> map = new HashMap<>();
		for (int num : arrays) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}
		return map;
	}

	public static void main(String[] args) {
		int[] array = { 1, 1, 1, 3, 3, 5 };
		Map<Integer, Integer> map = countIds(array);
		System.out.println(map);
	}

}
