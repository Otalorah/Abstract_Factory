package com.abstractfactory.products.healthy;

import com.abstractfactory.products.Drink;

/**
 * Healthy Drink implementation
 */
public class HealthyDrink implements Drink {

   @Override
   public String getName() {
      return "Smoothie de Frutas";
   }

   @Override
   public String getDescription() {
      return "Batido natural de fresa, plátano y espinaca sin azúcar añadido";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo bebida saludable: " + getName());
      System.out.println("   " + getDescription());
   }
}
