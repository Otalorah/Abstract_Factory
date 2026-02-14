package com.abstractfactory.products.vegetarian;

import com.abstractfactory.products.Dessert;

/**
 * Vegetarian Dessert implementation
 */
public class VegetarianDessert implements Dessert {

   @Override
   public String getName() {
      return "Tarta de Manzana";
   }

   @Override
   public String getDescription() {
      return "Tarta casera de manzana con canela y masa de hojaldre crujiente";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo postre vegetariano: " + getName());
      System.out.println("   " + getDescription());
   }
}
