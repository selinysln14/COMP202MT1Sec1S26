package q3;

public class CoffeeFactory {

    public static Coffee createCoffee(String type) {
        // TODO:
        // Return corresponding Coffee object:

        // "ESPRESSO", "LATTE", "CAPPUCCINO"
        // Throw IllegalArgumentException for invalid types
        switch (type){
            case "ESPRESSO":
                return CoffeeFactory.createCoffee( "Espresso");
            case "LATTE":
                return CoffeeFactory.createCoffee("LATTE");
            case "CAPPUCCINO":
                return CoffeeFactory.createCoffee("CAPPUCCINO");
            default:
                throw new IllegalArgumentException();
        }

    }
}
