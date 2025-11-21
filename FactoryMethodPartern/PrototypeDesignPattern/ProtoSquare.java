package PrototypeDesignPattern;

public class ProtoSquare extends ProtoShape {
    public ProtoSquare() {
        super("Square");
    }

    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }
}
