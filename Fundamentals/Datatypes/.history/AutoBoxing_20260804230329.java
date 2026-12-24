
// Autoboxing & Unboxing Collections (ArrayList, HashMap)
// Sabse pehle Wrapper Class kya hota hai?

// Har primitive ka ek Wrapper Class hota hai.

// Primitive	  Wrapper Class

// int	            Integer
// double	        Double
// char	            Character
// boolean	        Boolean

// Example int age = 22; (Primitive)
// Integer age = 22; (Wrapper Object) 

// Java automatically converts between a primitive and its corresponding wrapper class object...

// Java automatically
// int
// ↓
// Integer

// or

// Integer
// ↓
// int
// Tumhe manually nahi karna padta.
// Converting a primitive to its wrapper object automatically is called autoboxing.

// Primitive → Wrapper Object

// Automatic

// Isko bolte hain

// Autoboxing

// Example
// int x = 10;
// Integer y = x;

// Tumne nahi likha new Integer(10); Fir bhi Java ne khud Integer object bana diya.
// memory

// Stack
// x = 10
// y ------------+
//               |
//               ▼

// Heap

// Integer Object

// 10

// Converting back is unboxing.

// Hinglish

// Wrapper Object
// ↓
// Primitive
// Automatic
// Isko bolte hain
// Unboxing

// Example
// Integer x = 20;
// int y = x;

// Stack

// y = 20

// x ------------+

//               |

//               ▼

// Heap

// Integer Object

// 20

import java.util.ArrayList;

public class AutoBoxing {
    public static void main(String[] args) {
        // AutoBoxing
        // int age = 23;
        // internally new Integer(age) asa asen

        Integer x = 24;
        int age = x; // obj to primitive Unboxing

        System.out.println(age);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10); // Autoboxing : integer 5 becomes Integer Object
        // list.add(Integer.valueOf(10)); internally java Int ko Integer Object me
        // convert kr deta hai.

        // System.out.println(numbers);
        // int first = numbers.get(0); // unboxing: Integer object becomes an int
        // System.out.println(first);

        // Every autoboxing operation creates a wrapper object on the heap. Inside a
        // performance-sensitive loop running millions of times, this can create
        // significant unnecessary object allocation. Prefer primitive arrays or
        // primitive-specialized collections when performance genuinely matters.

        // int val = 23; autoboxing
        // Internally new Integer(23);

        String[] rawValues = { "10", "25", "7" };
        int total = 0;

        for (int i = 0; i < rawValues.length; i++) {
            int num = Integer.parseInt(rawValues[i]); // String to int, each iteration
            total += num;
        }

        String message = "Total is : " + String.valueOf(total); // int to String

        System.out.println(message);
    }
}
