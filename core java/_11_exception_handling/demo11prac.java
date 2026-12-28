package _11_exception_handling;

public class demo11prac {
    public static void main(String[] args) {
        //System.out.println(10 / 0);
        throw new ArithmeticException("/ by zero");
    }
}

/*Exception in thread "main" java.lang.ArithmeticException: / by zero
	at exception_handling.demo11prac.main(demo11prac.java:6)
*/