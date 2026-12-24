/**
Animal   (Parent)
   ↑
 Dog      (Child)

 Marathi

जेव्हा Child class (Dog) चा object Parent class (Animal) च्या variable मध्ये store करतो, त्याला Upcasting म्हणतात.
Example : Animal a = new Dog();

Here,

Object = Dog ✅
Reference Variable = Animal ✅

Java allows this automatically.
No cast is needed.
It happens implicitly.

Why is Upcasting Automatic?
Like widening, it happens implicitly since a subclass object is always a valid superclass object.

DownCasting : 
जर Parent (Animal) reference मध्ये खरं तर Dog object असेल, आणि तो Dog म्हणून वापरायचा असेल, तर त्याला Downcasting म्हणतात.

Animal a = new Dog();    // Upcasting

Dog d = (Dog) a;         // Downcasting
Notice=> (Dog) This cast is compulsory.

Now we can use Dog methods.
d.bark();


Safe Downcasting => It is only safe if the object really is an instance of that subclass at runtime.

Downcasting works only if the actual object is really a Dog.
Animal a = new Dog();

Dog d = (Dog)a;
Actual object = Dog ✅

So it works.

Wrong Example
Animal a = new Animal();

Dog d = (Dog)a;      // Runtime Error ClassCastException

Why?

Because

Animal object

is NOT

Dog object

Java cannot magically convert an Animal into a Dog.

 */

public class TypeCasting 
{
    public static void main(String[] args) {
        
    }
}