// Director
public class PizzaDirector {
    public Pizza makePepperoni(PizzaBuilder builder) {
        builder.setDough("Thin crust");
        builder.setSauce("Tomato");
        builder.setCheese("Mozzarella");
        builder.setTopping("Pepperoni");
        builder.setExtraCheese(true);
        builder.setSpicy(true);
        return builder.build();
    }

    public Pizza makeMargherita(PizzaBuilder builder) {
        builder.setDough("Classic crust");
        builder.setSauce("Tomato");
        builder.setCheese("Mozzarella");
        builder.setTopping("Basil");
        builder.setExtraCheese(false);
        builder.setSpicy(false);
        return builder.build();
    }
}
