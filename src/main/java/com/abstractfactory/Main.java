package com.abstractfactory;

import java.util.Scanner;

import com.abstractfactory.factories.MenuFactory;
import com.abstractfactory.factories.GourmetMenuFactory;
import com.abstractfactory.factories.HealthyMenuFactory;
import com.abstractfactory.factories.VegetarianMenuFactory;
import com.abstractfactory.products.Dessert;
import com.abstractfactory.products.Drink;
import com.abstractfactory.products.MainDish;
import com.abstractfactory.products.Starter;

/**
 * Main class demonstrating the Abstract Factory pattern
 * The user can choose which menu type and which items to order
 */
public class Main {

        private static MenuFactory menu;
        private static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
                System.out.println("╔══════════════════════════════════════════════════════════╗");
                System.out.println("║     BIENVENIDO AL RESTAURANTE - ABSTRACT FACTORY         ║");
                System.out.println("╚══════════════════════════════════════════════════════════╝");

                boolean running = true;

                while (running) {
                        if (menu == null) {
                                selectMenuType();
                        }

                        running = showMainMenu();
                }

                System.out.println("\n¡Gracias por su visita! Vuelva pronto.");
                scanner.close();
        }

        /**
         * Allows the user to select the menu type (which factory to use)
         */
        private static void selectMenuType() {
                System.out.println("\n┌────────────────────────────────────┐");
                System.out.println("│     SELECCIONE TIPO DE MENÚ        │");
                System.out.println("├────────────────────────────────────┤");
                System.out.println("│  1. Menú Vegetariano               │");
                System.out.println("│  2. Menú Gourmet                   │");
                System.out.println("│  3. Menú Saludable                 │");
                System.out.println("└────────────────────────────────────┘");
                System.out.print("Seleccione una opción: ");

                int option = readOption();
                boolean validOption = option >= 1 && option <= 3;

                while (!validOption) {
                        System.out.println("\nOpción no válida. Intente de nuevo.");
                        System.out.print("Seleccione una opción: ");
                        option = readOption();
                        validOption = option >= 1 && option <= 3;
                }

                switch (option) {
                        case 1:
                                menu = new VegetarianMenuFactory();
                                System.out.println("\nHa seleccionado el Menú Vegetariano");
                                break;
                        case 2:
                                menu = new GourmetMenuFactory();
                                System.out.println("\nHa seleccionado el Menú Gourmet");
                                break;
                        case 3:
                                menu = new HealthyMenuFactory();
                                System.out.println("\nHa seleccionado el Menú Saludable");
                                break;
                        default:
                                break; // This should never happen due to validation
                }
        }

        /**
         * Shows the main menu and handles user choices
         * 
         * @return true to continue, false to exit
         */
        private static boolean showMainMenu() {
                System.out.println("\n┌────────────────────────────────────┐");
                System.out.println("│        ¿QUÉ DESEA ORDENAR?         │");
                System.out.println("├────────────────────────────────────┤");
                System.out.println("│  1. Entrada                        │");
                System.out.println("│  2. Plato Principal                │");
                System.out.println("│  3. Bebida                         │");
                System.out.println("│  4. Postre                         │");
                System.out.println("│  5. Menú Completo                  │");
                System.out.println("│  6. Cambiar Tipo de Menú           │");
                System.out.println("│  0. Salir                          │");
                System.out.println("└────────────────────────────────────┘");
                System.out.print("Seleccione una opción: ");

                int option = readOption();

                switch (option) {
                        case 1:
                                System.out.println("\n--- ENTRADA ---");
                                orderStarter();
                                break;
                        case 2:
                                System.out.println("\n--- PLATO PRINCIPAL ---");
                                orderMainDish();
                                break;
                        case 3:
                                System.out.println("\n--- BEBIDA ---");
                                orderDrink();
                                break;
                        case 4:
                                System.out.println("\n--- POSTRE ---");
                                orderDessert();
                                break;
                        case 5:
                                orderCompleteMenu();
                                break;
                        case 6:
                                menu = null;
                                break;
                        case 0:
                                return false;
                        default:
                                System.out.println("\nOpción no válida. Intente de nuevo.");
                }

                return true;
        }

        /**
         * Reads an integer option from the user
         * 
         * @return The option selected or -1 if invalid
         */
        private static int readOption() {
                try {
                        return Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                        return -1;
                }
        }

        /**
         * Orders and serves the starter
         */
        private static void orderStarter() {
                Starter starter = menu.createStarter();
                starter.serve();
        }

        /**
         * Orders and serves the main dish
         */
        private static void orderMainDish() {
                MainDish mainDish = menu.createMainDish();
                mainDish.serve();
        }

        /**
         * Orders and serves the drink
         */
        private static void orderDrink() {
                Drink drink = menu.createDrink();
                drink.serve();
        }

        /**
         * Orders and serves the dessert
         */
        private static void orderDessert() {
                Dessert dessert = menu.createDessert();
                dessert.serve();
        }

        /**
         * Orders and serves the complete menu
         */
        private static void orderCompleteMenu() {
                System.out.println("\n========== MENÚ COMPLETO ==========\n");
                orderStarter();
                System.out.println();
                orderMainDish();
                System.out.println();
                orderDrink();
                System.out.println();
                orderDessert();
                System.out.println("\n===================================\n");
        }
}
