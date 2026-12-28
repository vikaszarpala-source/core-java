package _08_array;

public class demo4linersearch {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50, 99, 60, 58, 33};
        int key = 99;
        boolean found = false;
        for (int index = 0; index < array.length; index++) {
            if (array[index] == key) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "found" : "not found");
    }
}

