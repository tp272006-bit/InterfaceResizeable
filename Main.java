public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Square square = new Square(3);

        double p1 =  1 + Math.random() * 99;

        System.out.println("Circle before resize: " + circle);
        System.out.println("Area before: " + circle.getArea());
        circle.resize(p1);
        System.out.println("Resized percent: " + p1 + "%");
        System.out.println("Circle after resize: " + circle);
        System.out.println("Area after: " + circle.getArea());
        System.out.println("------------------");

        double p2 =  1 + Math.random() * 99;

        System.out.println("Rectangle before resize: " + rectangle);
        System.out.println("Area before: " + rectangle.getArea());
        rectangle.resize(p2);
        System.out.println("Resized percent: " + p2 + "%");
        System.out.println("Rectangle after resize: " + rectangle);
        System.out.println("Area after: " + rectangle.getArea());
        System.out.println("------------------");

        double p3 =  1 + Math.random() * 99;
        System.out.println("Square before resize: " + square);
        System.out.println("Area before: " + square.getArea());
        square.resize(p3);
        System.out.println("Resized percent: " + p3 + "%");
        System.out.println("Square after resize: " + square);
        System.out.println("Area after: " + square.getArea());
        System.out.println("------------------");
    }
}
