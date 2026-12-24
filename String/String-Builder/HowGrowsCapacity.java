
// Method	                            उपयोग
// new StringBuilder(100)	    सुरुवातीलाच 100 capacity reserve करते
// ensureCapacity(100)	        आवश्यक capacity आधीच reserve करते

// NewCapacity = (OldCapacity * 2) + 2

public class HowGrowsCapacity {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        System.out.println(sb.capacity()); // 16
        System.out.println(sb.length()); // 0

        sb.append("this sentence is longer than sixteen characters");

        System.out.println(sb.length()); // 47
        System.out.println(sb.capacity()); // grown automatically to fit, and then some, no manual resizing needed

        sb.ensureCapacity(200); // explicitly reserve room upfront if a large final size is already known
    }
}
