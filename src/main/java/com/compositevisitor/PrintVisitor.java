package com.compositevisitor;

import java.util.Iterator;

// Visiteur concret pour imprimer tout le menu
public class PrintVisitor implements Visitor {

    @Override
    public void visit(Menu menu) {
        System.out.print("\n" + menu.getName());
        System.out.println(", " + menu.getDescription());
        System.out.println("---------------------");

        Iterator<MenuComponent> iterator = menu.createIterator();
        while (iterator.hasNext()) {
            MenuComponent menuComponent = iterator.next();
            // Appelle la méthode accept de l'enfant, qui à son tour appellera la méthode visit appropriée (double dispatch)
            menuComponent.accept(this);
        }
    }

    @Override
    public void visit(MenuItem menuItem) {
        System.out.print("  " + menuItem.getName());
        if (menuItem.isVegetarian()) {
            System.out.print(" (v)");
        }
        System.out.println(", " + menuItem.getPrice());
        System.out.println("     -- " + menuItem.getDescription());
    }
}
