class Animal {
    Animal reproduce() {
        return new Animal();
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {
        return new Dog(); // covariant return type: Dog is a subtype of Animal
    }
}
