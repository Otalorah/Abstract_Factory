package com.abstractfactory.factories;

import com.abstractfactory.products.Drink;
import com.abstractfactory.products.Starter;
import com.abstractfactory.products.Dessert;
import com.abstractfactory.products.MainDish;

/**
 * Abstract Factory interface for creating menu items
 * Each concrete factory will create a family of related products (same menu
 * type)
 */
public interface MenuFactory {

   /**
    * Creates a Starter (Entrada) for the menu
    * 
    * @return Starter product
    */
   Starter createStarter();

   /**
    * Creates a MainDish (Plato Principal) for the menu
    * 
    * @return MainDish product
    */
   MainDish createMainDish();

   /**
    * Creates a Drink (Bebida) for the menu
    * 
    * @return Drink product
    */
   Drink createDrink();

   /**
    * Creates a Dessert (Postre) for the menu
    * 
    * @return Dessert product
    */
   Dessert createDessert();
}
