// Product
public class Pizza {
    private String dough;
    private String sauce;
    private String cheese;
    private String topping;
    private boolean extraCheese;
    private boolean spicy;

    // Setters
    public void setDough(String dough) { this.dough = dough; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void setCheese(String cheese) { this.cheese = cheese; }
    public void setTopping(String topping) { this.topping = topping; }
    public void setExtraCheese(boolean extraCheese) { this.extraCheese = extraCheese; }
    public void setSpicy(boolean spicy) { this.spicy = spicy; }

    @Override
    public String toString() {
        return "Pizza {" +
                "dough='" + dough + '\'' +
                ", sauce='" + sauce + '\'' +
                ", cheese='" + cheese + '\'' +
                ", topping='" + topping + '\'' +
                ", extraCheese=" + extraCheese +
                ", spicy=" + spicy +
                '}';
    }
}

