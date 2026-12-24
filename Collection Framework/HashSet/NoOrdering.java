/*
HashSet Insertion Order Maintain करत नाही.
Iteration Order हा Internal Hash Table च्या रचनेवर अवलंबून असतो.
Resize आणि Rehashing मुळे Iteration Order बदलू शकतो.
प्रत्येक Element Iteration मध्ये एकदाच Visit होतो.
Program च्या Correctness साठी HashSet च्या Iteration Order वर कधीही अवलंबून राहू नये.
*/

import java.util.HashSet;
import java.util.Set;

public class NoOrdering {
    public static void main(String[] args) {

        Set<String> names = new HashSet<>();
        names.add("Zoe");
        names.add("Ann");
        names.add("Max");

        System.out.println(names); // [Ann, Zoe, Max]
        // Output order is unspecified and can differ across runs and JVMs,
        // commonly something like [Max, Zoe, Ann] rather than insertion order.
    }
}
