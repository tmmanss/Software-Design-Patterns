// Builder Interface
public interface PizzaBuilder {
    void setDough(String dough);
    void setSauce(String sauce);
    void setCheese(String cheese);
    void setTopping(String topping);
    void setExtraCheese(boolean extraCheese);
    void setSpicy(boolean spicy);
    Pizza build();
}
