/*
Static Method आणि Default Method मधील फरक
Default Method	                                        Static Method
Implementing Class च्या Object द्वारे Call करता येते.	    Interface Name वापरून Call करतात.
Implementing Class ला Inherit होते.	                Implementing Class ला Inherit होत नाही.
Override करता येते.	                                Override करता येत नाही.

लक्षात ठेवा:
- default Method = Object च्या Behavior साठी.
- static Method = Interface शी संबंधित Utility कामांसाठी.
- Static Method Call करण्यासाठी Interface Name वापरतात.
उदा. Drivable.convertMphToKph(60);
*/
interface Drivable {
    void accelerate();

    static double convertMphToKph(double mph) {
        return mph * 1.60934;
    }
}

public class StaticMethodInInterface {
    public static void main(String[] args) {
        double ans = Drivable.convertMphToKph(60); // called on the interface itself, not an object

        System.out.println(ans);
    }
}
