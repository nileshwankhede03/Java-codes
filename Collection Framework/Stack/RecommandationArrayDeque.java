/*
Java JDK च्या Official Documentation नुसार, नवीन Code मध्ये Stack सारखे Behavior मिळवण्यासाठी Deque Interface वापरण्याची शिफारस केली जाते. विशेषतः त्याची ArrayDeque Implementation वापरणे योग्य आहे.
Deque (Double Ended Queue) हा Interface आहे. याबद्दल आपण या Module मध्ये पुढे शिकणार आहोत.

Deque मध्ये Stack प्रमाणेच push() आणि pop() Methods उपलब्ध आहेत.
*push() ही addFirst() ची दुसरी पद्धत (Alias) आहे.
*pop() ही removeFirst() ची दुसरी पद्धत (Alias) आहे.
म्हणजेच Stack प्रमाणेच आपण push() आणि pop() वापरून LIFO पद्धतीने काम करू शकतो.
*/

import java.util.ArrayDeque;
import java.util.Deque;

public class RecommandationArrayDeque {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>(); // not sync methods

        stack.push(10);
        stack.push(20);

        System.out.println(stack.peek()); // 20
        System.out.println(stack.pop()); // 20
        System.out.println(stack.pop()); // 10
    }
}
