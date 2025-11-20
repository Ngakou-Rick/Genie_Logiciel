import java.util.Iterator;

public class Waitress {
    MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    // Méthode pour imprimer tout le menu
    public void printMenu() {
        allMenus.accept(new PrintVisitor());
    }

    // Méthode de l'exercice pour trouver les plats végétariens
    public void printVegetarianMenu() {
        System.out.println("\n--- MENU VÉGÉTARIEN ---");
        allMenus.accept(new VegetarianVisitor());
    }
}