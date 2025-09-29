package patterns.decorator;
public class DecoratorDemo {
    public static void main(String[] args) {
        Coffee coffee = new BasicCoffee();
        System.out.println(coffee.getDescription() + " => Rs." + coffee.cost());
        Coffee milkCoffee = new Milk(coffee);
        System.out.println(milkCoffee.getDescription() + " => Rs." + milkCoffee.cost());
        Coffee sugarMilkCoffee = new Sugar(milkCoffee);
        System.out.println(sugarMilkCoffee.getDescription() + " => Rs." + sugarMilkCoffee.cost());
    }
}