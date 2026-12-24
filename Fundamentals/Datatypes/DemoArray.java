
// Java मध्ये array नेहमी reference type असतो. म्हणजे array variable मध्ये actual values नसतात. त्यामध्ये फक्त heap मध्ये असलेल्या array object चा reference (address) असतो.

// int[] numbers = new int[3];

// What happens internally?

// new int[3] → Creates an array object on the heap.
// numbers → A reference variable stored on the stack.
// numbers stores the address of that array object.

// Stack                         Heap
// ------                        ------------------------
// numbers --------------------> [0] [0] [0]

// Notice:

// The elements (0, 0, 0) are primitive int values.
// But the array itself is an object stored on the heap.
// Therefore, int[] is a reference type.

// Here:

// numbers is not the array itself.
// It only points to the array object.

// Stack                         Heap
// ------                        ------------------
// s --------------------------> Student Object

// interface देखील reference type आहे, पण त्याचा object थेट तयार करता येत नाही, कारण interface हा फक्त blueprint/contract असतो.

// Interface म्हणजे contract (नियम). जो class हा interface implement करेल, त्याला sound() method द्यावीच लागेल.

public class DemoArray {
    public static void main(String[] args) {
        int[] numbers = new int[3];
        System.out.println("ADDRESS OF ARRAY IS : " + numbers);

        int[] nums = { 10, 20, 30, 40 }; // nums is a reference to a heap-allocated array
        int[] alias = nums; // alias points to the SAME array
        alias[0] = 999;
        System.out.println(nums[0]); // 999, since nums and alias share one array
    }
}
