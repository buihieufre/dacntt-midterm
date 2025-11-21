package Decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", thêm đường";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 3000;
    }
}
