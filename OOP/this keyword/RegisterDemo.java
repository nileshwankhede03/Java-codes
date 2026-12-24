
class Registry {
    void register(Person p){
        System.out.println("Registered: " + p.name );
    }
}

class Person {
    String name;

    Person(String name, Registry registry) {
        this.name = name;
        registry.register(this); // passes a reference to this Person object
    }
}

public class RegisterDemo {
    public static void main(String[] args) {
        Registry registry = new Registry();
        Person alice = new Person("Alice", registry);
    }
}


// Constructor मधून this बाहेर Pass करताना काळजी का घ्यावी?
// जेव्हा आपण Constructor मधून this दुसऱ्या method किंवा class ला pass करतो, तेव्हा कधीकधी object चे initialization पूर्ण झालेले नसते.

// म्हणजेच, object मधील काही fields अजून initialize करायचे बाकी असू शकतात.

// अशा वेळी जर दुसऱ्या method ने त्या fields ची value लगेच read केली, तर त्याला object ची अपूर्ण (Half-Initialized) अवस्था दिसू शकते.

// हे दोन प्रकारे समजून घेऊया:

// Safe Situation: दुसरी method फक्त object चा reference store करून ठेवते आणि नंतर वापरते.

// Risky Situation: दुसरी method object चा reference मिळताच त्यातील fields लगेच read करते किंवा त्यावर operations करते.