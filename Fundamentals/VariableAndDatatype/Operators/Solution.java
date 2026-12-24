
// // package Operators;
// import java.util.*;

// class Solution {
//     public static List<String> fizzBuzz(int n) {
//         List<String> list = new ArrayList<>();

//         for (int i = 1; i <= n; i++) {
//             if (i % 3 == 0 && i % 5 == 0) {
//                 list.add("FizzBuzz");
//             } else if (i % 3 == 0) {
//                 list.add("Fizz");
//             } else if (i % 5 == 0) {
//                 list.add("Buzz");
//             } else {
//                 list.add(String.valueOf(i));
//             }
//         }

//         return list;
//     }

//     public static void main(String[] args) {
//         List<String> list = fizzBuzz(3);

//         System.out.println(list);
//     }
// }

class Solution {
    public static boolean squareIsWhite(String coordinates) {
        char c = coordinates.charAt(0); // a
        int num = Integer.parseInt(coordinates.substring(1));

        boolean flag = false;
        char ch = 'a';
        for (int i = 1; i <= 8; i++, ch++) {
            System.out.println(ch == c);
            if (ch == c && i % 2 == 0) {
                System.err.println("Inside block");
                flag = true;
                break;
            }
        }

        return flag;
    }

    public static void main(String[] args) {
        boolean ans = squareIsWhite("a2");

        if (ans) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}

// Interview Trick 🧠

// Jab kisi question me letters a, b, c... ko numbers me convert karna ho, ye pattern bahut common hai:
// int value = ch - 'a' + 1;   // a=1, b=2, c=3...

// Aur agar digit character ko integer banana ho:

// int num = ch - '0';         // '7' → 7