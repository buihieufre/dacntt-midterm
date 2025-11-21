package Decorator;

public class BasicCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Cà phê đen";
    }

    @Override
    public double getCost() {
        return 20000; // 20k VND
    }
}
