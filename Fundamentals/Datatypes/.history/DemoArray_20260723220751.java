
// Java मध्ये array नेहमी reference type असतो. म्हणजे array variable मध्ये actual values नसतात. त्यामध्ये फक्त heap मध्ये असलेल्या array object चा reference (address) असतो.

// int[] numbers = new int[3];

// What happens internally?

// new int[3] → Creates an array object on the heap.
// numbers → A reference variable stored on the stack.
// numbers stores the address of that array object.

// Stack                         Heap
// ------                        ------------------------
// numbers --------------------> [0] [0] [0]

// Here:

// numbers is not the array itself.
// It only points to the array object.

public class DemoArray {
    public static void main(String[] args) {
        
    }
}
