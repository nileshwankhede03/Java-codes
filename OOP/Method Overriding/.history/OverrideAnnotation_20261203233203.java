/*
The annotation costs nothing at runtime and catches an entire category of mistakes at compile time instead of leaving them to be discovered later as confusing runtime behavior. Most teams treat a missing @Override on an intended override as a code review flag.
*/
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    // @Override नाही आणि Method नावात Typing Mistake आहे
    @Override 
    void makeSond() {
        System.out.println("woof!");
    }
}

public class OverrideAnnotation {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.makeSound();

        // Output: Some generic animal sound
        // makeSond() ही Method कधीच Call झाली नाही.
    }
}
