package Factory;

/**
 * Creator - Lớp factory sử dụng Factory Method Pattern
 * Factory Method: createShape() - phương thức tạo đối tượng
 */
public class ShapeFactory {
    
    /**
     * Factory Method - Tạo đối tượng Shape dựa trên loại
     * @param shapeType Loại hình cần tạo
     * @return Đối tượng Shape tương ứng
     */
    public Shape createShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        
        return null;
    }
}

