package Factory;

/**
 * Demo Factory Method Pattern
 * Chương trình minh họa cách sử dụng Factory Method Pattern
 */
public class Main2 {
    public static void main(String[] args) {
        // Tạo factory
        ShapeFactory factory = new ShapeFactory();
        
        // Sử dụng factory method để tạo các đối tượng
        System.out.println("=== Demo Factory Method Pattern ===\n");
        
        // Tạo hình tròn
        Shape shape1 = factory.createShape("CIRCLE");
        System.out.print("Shape 1: ");
        shape1.draw();
        
        // Tạo hình chữ nhật
        Shape shape2 = factory.createShape("RECTANGLE");
        System.out.print("Shape 2: ");
        shape2.draw();
        
        // Tạo hình vuông
        Shape shape3 = factory.createShape("SQUARE");
        System.out.print("Shape 3: ");
        shape3.draw();
        
        System.out.println("\n=== Kết thúc demo ===");
    }
}

