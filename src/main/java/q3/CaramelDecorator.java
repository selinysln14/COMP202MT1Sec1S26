package q3;

public class CaramelDecorator extends CoffeeDecorator{

    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

// TODO:
// Append ", Caramel" to the description

    @Override
    public String getDescription() {
        return coffee + ", Caramel";
    }
}
