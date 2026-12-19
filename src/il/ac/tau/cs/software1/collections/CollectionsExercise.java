package il.ac.tau.cs.software1.collections;

import java.util.*;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> s_map = new HashMap<>();
		for(Map<Character, Set<String>> map : mapsList){
			for (Character c : map.keySet()){
				if (!s_map.containsKey(c))
					s_map.put(c, new HashMap<>());
				Map<String, Integer> c_map = s_map.get(c);
				Set<String> s_set = map.get(c);
				for (String s: s_set) {
					if(!c_map.containsKey(s)) c_map.put(s, 1);
					else c_map.put(s, c_map.get(s)+1);
				}
			}

		}
		Map<Character, Integer> f_map = new HashMap<>();
		for (Character c : s_map.keySet()){
			Map<String, Integer> c_map = s_map.get(c);
			Collection<Integer> values = c_map.values();
			int max = values.stream().max((a,b) -> a.compareTo(b)).orElse(0);
			f_map.put(c, max);
		}


		return f_map;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		WeirdComparator<Integer> comp = new WeirdComparator<>(p);
		List<Integer> sorted = lst.stream().sorted(comp).toList();
		return sorted;
	}

}
