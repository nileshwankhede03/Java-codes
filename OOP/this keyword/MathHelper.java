
// लक्षात ठेवा!
// No Object = No this

public class MathHelper {
    static int square(int n) {
        return n * n;
        // this.someField would not compile here.
        // A static method has no current object for this to refer to.
    }
}

/**
 * 
 * Quick Revision – this Keyword
 * Syntax                   उपयोग
 * this                 Current Object
 * this.field           Instance Variable Access
 * this.method()        Instance Method Call
 * this()               Same Class Constructor Call
 * method(this)         Current Object Pass करणे
 * return this          Current Object Return करणे
 * static method मध्ये this       Not Allowed
 */