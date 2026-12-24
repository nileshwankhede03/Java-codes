import java.util.ArrayList;
import java.util.List;

// जेव्हा Iterator collection वर iterate करत असतो आणि आपण names.remove() वापरून collection मध्ये structural change करतो, तेव्हा Iterator ला हा बदल स्वतःकडून झालेला नसल्याचे कळते.

// म्हणून तो runtime error throw करतो:

// ConcurrentModificationException
public class RemoveDuringForEach {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Amit", "Priya", "Rahul"));

        for (String name : names) {
            if (name.equals("Priya")) {
                names.remove(name); // throws ConcurrentModificationException
            }
        }
    }
}