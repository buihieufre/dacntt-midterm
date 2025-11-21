package PrototypeDesignPattern;

public class ProtoCircle extends ProtoShape {
    public ProtoCircle() {
        super("Circle");
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}
