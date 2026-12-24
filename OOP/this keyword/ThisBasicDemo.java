
class Counter {
    int count;

    void increment() {
        this.count = this.count + 1;
    }

    Counter getSelf() {
        return this;
    }
}

public class ThisBasicDemo {
    public static void main(String[] args) {
        Counter c = new Counter();
        c.increment();
        System.out.println(c == c.getSelf()); // true, this is the same object as c
    }
}
