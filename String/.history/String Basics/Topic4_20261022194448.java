
// intern() Method String च्या समान Content साठी String Pool मधील Reference मिळवते. त्या Content ची Entry Pool मध्ये नसेल, तर ती तयार करून Reference मिळवते.
public class Topic3 {
    public static void main(String[] args) {
        String x = "Java";
        String y = "Java";
        // x and y point at the exact same pooled object, no second allocation happened
        System.out.println("In String pool : " + (x == y));

        String z = new String("Java").intern();
        // intern() looks up the pool for matching content and returns that pooled
        // reference instead, adding "Java" to the pool first if it was not there yet

        System.out.println(x == z); // true
    }
}