public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calculateLength() {
        return 2 * Math.PI * this.radius;
    }

    public double calculateArea() {
        return Math.PI * Math.pow(this.radius, 2);
    }

    public void display() {
        System.out.printf("Круг: [Радиус = %.2f, Длина = %.2f, Площадь = %.2f]%n",
                this.radius, this.calculateLength(), this.calculateArea());
    }
}