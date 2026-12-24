
// Current Object दुसऱ्या Method ला Pass करणे (Passing the Current Object to Another Method)
// आपल्याला माहिती आहे की this हा current object चा reference असतो.

// Java मध्ये this ला आपण एखाद्या सामान्य variable प्रमाणे दुसऱ्या method ला argument म्हणून pass करू शकतो.

// जेव्हा एखाद्या object ला स्वतःचा reference दुसऱ्या method किंवा दुसऱ्या class ला द्यायचा असतो, तेव्हा this वापरले जाते.

// याचा वापर खालील परिस्थितींमध्ये होऊ शकतो:
// 1. एखाद्या object ला Central Registry मध्ये register करायचे असेल.
// 2. स्वतःचा object reference एखाद्या Collection मध्ये add करायचा असेल.
// 3. एखाद्या Listener ला स्वतःच्या अस्तित्वाबद्दल माहिती द्यायची असेल.

class Registry {
    void register(Person p) {
        System.out.println("Registered: " + p.name);
    }
}

class Person {
    String name;

    Person(String name, Registry registry) {
        this.name = name;
        registry.register(this); // passes a reference to this Person object
    }
}

public class CurrentObjectPassingToAnotherMethod {
    public static void main(String[] args) {
        Registry registry = new Registry();
        Person alice = new Person("Alice", registry);
    }
}
