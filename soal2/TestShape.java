public class TestShape {
    public static void main(String[] args) {
        // Test Shape
        Shape s1 = new Shape("red", false);
        System.out.println(s1.toString());

        // Test Circle
        Circle c1 = new Circle(5.5, "blue", true);
        System.out.println(c1.toString());
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());

        // Test Rectangle
        Rectangle r1 = new Rectangle(2.0, 4.0, "yellow", true);
        System.out.println(r1.toString());
        System.out.println("Area: " + r1.getArea());
        System.out.println("Perimeter: " + r1.getPerimeter());

        // Test Square
        Square sq1 = new Square(3.0, "pink", false);
        System.out.println(sq1.toString());
        System.out.println("Area: " + sq1.getArea());
        sq1.setSide(5.0);
        System.out.println("After changing side to 5.0: " + sq1.toString());
    }
}
