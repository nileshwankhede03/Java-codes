// The size you pass to new is fixed forever. There is no way to resize an array after it has been created, 
// you would need to create a brand new, larger array and copy the old values into it.


public class SizeArrayDemo {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        System.out.println(numbers[0]); // 0, the default value for int

        boolean[] flags = new boolean[3];
        System.out.println(flags[0]); // false, the default for boolean

        String[] names = new String[3];
        System.out.println(names[0].length()); // null, the default for any object type

        char[] alphabets = new char[3];
        System.out.println(alphabets[0]); // the null character, unicode value 0
    }
}

//  Element Type	                    Default Value
//  int, long, short, byte	            0
//  double, float	                    0.0
//  boolean	                            false
//  char	                                the null character, unicode value 0
//  String or any object reference	    null