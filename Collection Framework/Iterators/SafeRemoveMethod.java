import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SafeRemoveMethod {
    public static void main(String[] args) {
        List<Integer> scores = new ArrayList<>(List.of(72, 45, 95, 30, 88));
        Iterator<Integer> it = scores.iterator();

        while (it.hasNext()) {
            int score = it.next();
            if (score < 50) {
                it.remove(); // safe, removes the element next() just returned
            }
        }

        System.out.println(scores); // [72, 95, 88]

        /*
         * Important: removeIf() Method
         * मागील Enhanced for-each topic मध्ये आपण removeIf() method हा alternative
         * म्हणून पाहिला होता.
         * 
         * removeIf() ही method internally Iterator च्या remove() सारखाच removal pattern
         * वापरते.
         * 
         * म्हणजेच, आपल्याला manually while loop आणि Iterator लिहिण्याची गरज नाही.
         * Collection स्वतः आपल्यासाठी ही प्रक्रिया करते.
         */

        scores.removeIf(score -> score < 50);
        System.out.println(scores);

    }
}
