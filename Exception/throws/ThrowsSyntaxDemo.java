
// "माझ्या कामात IOException येऊ शकतो. मी तो इथे handle करणार नाही. जो मला call करेल, त्याने हा error handle करावा."
// आता तिला call करणाऱ्या method ने तो error handle करावा लागेल.

import java.io.FileReader;
import java.io.IOException;

public class ThrowsSyntaxDemo {
    static void loadFile(String path) throws IOException {
        java.io.FileReader reader = new FileReader(path);
        reader.read();
        reader.close();
    }

    public static void main(String[] args) {
        try {
            loadFile("abc.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
