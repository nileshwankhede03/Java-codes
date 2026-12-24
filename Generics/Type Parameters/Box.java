// following convention, not enforced by the compiler

class BoxX<T> {
    /* T: a general purpose type */ }

interface MyList<E> {
    /* E: a collection element */ }

interface MyMap<K, V> {
    /* K: a map key, V: a map value */ }

/**
 * Box
 */
public class Box<T> {
    private final T value;

    Box(T value) {
        this.value = value;
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("Nilesh");
        Box<Integer> intBox = new Box<>(43);

        System.out.println(stringBox.getClass() == intBox.getClass()); // true, both are just Box.class
    }
}