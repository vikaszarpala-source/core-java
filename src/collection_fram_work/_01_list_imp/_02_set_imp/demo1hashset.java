package collection_fram_work._01_list_imp._02_set_imp;

import java.util.HashSet;
import java.util.Set;

public class demo1hashset {
    public static void main(String[] args) {
        //HashSet : unique, same or diff, no insertion order, equals and hashcode, hashmap
        Set set = new HashSet();
        set.add("a");
        set.add("b");
        set.add("c");
        set.add("c");
        set.add(null);
        set.add(null);
        set.add(1);
        set.add(1);
        System.out.println(set);
    }

}
