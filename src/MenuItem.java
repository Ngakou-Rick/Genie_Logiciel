import java.util.Iterator;

// La "Feuille" : un plat simple dans le menu
public class MenuItem extends MenuComponent {

    String name;
    String description;
    boolean vegetarian;
    double price;

    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = name;
        this.description = description;
        this.vegetarian = vegetarian;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean isVegetarian() {
        return vegetarian;
    }

    @Override
    public void print() {
        System.out.print("  " + getName());
        if (isVegetarian()) {
            System.out.print(" (v)");
        }
        System.out.println(", " + getPrice());
        System.out.println("     -- " + getDescription());
    }

    @Override
    public Iterator<MenuComponent> createIterator() {
        // Retourne un itérateur "nul" qui ne fait rien
        return new NullIterator();
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }
}

// Un itérateur qui ne fait rien, pour les feuilles
class NullIterator implements Iterator<MenuComponent> {
    public boolean hasNext() {
        return false;
    }
    public MenuComponent next() {
        return null;
    }
}