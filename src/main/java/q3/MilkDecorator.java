package q3;

public class MilkDecorator extends CoffeeDecorator{

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    // TODO:
// Append ", Milk" to the description

    @Override
    public String getDescription() {
        return coffee + ", Milk";
    }
}
