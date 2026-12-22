package collection_fram_work;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class demo6arraylistsearch {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        System.out.println(list);
        System.out.println("size = " + list.size());
        System.out.println("isEmpty = " + list.isEmpty());
        System.out.println("contains = " + list.contains(11));
        System.out.println("containsAll = " + list.containsAll(List.of(1, 2, 3, 4, 5)));

    }
}