package _14_collection_fram_work._04_map_imp;

import java.util.LinkedHashMap;
import java.util.Map;

public class demo7occurrenceofeachcharacter {
    public static void main(String[] args) {
        String str = "good morning";
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        System.out.println(map);
    }

}
