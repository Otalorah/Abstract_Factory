package com.abstractfactory.products.gourmet;

import com.abstractfactory.products.Drink;

/**
 * Gourmet Drink implementation
 */
public class GourmetDrink implements Drink {

   @Override
   public String getName() {
      return "Vino Tinto Reserva";
   }

   @Override
   public String getDescription() {
      return "Copa de vino tinto reserva añejado en barrica de roble francés";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo bebida gourmet: " + getName());
      System.out.println("   " + getDescription());
   }
}
