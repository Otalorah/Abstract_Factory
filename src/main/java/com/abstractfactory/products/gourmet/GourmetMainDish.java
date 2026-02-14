package com.abstractfactory.products.gourmet;

import com.abstractfactory.products.MainDish;

/**
 * Gourmet MainDish implementation
 */
public class GourmetMainDish implements MainDish {

   @Override
   public String getName() {
      return "Filet Mignon con Salsa de Vino Tinto";
   }

   @Override
   public String getDescription() {
      return "Medallón de res premium cocinado a la perfección con reducción de vino tinto y puré de papas trufado";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo plato principal gourmet: " + getName());
      System.out.println("   " + getDescription());
   }
}
