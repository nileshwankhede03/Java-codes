// Java operation karne se pehle chhote type ko bade type me convert kar deta hai.
// Isko Numeric Promotion bolte hain.

// 10
// ↓
// 10.0
// ↓
// 10.0 + 2.5
// ↓
// 12.5
// (double)a.  nahi likha.
// Fir bhi Java ne automatically convert kar diya.
// Ye Implicit Promotion hai.

// Ye Java ka special rule hai.

// Chahe sirf

// byte
// short
// char

// hi use karo,

// Java unhe pehle int bana deta hai, fir operation karta hai.

public class NumericPromotion {
    public static void main(String[] args) {
        int a = 10;
        double b = 2.5;

        System.out.println(a + b); // 12.5

        byte a1 = 10;
        byte b1 = 20;

        // try
        // byte c = a1 + b1;

        System.out.println(a1 + b1);

        char ch = 'A';

        System.out.println(ch + 1); // 66
        // B kyu nahi aaya?
        // Kyuki char bhi pehle int ban gaya.
    }
}

// byte
//    ↓
// short
//    ↓
// char
//    ↓
// int
//    ↓
// long
//    ↓
// float
//    ↓
// double