package _14_collection_fram_work._03_queue_imp;

import java.util.PriorityQueue;
import java.util.Queue;

public class demo2priorityqueueimpl {
    public static void main(String[] args) {
        Queue<String> queue = new PriorityQueue<>();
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
        System.out.println(queue.poll());//null
//        System.out.println(queue.remove());//NuSuchElementException

        //inspection
        System.out.println("who's next " + queue.peek());//null
        System.out.println("who's next " + queue.element());//NuSuchElementException

        /*
            ankit
            omkar
            pradnya
            prem
            sayali
            vikas
*/
    }

}
