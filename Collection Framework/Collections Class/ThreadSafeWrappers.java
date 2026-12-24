
/*
Key Takeaways
- ArrayList, HashMap, HashSet हे स्वतःहून Thread-Safe नाहीत.
- synchronizedList() प्रत्येक individual method call synchronize करते.
- add(), get(), remove() यांसारखे individual calls सुरक्षित होतात.
- for-each किंवा Iterator वापरताना पूर्ण iteration synchronized block मध्ये ठेवणे आवश्यक आहे.
- सर्व संबंधित Threads ने एकच lock वापरणे आवश्यक आहे.
एका वाक्यात लक्षात ठेवा:

unmodifiableList() List मध्ये बदल करण्यापासून रोखते, तर synchronizedList() अनेक Threads कडून होणारे concurrent access नियंत्रित करते.
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ThreadSafeWrappers {
    public static void main(String[] args) {
        List<String> syncedList = Collections.synchronizedList(new ArrayList<>());

        syncedList.add("task-1");
        syncedList.add("task-2");

        // iteration still needs a manual synchronized block, individual calls alone are
        // not enough
        synchronized (syncedList) {
            for (String task : syncedList) {
                System.out.println(task);
            }
        }
    }
}
