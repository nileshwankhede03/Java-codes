/*
लक्षात ठेवा:
Keyword	नियम
extends	एका Class ला एकच Class Extend करता येते.
implements	एका Class मध्ये अनेक Interfaces Implement करता येतात.
एक सोपी Trick:

extends = एका Parent Class कडून Inheritance.
implements = अनेक Interfaces कडून Capabilities.
*/

interface Drivable {
    void accelerate();
    // void accelerate();
    // public static final void accelerate(); (internally)

    void brake();
}

class Car implements Drivable {
    @Override
    public void accelerate() {
        System.out.println("Car accelerating smoothly.");
    }

    @Override
    public void brake() {
        System.out.println("Car braking with disc brakes.");
    }
}

// abstract class Car implements Drivable {
// @Override
// public void accelerate() {
// System.out.println("Car accelerating smoothly.");
// }
// }

/*
 * जर Interface मधील एक जरी Abstract Method Override करून Implement केली नाही,
 * तर Compile-Time Error येतो.
 * 
 * Compiler स्पष्टपणे सांगतो की:
 * - एकतर त्या Class ला abstract Declare करा.
 * - किंवा राहिलेली Abstract Method Implement करा.
 */