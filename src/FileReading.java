import java.io.*;
import java.util.Scanner;

public class FileReading {
    static void main(String[] args)throws FileNotFoundException {
        try {
            File t = new File("C:\\Users\\User\\OneDrive\\Desktop\\Dataset.csv");
            Scanner sc = new Scanner(t);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch(FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}
