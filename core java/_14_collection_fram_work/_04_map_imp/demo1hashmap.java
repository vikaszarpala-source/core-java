package _14_collection_fram_work._04_map_imp;

import java.util.HashMap;
import java.util.Map;

public class demo1hashmap {
    public static void main(String[] args) {
        Map map = new HashMap();
        map.put(null, null);
        map.put(null, null);
        map.put(1, null);
        map.put(2, null);
        map.put("abc", null);
        map.put("abc", null);
        map.put(2, null);

        System.out.println(map);

        /*
        HashMap
        no restriction on values.
        key restrictions :
            - unique keys,
            - null only once,
            - no insertion,
            - no sorting order
            - homogeneous as well as heterogeneous keys

        * */

    }
}
