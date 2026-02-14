package com.abstractfactory.products.healthy;

import com.abstractfactory.products.Dessert;

/**
 * Healthy Dessert implementation
 */
public class HealthyDessert implements Dessert {

   @Override
   public String getName() {
      return "Yogur con Frutas Frescas";
   }

   @Override
   public String getDescription() {
      return "Yogur griego natural con miel, nueces y frutas de temporada";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo postre saludable: " + getName());
      System.out.println("   " + getDescription());
   }
}
