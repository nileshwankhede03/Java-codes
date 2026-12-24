/*
एका छोट्या उदाहरणातून समजून घे:

समजा, एका दुकानात फक्त Numeric Products ठेवण्याची परवानगी आहे.
- Integer आणला → परवानगी.
- Double आणला → परवानगी.
- Long आणला → परवानगी.
- String आणला → परवानगी नाही.
अगदी तसेच NumericBox<T extends Number> काम करते.

Bound म्हणजे Generic Type साठी लावलेली मर्यादा!

The keyword extends is used for a bound even when the bound is an interface, such as Comparable, not just for an actual class like Number. Java does not use implements in this position at all, extends is reused for both cases whenever it introduces a type parameter's bound.
*/

class NumericBox<T extends Number> {
    private T value;

    public NumericBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

}

public class BoundedTypeParameter {
    public static void main(String[] args) {
        NumericBox<Integer> intBox = new NumericBox<>(42); // legal, Integer is a Number
        NumericBox<Double> doubleBox = new NumericBox<>(3.14); // legal, Double is a Number

        // NumericBox<String> stringBox = new NumericBox<>("oops"); // does not compile,
        // String is not a Number

    }
}
