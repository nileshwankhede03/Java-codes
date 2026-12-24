
class Pizza {
    StringBuilder toppings = new StringBuilder();

    Pizza addToping(String topping) {
        toppings.append(topping).append(", ");
        return this;
    }
}

public class FluentDemo {
    public static void main(String[] args) {
        Pizza order = new Pizza();

        order.addToping("cheese")
                .addToping("mushroom")
                .addToping("olive");

        System.out.println(order.toppings);
    }
}
