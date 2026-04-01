package q3;
// TODO:
// Append ", WhippedCream" to the description
public class WhippedCreamDecorator extends CoffeeDecorator{

    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee + ", WhippedCream";
    }
}
