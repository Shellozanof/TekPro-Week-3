public class TestCylinder {
    public static void main(String[] args) {
        // Test default constructor
        Cylinder c1 = new Cylinder();
        System.out.println("Cylinder 1: " + c1.toString());
        System.out.println("Radius=" + c1.getRadius() + " Height=" + c1.getHeight() 
            + " Surface Area=" + c1.getArea() + " Volume=" + c1.getVolume());

        // Test constructor with height
        Cylinder c2 = new Cylinder(10.0);
        System.out.println("\nCylinder 2: " + c2.toString());
        System.out.println("Radius=" + c2.getRadius() + " Height=" + c2.getHeight() 
            + " Surface Area=" + c2.getArea() + " Volume=" + c2.getVolume());

        // Test constructor with radius and height
        Cylinder c3 = new Cylinder(2.0, 10.0);
        System.out.println("\nCylinder 3: " + c3.toString());
        System.out.println("Radius=" + c3.getRadius() + " Height=" + c3.getHeight() 
            + " Surface Area=" + c3.getArea() + " Volume=" + c3.getVolume());
    }
}
