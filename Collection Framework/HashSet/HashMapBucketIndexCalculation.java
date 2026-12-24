public class HashMapBucketIndexCalculation {

    public static void main(String[] args) {

        String key = "Sam";

        // Step 1: Get hashCode
        int hash = key.hashCode();

        // Step 2: Hash Spreading
        int spreadHash = hash ^ (hash >>> 16);

        // Step 3: Assume HashMap capacity = 16
        int capacity = 16;

        // Step 4: Calculate Bucket Index
        int index = (capacity - 1) & spreadHash;

        // Print results
        System.out.println("Key: " + key);
        System.out.println("HashCode: " + hash);
        System.out.println("Spread Hash: " + spreadHash);
        System.out.println("Capacity: " + capacity);
        System.out.println("Bucket Index: " + index);

        // Binary representation
        System.out.println("\nBinary Values:");
        System.out.println("Hash:       " + Integer.toBinaryString(spreadHash));
        System.out.println("Capacity-1: " + Integer.toBinaryString(capacity - 1));
        System.out.println("Index:      " + Integer.toBinaryString(index));
    }

}
