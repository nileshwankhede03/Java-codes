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
/*
 * Parent Visibility                    Child मध्ये Allowed
 * public                               public
 * protected                            protected, public
 * Default (Package-private)            Default, protected, public
 * private                              Direct Method Overriding शक्य नाही
 * 
 * Rule: While Overriding, Visibility can be increased but never decreased.
 */

/*
class Animal {
    void eat() throws java.io.IOException {
    }
}

class Dog extends Animal {
    @Override
    void eat() throws java.io.FileNotFoundException { // allowed: a narrower checked exception
    }

    @Override
    void eat() throws Exception {} // compile error: a broader checked exception
}

Method Override करताना Subclass मधील Method खालीलपैकी कोणतेही Checked Exceptions Declare करू शकते:
- Superclass मधील Method प्रमाणेच Checked Exceptions Declare करू शकते.
- त्यापेक्षा अधिक Specific (Narrower Subtype) Checked Exception Declare करू शकते.
- कोणतेही Checked Exception Declare केले नाही तरी चालते.
परंतु, Subclass मधील Method नवीन Checked Exception किंवा Superclass मधील Method पेक्षा अधिक व्यापक (Broader) Checked Exception Declare करू शकत नाही.
*/