class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Woof!");
    }
}

/*
नियम (Rule)	            काय आवश्यक आहे? (What It Requires)
Method Signature	    Superclass मधील Method चे नाव (Name), Parameter Types आणि त्यांचा क्रम (Order) अगदी सारखाच असावा.
Return Type	            Return Type एकसारखा असावा किंवा Superclass च्या Return Type चा Covariant Subtype असू शकतो.
Visibility	            Superclass मधील Method एवढीच किंवा त्यापेक्षा जास्त Visibility असावी. Visibility कमी करता येत नाही.
Checked Exceptions	    Superclass Method प्रमाणेच, त्यापेक्षा कमी (Narrower) किंवा कोणतेही Exception नसले तरी चालते. परंतु नवीन किंवा अधिक व्यापक (Broader) Checked Exception Declare करता येत नाही.
*/