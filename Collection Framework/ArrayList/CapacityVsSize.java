import java.util.*;
import java.lang.reflect.Field;

/*
Situation	                                            Preferred
सुरुवातीलाच capacity माहिती आहे	                                Constructor
ArrayList आधीच तयार आहे आणि नंतर capacity वाढवायची आहे	       ensureCapacity()
Capacity माहिती नाही	                                    Normal constructor

जेव्हा Internal Array मधील जागा संपते, तेव्हा ArrayList नवीन मोठा Array तयार करते. OpenJDK च्या सामान्य Implementation मध्ये Capacity साधारणपणे 1.5 पट वाढवली जाते आणि जुने सर्व Elements नवीन Array मध्ये Copy केले जातात
*/
public class CapacityVsSize {

    // for learning purpose from stackoverflow
    static int getCapacity(ArrayList<?> list) throws Exception {
        Field dataField = ArrayList.class.getDeclaredField("elementData");
        dataField.setAccessible(true);
        return ((Object[]) dataField.get(list)).length;
    }

    public static void main(String[] args) throws Exception {
        ArrayList<String> names = new ArrayList<>();

        System.out.println("Size before adding: " + names.size()); // 0
        System.out.println("Capacity before adding: " + getCapacity(names)); // 0

        names.add("Nilesh");

        System.out.println("Size after adding: " + names.size()); // 1
        System.out.println("Capacity after adding: " + getCapacity(names)); // 10

        // Constructor वापरून सुरुवातीलाच Capacity ठरवणे
        ArrayList<String> big = new ArrayList<>(1000);

        System.out.println("using constructor size decides : " + getCapacity(big)); // using constructor size decides :
                                                                                    // 1000

        // trimToSize() Method
        ArrayList<String> tight = new ArrayList<>();
        tight.add("Nilesh");

        tight.trimToSize();

        System.out.println("after using trimToSize() method : " + getCapacity(tight)); // after using trimToSize()
                                                                                       // method : 1

        // ensureCapacity(int val1)
        ArrayList<String> capacity = new ArrayList<>();
        System.out.println(getCapacity(capacity)); // 0

        capacity.ensureCapacity(500);
        System.out.println(getCapacity(capacity)); // 500
    }
}
/*
 * javac CapacityVsSize.java
 * java --add-opens java.base/java.util=ALL-UNNAMED CapacityVsSize
 * 
 * Size before adding: 0
 * Capacity before adding: 0
 * Size after adding: 1
 * Capacity after adding: 10
 */