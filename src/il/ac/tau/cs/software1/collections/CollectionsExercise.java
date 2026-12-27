package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> auxmap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()) {
				if (!auxmap.containsKey(c)) {
					auxmap.put(c, new HashMap<>());
				}
				Map<String, Integer> innerMap = auxmap.get(c);
				for (String s : map.get(c)) {
					innerMap.put(s, innerMap.getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> wantedMap = new HashMap<>();
		for (Character c : auxmap.keySet()) {
			int max = 0;
			for (int count : auxmap.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			wantedMap.put(c, max);
		}
		return wantedMap;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, (a, b) -> {
			double modA = Math.cos(a % p);
			double modB = Math.cos(b % p);
			return Double.compare(modA, modB);
		});
		return sorted;
	}
}
