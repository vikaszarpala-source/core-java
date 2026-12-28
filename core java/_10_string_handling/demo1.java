package _10_string_handling;

public class demo1 {
    public static void main(String[] args){
        // good morining
       char[] array = {'g', 'o', 'o', 'd', ' ', 'm', 'o', 'r', 'n', 'i', 'n', 'g'};

//        char[] array = {'g', 'o', 'o', 'd', ' ', 'm', 'o', 'r', 'n', 'i', 'n', 'g'};

        //new way to create an object
        String s1 = new String("abc");

        //literal way to create an object.

        String s2 = "abc";




        System.out.println(new String(array));
        System.out.println(s1);
        System.out.println(s2);
    }
}


//
//    public static void main(String[] args) {
//        //good morning
//        char[] array = {'g', 'o', 'o', 'd', ' ', 'm', 'o', 'r', 'n', 'i', 'n', 'g'};
//
//        //new way to create object
//        String s1 = new String("abc");
//
//        //literal way to create an object
//        String s2 = "abc";
//
//        System.out.println(array);
//        System.out.println(s1);
//        System.out.println(s2);
//    }
//}