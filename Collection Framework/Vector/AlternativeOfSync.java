/*
Collection	                                   कधी वापरावे?
ArrayList	                            सामान्य Single-threaded Code
Vector	                                जुना Legacy Code
Collections.synchronizedList()	        सामान्य List ला Synchronized Access द्यायचा असल्यास
CopyOnWriteArrayList	                अनेक Reads आणि कमी Writes असतील तेव्हा

लक्षात ठेवण्याचा सोपा नियम:
- सामान्य List → ArrayList
- Thread-safe Wrapper → Collections.synchronizedList()
- अनेक Reads + कमी Writes → CopyOnWriteArrayList
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AlternativeOfSync {
    public static void main(String[] args) {
        // Option 1: wrap a plain ArrayList only when thread safety is actually needed.
        List<String> synced = Collections.synchronizedList(new ArrayList<>());

        // Option 2: built for concurrency, optimized for many reads and rare writes.
        List<String> concurrentReads = new CopyOnWriteArrayList<>();
    }
}