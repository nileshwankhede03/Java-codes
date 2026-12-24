
public class ReturnAndFinallyDemo {
    static String describe() {
        try {
            System.out.println("Inside try");
            return "from try block";
        } finally {
            System.out.println("Inside finally, runs before the method actually returns");
        }
    }

    public static void main(String[] args) {
        System.out.println("Result: " + describe());
    }
}

// Inside try
// Inside finally, runs before the method actually returns
// Result: from try block

// जर try किंवा catch Block मध्ये return Statement वापरले असेल, तरीसुद्धा
// त्यामुळे finally Block Skip होत नाही.

// अशा वेळी Java मध्ये पुढील प्रक्रिया होते:
// 1. सर्वप्रथम return Statement मधील Value Calculate केली जाते आणि ती तात्पुरती
// बाजूला ठेवली जाते.
// 2. त्यानंतर finally Block पूर्णपणे Execute होतो.
// 3. finally Block Execute झाल्यानंतरच Method मधून आधी बाजूला ठेवलेली Return
// Value परत केली जाते.
