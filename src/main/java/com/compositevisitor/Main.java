package com.compositevisitor;

public class Main {

    public static void main(String args[]) {

        // Création des menus
        MenuComponent pancakeHouseMenu = new Menu("MENU PETIT-DÉJEUNER", "Petit-déjeuner");
        MenuComponent dinerMenu = new Menu("MENU DÉJEUNER", "Déjeuner");
        MenuComponent cafeMenu = new Menu("MENU CAFÉ", "Café");
        MenuComponent dessertMenu = new Menu("MENU DESSERT", "Dessert, bien sûr !");

        // Création du menu racine
        MenuComponent allMenus = new Menu("TOUS LES MENUS", "Tous les menus combinés");

        // Ajout des menus au menu racine
        allMenus.add(pancakeHouseMenu);
        allMenus.add(dinerMenu);
        allMenus.add(cafeMenu);

        // --- Ajout des plats (MenuItem) ---

        // Menu Petit-déjeuner
        pancakeHouseMenu.add(new MenuItem(
                "K&B's Pancake Breakfast",
                "Pancakes with scrambled eggs, and toast",
                true,
                2.99));
        pancakeHouseMenu.add(new MenuItem(
                "Regular Pancake Breakfast",
                "Pancakes with fried eggs, sausage",
                false,
                2.99));

        // Menu Déjeuner
        dinerMenu.add(new MenuItem(
                "Vegetarian BLT",
                "(Fakin') Bacon with lettuce & tomato on whole wheat",
                true,
                2.99));
        dinerMenu.add(new MenuItem(
                "Hotdog",
                "A hot dog, with saurkraut, relish, onions, topped with cheese",
                false,
                3.05));

        // Ajout du menu dessert au menu déjeuner
        dinerMenu.add(dessertMenu);

        dessertMenu.add(new MenuItem(
                "Apple Pie",
                "Apple pie with a flaky crust, topped with vanilla icecream",
                true,
                1.59));

        // Menu Café
        cafeMenu.add(new MenuItem(
                "Veggie Burger and Air Fries",
                "Veggie burger on a whole wheat bun, lettuce, tomato, and fries",
                true,
                3.99));
        cafeMenu.add(new MenuItem(
                "Soup of the day",
                "A cup of the soup of the day, with a side salad",
                false,
                3.69));


        // --- Utilisation des visiteurs ---

        System.out.println("--- IMPRESSION COMPLÈTE DU MENU ---");
        Visitor printVisitor = new PrintVisitor();
        allMenus.accept(printVisitor);

        System.out.println("\n\n--- IMPRESSION DU MENU VÉGÉTARIEN ---");
        Visitor vegetarianVisitor = new VegetarianVisitor();
        allMenus.accept(vegetarianVisitor);
    }
}
