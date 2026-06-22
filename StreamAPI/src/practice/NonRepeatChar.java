package practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatChar {

	public static void main(String[] args) {
		
		String str="ravrvinantthishdjdjsslklk";
		System.out.println(findFirstNonRepChar(str));

	}

	public static char findFirstNonRepChar(String str) {
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		char[] chars = str.toCharArray();

		for (char ch : chars) {
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}
		}

		for (Map.Entry<Character, Integer> m : map.entrySet()) {
			if (m.getValue() == 1) {
				return m.getKey();
			}
		}
		return '0';

	}

}
