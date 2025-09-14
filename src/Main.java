import java.util.Scanner;


// Usage
public class Main {
    public static void main(String[] args) {
        PizzaDirector director = new PizzaDirector();
        PizzaBuilder builder = new ItalianPizzaBuilder();

        Pizza pepperoni = director.makePepperoni(builder);
        System.out.println(pepperoni);

        Pizza margherita = director.makeMargherita(builder);
        System.out.println(margherita);
    }
}

