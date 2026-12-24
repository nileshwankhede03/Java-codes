// Beyond three or four levels, this shape of code is commonly nicknamed the pyramid of doom,
// age + income + creditScore means nested if

public class LoanEligibility {
    static void checkEligibility(int age, double income, int creditScore) {
        if (age >= 18) {
            if (income >= 20000) {
                if (creditScore >= 650) {
                    System.out.println("Approved");
                }
            }
        }
    }

    public static void main(String[] args) {
        checkEligibility(25, 45000, 700);
    }
}
