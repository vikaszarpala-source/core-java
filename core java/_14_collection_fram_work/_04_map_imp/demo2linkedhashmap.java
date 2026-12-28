package _14_collection_fram_work._04_map_imp;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class demo2linkedhashmap {
    public static void main(String[] args) {
        Map map = new LinkedHashMap();
        map.put(null, null);
        map.put(null, null);
        map.put(1, null);
        map.put(2, null);
        map.put("abc", null);
        map.put("abc", null);
        map.put(2, null);

        System.out.println(map);

        /*
        LinkedHashMap
        no restriction on values.
        key restrictions :
            - unique keys,
            - null only once,
            - insertion order : {null=null, 1=null, 2=null, abc=null}
            - no sorting order
            - homogeneous as well as heterogeneous keys

        * */

    }

}
