package readoperation;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class demo1{
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Work\\ISJ022\\core-java\\src\\_12_multithreading\\Demo8.java");
        FileInputStream fis = new FileInputStream(file);
        int value = fis.read();
        while (value != -1) {
            System.out.print((char) value);
            value = fis.read();
        }
        fis.close();
    }
}