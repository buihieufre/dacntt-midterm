package Decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", thêm sữa";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 5000;
    }
}
