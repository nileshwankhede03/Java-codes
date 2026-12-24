// package Operators;

// "Jab mere paas array ya fixed values hoti hain aur mujhe kisi method ya API ko List pass karni hoti hai, tab main Arrays.asList() use karta hoon. Agar list ko modify (add/remove) karna ho, to new ArrayList<>(Arrays.asList(...)) use karta hoon."

import java.util.Arrays;
import java.util.List;

public class ArraysAsListMethod {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("ADMIN", "USER", "MANAGER");

        if (list.contains("MANAGER")) {
            System.out.println("Access granted");
        } else {
            System.out.println("permission denied");
        }

        System.out.println("cat".contains("at"));

        boolean result = 2 + 3 * 4 > 10 && true;
        System.out.println(result);

        int x = -5;
        System.out.println(3 - -2);
    }
}
