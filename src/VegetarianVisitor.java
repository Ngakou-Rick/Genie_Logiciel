
public class VegetarianVisitor implements Visitor {

    public void visit(Menu menu) {
        // Ne fait rien pour les menus
    }

    public void visit(MenuItem menuItem) {
        if (menuItem.isVegetarian()) {
            menuItem.print();
        }
    }
}
