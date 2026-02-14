package com.abstractfactory.products.healthy;

import com.abstractfactory.products.MainDish;

/**
 * Healthy MainDish implementation
 */
public class HealthyMainDish implements MainDish {

   @Override
   public String getName() {
      return "Salmón a la Plancha con Vegetales";
   }

   @Override
   public String getDescription() {
      return "Filete de salmón a la plancha acompañado de brócoli al vapor y quinoa";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo plato principal saludable: " + getName());
      System.out.println("   " + getDescription());
   }
}
