package com.compositevisitor;

import java.util.Iterator;

// Visiteur concret pour imprimer uniquement les plats végétariens
public class VegetarianVisitor implements Visitor {

    @Override
    public void visit(Menu menu) {
        // Pour un menu, on parcourt ses enfants pour trouver des plats végétariens
        Iterator<MenuComponent> iterator = menu.createIterator();
        while (iterator.hasNext()) {
            MenuComponent menuComponent = iterator.next();
            menuComponent.accept(this);
        }
    }

    @Override
    public void visit(MenuItem menuItem) {
        // N'imprime que si le MenuItem est végétarien
        if (menuItem.isVegetarian()) {
            System.out.print("  " + menuItem.getName());
            System.out.print(" (v)");
            System.out.println(", " + menuItem.getPrice());
            System.out.println("     -- " + menuItem.getDescription());
        }
    }
}
