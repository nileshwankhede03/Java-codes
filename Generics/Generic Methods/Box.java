
public class Box<T> {
    private T content;

    Box(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }

    // Static Method असल्यामुळे स्वतःचा Type Parameter Declare केला आहे.

    public static <T> Box<T> of(T value) {
        return new Box<T>(value);
    }

    @Override
    public String toString() {
        return "Box{" +
                "content=" + content +
                '}';
    }

    public static void main(String[] args) {
        Box<String> stringBox = Box.of("Hello Generics");

        Box<Integer> intBox = Box.of(2024);

        System.out.println(stringBox);
        System.out.println(intBox);
    }
}
