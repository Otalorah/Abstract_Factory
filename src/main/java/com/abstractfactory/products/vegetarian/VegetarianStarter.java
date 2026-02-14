package com.abstractfactory.products.vegetarian;

import com.abstractfactory.products.Starter;

/**
 * Vegetarian Starter implementation
 */
public class VegetarianStarter implements Starter {

   @Override
   public String getName() {
      return "Bruschetta de Tomate y Albahaca";
   }

   @Override
   public String getDescription() {
      return "Pan tostado con tomates frescos, albahaca, ajo y aceite de oliva extra virgen";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo entrada vegetariana: " + getName());
      System.out.println("   " + getDescription());
   }
}
