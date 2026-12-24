/*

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
