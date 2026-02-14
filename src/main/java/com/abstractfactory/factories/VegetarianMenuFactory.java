package com.abstractfactory.factories;

import com.abstractfactory.products.Dessert;
import com.abstractfactory.products.Drink;
import com.abstractfactory.products.MainDish;
import com.abstractfactory.products.Starter;
import com.abstractfactory.products.vegetarian.VegetarianDessert;
import com.abstractfactory.products.vegetarian.VegetarianDrink;
import com.abstractfactory.products.vegetarian.VegetarianMainDish;
import com.abstractfactory.products.vegetarian.VegetarianStarter;

/**
 * Concrete Factory for creating Vegetarian menu items
 * Creates a family of vegetarian products that belong together
 */
public class VegetarianMenuFactory implements MenuFactory {

   @Override
   public Starter createStarter() {
      return new VegetarianStarter();
   }

   @Override
   public MainDish createMainDish() {
      return new VegetarianMainDish();
   }

   @Override
   public Drink createDrink() {
      return new VegetarianDrink();
   }

   @Override
   public Dessert createDessert() {
      return new VegetarianDessert();
   }
}
