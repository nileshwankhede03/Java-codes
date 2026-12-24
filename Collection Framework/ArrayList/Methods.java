
/*
Method	                  काय कार्य करते?	                                                        Time Complexity
add(value)	        शेवटी नवीन Element Add करते.	                                                Amortized O(1)
get(index)	        दिलेल्या Index वरील Element मिळवते.	                                                O(1)
remove(index)	    दिलेल्या Index वरील Element Remove करते आणि पुढील Elements डावीकडे Shift करते.	        O(n)
ensureCapacity(int)	Internal Array ची Capacity आधीच वाढवते.	                                        परिस्थितीनुसार
trimToSize()	    Internal Array ची Capacity सध्याच्या Size इतकी कमी करते.	                         O(n) पर्यंत
*/

import java.util.*;

public class Methods {
    public static void main(String[] args) {
        ArrayList<String> visited = new ArrayList<>();
        visited.ensureCapacity(500); // 500 Pages साठी Capacity तयार करा

        visited.add("home");
        visited.add("cart");

        System.out.println(visited.contains("cart")); // true
        System.out.println(visited.size()); // 2
    }
}
