public class rectangle {
    private double width;
    private double height;

    public rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double calculateArea() {
        return this.width * this.height;
    }

    public void display() {
        System.out.println("Прямоугольник: [Ширина = " + this.width +
                ", Высота = " + this.height +
                ", Площадь = " + this.calculateArea() + "]");
    }
}