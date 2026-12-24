// package VariableAndDatatype;

public class ChangingAValue {
    public static void main(String[] args) {
        int score = 10;
        System.out.println(score);

        score = 25;
        System.out.println(score);

        score = score + 5;
        System.out.println(score);

        System.out.println(0.1 + 0.2);

        String first = "Nilesh";
        String last = "Wankhede";

        String full = first + " " + last;
        System.out.println(full.length());

        // 5. Converting Between Types

        String ageText = "20";
        int age = Integer.parseInt(ageText);
        System.out.println(age + 5);

        double pi = 3.99;
        System.out.println((int) pi); // 3
        System.out.println(String.valueOf(age));
    }
}
