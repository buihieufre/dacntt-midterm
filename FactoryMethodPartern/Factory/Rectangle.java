package Factory;

/**
 * ConcreteProduct - Triển khai cụ thể của Shape
 */
public class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Vẽ hình chữ nhật");
    }
}

