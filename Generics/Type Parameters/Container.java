public class Container<T> {
    private T value;

    public void create() {
        // value = new T(); // does not compile, no way to call an unknown constructor
        // at runtime
    }

    public boolean isMatch(Object obj) {
        // return obj instanceof T; // does not compile, T does not exist at runtime
        return obj instanceof Object; // only a check against Object is possible here
    }

    public T[] createArray(int size) {
        // return new T[size]; // does not compile, generic array creation is illegal
        return null; // a real workaround needs a different approach, covered next
    }
}
