public class FirstMatchWinsExample {
    static boolean checkA() {
        System.out.println("checking A");
        return true;
    }

    static boolean checkB() {
        System.out.println("checking B");
        return true;
    }

    public static void main(String[] args) {
        if (checkA()) {
            System.out.println("branch A ran");
        }
        else if(checkA()){
            System.out.println("branch B ran");
        }
    }
}
