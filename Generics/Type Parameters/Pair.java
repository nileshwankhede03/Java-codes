public class Pair<K, V> {
    private final K key;
    private final V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return key + " maps to " + value;
    }

    public static void main(String[] args) {
        Pair<Integer, String> pair = new Pair<>(101, "Nilesh");

        System.out.println(pair.getKey()); // 101
        System.out.println(pair.getValue()); // Nilesh
        System.out.println(pair); // 101 maps to Nilesh

        Pair<String, Integer> studentScore = new Pair<>("Amit", 91);

        Pair<String, String> nameEmail = new Pair<>("Priya", "priya@example.com");

        System.out.println(studentScore);
        System.out.println(nameEmail);
    }

}
