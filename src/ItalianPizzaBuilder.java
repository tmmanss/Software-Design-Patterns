// Concrete Builder
public class ItalianPizzaBuilder implements PizzaBuilder {
    private Pizza pizza = new Pizza();

    @Override public void setDough(String dough) { pizza.setDough(dough); }
    @Override public void setSauce(String sauce) { pizza.setSauce(sauce); }
    @Override public void setCheese(String cheese) { pizza.setCheese(cheese); }
    @Override public void setTopping(String topping) { pizza.setTopping(topping); }
    @Override public void setExtraCheese(boolean extraCheese) { pizza.setExtraCheese(extraCheese); }
    @Override public void setSpicy(boolean spicy) { pizza.setSpicy(spicy); }

    @Override public Pizza build() { return pizza; }
}
