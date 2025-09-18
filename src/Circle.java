

class Circle extends Shape {

    double radius;
    // Constructor
    public Circle(double radius) {
        super(1, 4);
        this.radius = radius;

    }

    // Override method
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}