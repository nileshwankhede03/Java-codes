
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    // @Override नाही आणि Method नावात Typing Mistake आहे
    void makeSond(){
        System.out.println("wood");
    }
}

public class OverrideAnnotation {
    public static void main(String[] args) {

    }
}
