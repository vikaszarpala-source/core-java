package _11_exception_handling;

public class demo7prac {
    public static void main(String[] args) {
        System.out.println(generateOtp());
    }

    private static int generateOtp() {
        try {
            return 1;
        } catch (Exception e) {
            return 2;
        } finally {
            return 3;
        }

    }
}