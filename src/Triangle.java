class Triangle extends Shape {
    double base, height;

    // Constructor
    Triangle(double base, double height) {
        super(2,5);
        this.base = base;
        this.height = height;
    }


    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}