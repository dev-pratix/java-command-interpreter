import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException {
        String curr = System.getProperty("user.dir");
    File file = new File(curr);
        System.out.println(file.getAbsolutePath());
        System.out.println(file.getPath());
        System.out.println(file.getCanonicalPath());
    }
}
