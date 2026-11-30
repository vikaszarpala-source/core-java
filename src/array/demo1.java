package array;

import java.awt.desktop.SystemSleepEvent;

public class demo1 {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        //array is a reference variable
        //length is an instance variable which is created inside an array abject

        System.out.println(array.length);

        System.out.println(array);

        int[] array1 = new int[5];
        System.out.println(array1.length); //5
    }
}
