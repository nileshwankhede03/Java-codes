import java.util.LinkedHashSet;
import java.util.Set;

// लक्षात ठेवा: LinkedHashSet मध्ये Duplicate Element Add केल्याने तो पुन्हा शेवटी जात नाही. त्याची Original Insertion Position कायम राहते.
public class IterationOrder {
    public static void main(String[] args) {
        Set<String> names = new LinkedHashSet<>();
        names.add("Zoe");
        names.add("Ann");
        names.add("Max");
        names.add("Zoe"); // already present, position unchanged

        System.out.println(names); // [Zoe, Ann, Max], every time, on every run
    }
}
