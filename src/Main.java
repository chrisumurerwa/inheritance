

public class Shape {
    public static void main(String[] args) {
        Shape circle = new Circle(7);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(8, 6);

        System.out.println("Area of Circle: " + circle.CalculateArea());
        System.out.println("Area of Rectangle: " + rectangle.CalculateArea());
        System.out.println("Area of Triangle: " + triangle.CalculateArea());
    }
}