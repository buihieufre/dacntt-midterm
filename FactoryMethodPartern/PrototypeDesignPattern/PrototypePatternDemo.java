package PrototypeDesignPattern;

public class PrototypePatternDemo {
    public static void main(String[] args) {
        ProtoShapeClient circleClient = new ProtoShapeClient(new ProtoCircle());
        ProtoShape clonedCircle = circleClient.createShape();
        clonedCircle.draw();

        ProtoShapeClient squareClient = new ProtoShapeClient(new ProtoSquare());
        ProtoShape clonedSquare = squareClient.createShape();
        clonedSquare.draw();

        ProtoShapeClient rectangleClient = new ProtoShapeClient(new ProtoRectangle());
        ProtoShape clonedRectangle = rectangleClient.createShape();
        clonedRectangle.draw();
    }
}
