package PrototypeDesignPattern;

public class ProtoShapeClient {
    private final ProtoShape shapePrototype;

    public ProtoShapeClient(ProtoShape shapePrototype) {
        this.shapePrototype = shapePrototype;
    }

    public ProtoShape createShape() {
        return shapePrototype.clone();
    }
}
