package _14_collection_fram_work._01_list_imp;
import java.util.ArrayList;
import java.util.List;

public class demo4arraylistdeletion {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");
        System.out.println(list);
        list.remove("a");
        System.out.println(list);

        List<String> removalList = new ArrayList<>();
        removalList.add("a");
        removalList.add("b");
        removalList.add("c");


        list.removeAll(removalList);
        System.out.println(list);
        list.add("x");
        list.add("y");
        System.out.println(list);

        List<String> selectedList = new ArrayList<>();
        selectedList.add("d");
        selectedList.add("e");

        list.retainAll(selectedList);
        System.out.println(list);

        list.remove(1);
        System.out.println(list);

        list.clear();
        System.out.println(list);

    }
}