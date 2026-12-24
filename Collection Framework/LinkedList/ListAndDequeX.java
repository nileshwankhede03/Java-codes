import java.util.Deque;
import java.util.LinkedList;

/*
1. List चे Index-based Methods:
- get(index) – दिलेल्या Index वरील Element मिळवणे.
- add(index, value) – दिलेल्या Index वर Element Add करणे.
2. Deque चे End-based Methods:
- addFirst() – सुरुवातीला Element Add करणे.
- addLast() – शेवटी Element Add करणे.
- removeFirst() – सुरुवातीचा Element Remove करणे.
- removeLast() – शेवटचा Element Remove करणे.
- peekFirst() – सुरुवातीचा Element पाहणे, पण Remove न करणे.
- peekLast() – शेवटचा Element पाहणे, पण Remove न करणे.
*/
public class ListAndDequeX {
    public static void main(String[] args) {
        Deque<String> deque = new LinkedList<>();

        deque.addFirst("Nilesh");
        deque.addFirst("Priyanshu");
        deque.addFirst("Saad");
        deque.addLast("Sanjana");

        System.out.println(deque); // [Saad, Priyanshu, Nilesh, Sanjana]

        deque.removeLast();
        System.out.println(deque); // Saad, Priyanshu, Nilesh]

        System.out.println(deque.peekFirst()); // saad
        System.out.println(deque.peekLast()); // Nilesh
    }
}