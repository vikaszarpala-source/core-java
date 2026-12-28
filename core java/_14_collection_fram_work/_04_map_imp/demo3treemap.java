package _14_collection_fram_work._04_map_imp;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class demo3treemap {
    public static void main(String[] args) {
        Map map = new TreeMap();
        //map.put(null, null); //NPE
        //map.put(null, null); //NPE
        //map.put(1, null); //ClassCastException
        map.put("xyz", null);
        map.put("abc", null);
        map.put("abc", null);
        //map.put(2, null);//ClassCastException

        System.out.println(map);

        /*
        TreeMap
        no restriction on values.
        key restrictions :
            - unique keys,
            - null not even once otherwise NullPointerException
            - sorting order
            - homogeneous keys only
            - sorting can be specified using Comparable, Comparator

        * */
        //output : {abc=null, xyz=null}
    }

}
