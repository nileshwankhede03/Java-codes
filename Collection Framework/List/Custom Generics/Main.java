/*
 * interface MyList → आपले Custom Interface.
 * <T> → Generic Type Parameter.
 * T → कोणत्याही Data Type साठी वापरता येतो.
 * add(T data) → कोणत्याही प्रकारचा डेटा स्वीकारेल.
 * T get() → त्याच प्रकारचा डेटा Return करेल.
 */

interface MyList<T> {
    void add(T data);

    T get();
}

class MyArrayList<T> implements MyList<T> {
    T data;

    @Override
    public void add(T data) {
        this.data = data;
    }

    @Override
    public T get() {
        return data;
    }
}

public class Main {
    public static void main(String[] args) {
        MyList<String> list = new MyArrayList<>();

        list.add("Blue");

        System.out.println(list.get());
    }
}