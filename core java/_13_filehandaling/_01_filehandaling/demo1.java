package _13_filehandaling._01_filehandaling;


import java.io.File;
import java.io.IOException;

public class demo1 {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        System.out.println("is file created : " + file.createNewFile());
    }

}