import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcePreview {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("Could not read data.txt: " + e.getMessage());
        }
    }
}
// finally Block वापरून Resource स्वतः Close करणे ही योग्य पद्धत आहे. परंतु, या
// पद्धतीमध्ये खूप जास्त Code लिहावा लागतो आणि काही चुका होण्याची शक्यता असते.

// उदाहरणार्थ:
// - null Check करायला विसरणे.
// - close() Method स्वतः IOException Throw करू शकते, हे लक्षात न घेणे.
// - एकापेक्षा जास्त Resources वापरताना एखादा Resource Open करण्यात Failure
// आल्यास आधी Open केलेला Resource Close करायला विसरणे.
// या समस्या सोडवण्यासाठी Java 7 मध्ये try-with-resources ही संकल्पना आणली गेली.

// यामध्ये Resource आपोआप Close होतो. त्यासाठी वेगळा finally Block लिहिण्याची
// गरज नसते.

// try-with-resources फक्त अशाच Resources सोबत वापरता येतो जे AutoCloseable
// Interface Implement करतात.