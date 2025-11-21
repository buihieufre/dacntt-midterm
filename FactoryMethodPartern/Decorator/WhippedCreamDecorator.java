package Decorator;
public class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", kem tươi";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 7000;
    }
}
