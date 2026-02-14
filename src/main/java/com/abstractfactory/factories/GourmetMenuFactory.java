package com.abstractfactory.factories;

import com.abstractfactory.products.Dessert;
import com.abstractfactory.products.Drink;
import com.abstractfactory.products.MainDish;
import com.abstractfactory.products.Starter;
import com.abstractfactory.products.gourmet.GourmetDessert;
import com.abstractfactory.products.gourmet.GourmetDrink;
import com.abstractfactory.products.gourmet.GourmetMainDish;
import com.abstractfactory.products.gourmet.GourmetStarter;

/**
 * Concrete Factory for creating Gourmet menu items
 * Creates a family of gourmet products that belong together
 */
public class GourmetMenuFactory implements MenuFactory {

   @Override
   public Starter createStarter() {
      return new GourmetStarter();
   }

   @Override
   public MainDish createMainDish() {
      return new GourmetMainDish();
   }

   @Override
   public Drink createDrink() {
      return new GourmetDrink();
   }

   @Override
   public Dessert createDessert() {
      return new GourmetDessert();
   }
}
