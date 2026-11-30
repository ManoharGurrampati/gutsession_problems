package arrays_problems;

import java.util.HashMap;
import java.util.Map;

public class MajorElement {

	public static void main(String[] args) {
		int[] array = { 2, 2, 1, 1, 1, 2, 2 };

		Integer num = findMajorElement(array);
		if (num != null) {
			System.out.println("Major Element is : " + num);
		} else {
			System.out.println("No major element found!");
		}

	}

	public static Integer findMajorElement(int[] array) {
		Integer num = null;
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < array.length; i++) {
			map.put(array[i], map.getOrDefault(array[i], 0) + 1);
			if (map.get(array[i]) > (array.length / 2)) {
				return array[i];
			}
		}
		return num;
	}
}
