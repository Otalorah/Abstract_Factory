package com.abstractfactory.products.vegetarian;

import com.abstractfactory.products.Drink;

/**
 * Vegetarian Drink implementation
 */
public class VegetarianDrink implements Drink {

   @Override
   public String getName() {
      return "Limonada de Hierbabuena";
   }

   @Override
   public String getDescription() {
      return "Limonada natural refrescante con hojas de hierbabuena fresca";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo bebida vegetariana: " + getName());
      System.out.println("   " + getDescription());
   }
}
