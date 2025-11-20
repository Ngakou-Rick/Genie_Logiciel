
public class PrintVisitor implements Visitor {

    public void visit(Menu menu) {
        System.out.print("\n" + menu.getName());
        System.out.println(", " + menu.getDescription());
        System.out.println("---------------------");
    }

    public void visit(MenuItem menuItem) {
        System.out.print("  " + menuItem.getName());
        if (menuItem.isVegetarian()) {
            System.out.print(" (v)");
        }
        System.out.println(", " + menuItem.getPrice());
        System.out.println("     -- " + menuItem.getDescription());
    }
}
