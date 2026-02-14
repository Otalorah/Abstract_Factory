package com.abstractfactory.factories;

import com.abstractfactory.products.Dessert;
import com.abstractfactory.products.Drink;
import com.abstractfactory.products.MainDish;
import com.abstractfactory.products.Starter;
import com.abstractfactory.products.healthy.HealthyDessert;
import com.abstractfactory.products.healthy.HealthyDrink;
import com.abstractfactory.products.healthy.HealthyMainDish;
import com.abstractfactory.products.healthy.HealthyStarter;

/**
 * Concrete Factory for creating Healthy menu items
 * Creates a family of healthy products that belong together
 */
public class HealthyMenuFactory implements MenuFactory {

   @Override
   public Starter createStarter() {
      return new HealthyStarter();
   }

   @Override
   public MainDish createMainDish() {
      return new HealthyMainDish();
   }

   @Override
   public Drink createDrink() {
      return new HealthyDrink();
   }

   @Override
   public Dessert createDessert() {
      return new HealthyDessert();
   }
}
