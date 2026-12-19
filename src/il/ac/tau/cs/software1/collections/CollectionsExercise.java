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

	public static void main(String[] args){
		// List<Map<Character, Set<String>>> lst = new ArrayList<Map<Character,Set<String>>>() ;
		// HashMap<Character, Set<String>> map1 = 	new HashMap<Character, Set<String>>() ;
		// Set<String> s11 = new HashSet<String>(Set.of("1", "2", "3"));
		// map1.put('a', s11);
		// Set<String> s12 = new HashSet<String>(Set.of("5", "4", "3"));
		// map1.put('b', s12);
		// Set<String> s13 = new HashSet<String>(Set.of("5", "6", "7"));
		// map1.put('c', s13);
		// HashMap<Character, Set<String>> map2 = 	new HashMap<Character, Set<String>>() ;
		// Set<String> s21 = new HashSet<String>(Set.of("1", "5"));
		// map2.put('a', s21);
		// Set<String> s22 = new HashSet<String>(Set.of("5", "6", "7"));
		// map2.put('b', s22);
		// Set<String> s23 = new HashSet<String>(Set.of("8", "6", "9"));
		// map2.put('c', s23);
		// HashMap<Character, Set<String>> map3 = 	new HashMap<Character, Set<String>>() ;
		// Set<String> s31 = new HashSet<String>(Set.of("1", "2", "4"));
		// map3.put('a', s31);
		// Set<String> s32 = new HashSet<String>(Set.of("5", "3", "7"));
		// map3.put('b', s32);
		// Set<String> s33 = new HashSet<String>(Set.of("8" ));
		// map3.put('c', s33);
		// lst.add(map1);
		// lst.add(map2);
		// lst.add(map3);
		// Map<Character, Integer> map = processDicts(lst);
		// System.out.println(map);

		List<Integer> lst = List.of(1,2,3,10,14);
		List<Integer> weirdsort = weirdSort(lst, 7);
		System.out.println(weirdsort);


	}

}
