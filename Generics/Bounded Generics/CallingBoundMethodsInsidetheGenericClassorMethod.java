/*
Bounded Type Parameter = Restriction + Extra Capabilities
- Bound नसेल तर Compiler ला फक्त Object ची माहिती असते.
- Number Bound असेल तर Number चे Methods वापरता येतात.
- Comparable Bound असेल तर compareTo() वापरता येते.
- दोन्ही Bounds असतील तर दोन्हींचे Methods वापरता येतात.
एका वाक्यात: आपण T वर जितकी योग्य Bound लावतो, तितकी Compiler ला खात्री मिळते आणि Generic Code मध्ये त्या Type चे Specific Methods वापरता येतात.
*/
class NumericBox<T extends Number> {
    private T value;

    public NumericBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    // added to NumericBox<T extends Number> from the previous section
    public double asDouble() {
        return value.doubleValue(); // legal, every Number guarantees doubleValue, thanks to the bound
    }

    // compare: with a plain, unbounded T, this could never compile
    // public double asDoubleUnbounded() {
    // return value.doubleValue(); // would not compile, Object has no doubleValue
    // method
    // }
}

public class CallingBoundMethodsInsidetheGenericClassorMethod {
    public static void main(String[] args) {

    }
}
