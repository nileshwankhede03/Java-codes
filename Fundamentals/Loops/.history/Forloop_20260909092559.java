// break  → Loop मधून बाहेर पडतो
// return → Complete method मधून बाहेर पडतो
// return फक्त loop नाही तर entire method exit करते.

public class Forloop {
    static int returnDemo(int num) {
        System.out.println("Inside function");
        if (num % 2 == 0) {
            return 2;
        }
        
        return 358;
    }

    public static void main(String[] args) {
        System.out.println("start");
        System.out.println(returnDemo(23));
        System.out.println("End");

        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("i is " + i + ", j is " + j);
        }
    }
}