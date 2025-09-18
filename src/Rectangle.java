class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super(5,6);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}
