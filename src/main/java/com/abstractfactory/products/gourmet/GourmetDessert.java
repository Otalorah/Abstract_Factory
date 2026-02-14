package com.abstractfactory.products.gourmet;

import com.abstractfactory.products.Dessert;

/**
 * Gourmet Dessert implementation
 */
public class GourmetDessert implements Dessert {

   @Override
   public String getName() {
      return "Soufflé de Chocolate Belga";
   }

   @Override
   public String getDescription() {
      return "Soufflé de chocolate belga caliente con centro fundido y helado de vainilla de Madagascar";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo postre gourmet: " + getName());
      System.out.println("   " + getDescription());
   }
}
