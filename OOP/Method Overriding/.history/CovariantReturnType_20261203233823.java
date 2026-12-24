/*
### **Notes: Matching Signature and Covariant Return Types**

1\. **Method Signature:** Overriding करताना Method चे नाव, Parameters ची संख्या, त्यांचे Types आणि Order हे Superclass Method प्रमाणे अगदी सारखे असणे आवश्यक आहे.

2\. **Parameter Change:** Parameters मध्ये कोणताही बदल केल्यास Method Override होत नाही, तर ती Method **Overloaded Method** बनते.

3\. **Return Type:** Overriding Method चा Return Type Superclass Method प्रमाणेच किंवा त्यापेक्षा अधिक Specific (Subtype) असू शकतो.

4\. **Covariant Return Type:** Java 5 पासून Subclass ला Superclass च्या Return Type चा Subtype Return करण्याची परवानगी आहे.

5\. **Important Rule:** Covariant Return Type फक्त Reference Types साठी लागू होतो, Primitive Types साठी नाही.

6\. **Example:** जर Parent Method `Animal` Return करत असेल, तर Child Method `Dog` Return करू शकते, कारण `Dog extends Animal`.

**Remember:** Same Method Signature + Same or Covariant Return Type = Valid Method Overriding.
*/

class Animal {
    Animal reproduce() {
        return new Animal();
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {// covariant return type: Dog is a subtype of Animal
        return new Dog();
    }
}
