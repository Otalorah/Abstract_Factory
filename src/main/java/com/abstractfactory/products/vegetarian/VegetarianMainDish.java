package com.abstractfactory.products.vegetarian;

import com.abstractfactory.products.MainDish;

/**
 * Vegetarian MainDish implementation
 */
public class VegetarianMainDish implements MainDish {

   @Override
   public String getName() {
      return "Risotto de Champiñones";
   }

   @Override
   public String getDescription() {
      return "Arroz arborio cremoso con variedad de champiñones, parmesano y trufa";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo plato principal vegetariano: " + getName());
      System.out.println("   " + getDescription());
   }
}
