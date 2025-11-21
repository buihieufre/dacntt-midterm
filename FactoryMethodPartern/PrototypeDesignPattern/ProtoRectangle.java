package PrototypeDesignPattern;

public class ProtoRectangle extends ProtoShape {
    public ProtoRectangle() {
        super("Rectangle");
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}
