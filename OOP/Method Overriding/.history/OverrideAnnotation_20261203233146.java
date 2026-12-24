/*

*/
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    // @Override नाही आणि Method नावात Typing Mistake आहे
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
