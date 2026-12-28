package _10_string_handling;

public class demo11concat {
    public static void main(String[] args){
        String a = "hello";
        String b = "world";
        String c = a.concat(b);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        String s1 = "abc";
        s1.concat("xyz");
        System.out.println(s1);//abc

        s1 = s1.concat("xyz");
        System.out.println(s1);//abcxyz

    }
}
