package _14_collection_fram_work._03_queue_imp;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class demo3priorityqueueimpl {
    public static void main(String[] args) {
        Comparator<String> priortySettetUsingComparator = (s1, s2) -> s1.length() - s2.length();
        Queue<String> queue = new PriorityQueue<>(priortySettetUsingComparator);
        //insertion : add, offer
        queue.add("prem");
        queue.add("vikas");
        queue.add("ankit");
        queue.add("sayali");
        queue.add("omkar");
        queue.add("pradnya");

        //deletion
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());

        /*
        prem
        vikas
        omkar
        ankit
        sayali
        pradnya
*/
    }

}
