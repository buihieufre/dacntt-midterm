package Decorator;
public class CoffeeDecoratorDemo {
    public static void main(String[] args) {
        Coffee basic = new BasicCoffee();
        printCoffee(basic);

        Coffee milkCoffee = new MilkDecorator(basic);
        printCoffee(milkCoffee);

        Coffee sweetMilkCoffee = new SugarDecorator(milkCoffee);
        printCoffee(sweetMilkCoffee);

        Coffee deluxeCoffee = new WhippedCreamDecorator(new SugarDecorator(new MilkDecorator(new BasicCoffee())));
        printCoffee(deluxeCoffee);
    }

    private static void printCoffee(Coffee coffee) {
        System.out.println(coffee.getDescription() + " - Giá: " + coffee.getCost() + " VND");
    }
}
