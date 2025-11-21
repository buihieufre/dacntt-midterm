# Prototype Design Pattern (Simple)

Demo don gian su dung prototype pattern voi cac hinh co san. `ProtoShapeClient` nhan mot prototype (`ProtoShape`) va tao ra cac ban sao moi thong qua `clone()`.

## File chinh
- `ProtoShape`: Lop abstract ho tro clone.
- `ProtoCircle`, `ProtoSquare`, `ProtoRectangle`: Cac prototype cu the.
- `ProtoShapeClient`: Nhan prototype va tao doi tuong moi.
- `PrototypePatternDemo`: Tao client va clone cac hinh.

## Cach chay
```bash
cd PrototypeDesignPattern
javac *.java
java PrototypePatternDemo
```
