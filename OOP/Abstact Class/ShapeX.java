abstract class Shape {
    abstract double area();

    String describe() {
        return "This shape has an area of " + area();
    }
}

// abstract class Shape {

//     String color;

//     Shape(String color) {
//         this.color = color;
//         System.out.println("Shape constructor called");
//     }
// }

// class Circle extends Shape {

//     Circle(String color) {
//         super(color);
//         System.out.println("Circle constructor called");
//     }
// }
