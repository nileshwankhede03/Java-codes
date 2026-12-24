class Animal {
    protected void makeSound() {
        System.out.println("Some generic sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() { // allowed: public is wider than protected
        System.out.println("Woof!");
    }

    // @Override
    // private void makeSound() {} // compile error: cannot reduce visibility
}

