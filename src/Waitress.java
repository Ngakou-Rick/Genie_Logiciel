import java.util.Iterator;

public class Waitress {
    MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    // Méthode pour imprimer tout le menu
    public void printMenu() {
        allMenus.print();
    }

    // Méthode de l'exercice pour trouver les plats végétariens 
    public void printVegetarianMenu() {
        System.out.println("\n--- MENU VÉGÉTARIEN ---");
        // Utilise un itérateur pour parcourir la structure en arbre
        Iterator<MenuComponent> iterator = allMenus.createIterator();

        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            try {
                // Tente d'appeler isVegetarian().
                // Si c'est un Menu, cela lèvera une exception (qui est ignorée).
                // Si c'est un MenuItem, cela fonctionnera.
                if (component.isVegetarian()) {
                    component.print(); // Imprime le plat végétarien
                }
            } catch (UnsupportedOperationException e) {
                // Ignore (c'était un Menu, pas un MenuItem)
            }
        }
    }
}