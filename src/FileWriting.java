import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {
    static void main() {
         File f= new File("C:\\Users\\User\\OneDrive\\Desktop\\text.txt");
        try {
            f.createNewFile();
            FileWriter fw=new FileWriter("text.txt");
            fw.write("this is my first file created using java!");
            fw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
