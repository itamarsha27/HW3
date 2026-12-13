package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String,Integer>> tally = new HashMap<>();
		for(Map<Character, Set<String>> dict : mapsList){
			for(Character c : dict.keySet()){
				tally.putIfAbsent(c, new HashMap<>());
				for(String s: dict.get(c)){
					Map<String, Integer> counts = tally.get(c);
					counts.put(s,counts.getOrDefault(s, 0)+1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c: tally.keySet()){
			int max = 0;
			for (int value : tally.get(c).values()){
				if (value > max) {
					max = value;
				}
			}
			result.put(c,max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> woLst = new ArrayList<>(lst);
		Collections.sort(woLst, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b){
				double x = Math.cos(a%p);
				double y = Math.cos(b%p);
				return Double.compare(x,y);
			}
		});
		return woLst;
	}
}
