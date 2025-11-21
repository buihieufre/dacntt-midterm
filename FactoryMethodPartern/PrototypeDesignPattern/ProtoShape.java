package PrototypeDesignPattern;

public abstract class ProtoShape implements Cloneable {
    private final String type;

    protected ProtoShape(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public abstract void draw();

    @Override
    public ProtoShape clone() {
        try {
            return (ProtoShape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported", e);
        }
    }
}
