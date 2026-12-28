package _08_array;

public class demo7reverseprint {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        //50,40,30,20, 10
        for (int index = array.length - 1; index >= 0; index--) {
            System.out.print(array[index] + ", ");
        }
    }}


