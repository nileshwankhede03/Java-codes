// break  → Loop मधून बाहेर पडतो
// return → Complete method मधून बाहेर पडतो

public class Forloop {
    static int returnDemo() {
        System.out.println("Inside function");
        return 358;
    }

    public static void main(String[] args) {
        System.out.println("start");
        System.out.println(returnDemo());
        System.out.println("End");
    }
}