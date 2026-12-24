
class Box<T> {
    private T content;

    Box(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }
}

public class GenericClassExample {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("Nilesh");
        System.out.println(stringBox.getContent()); // Nilesh

        Box<Integer> intBox = new Box<>(7358); // 7358
        int value = intBox.getContent();
        System.out.println(value);

        Box<Double> doubleBox = new Box<>(77.80);
        doubleBox.setContent(90.98);

        System.out.println(doubleBox.getContent()); // 90.98
    }
}
