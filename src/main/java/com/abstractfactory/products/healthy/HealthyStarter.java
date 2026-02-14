package com.abstractfactory.products.healthy;

import com.abstractfactory.products.Starter;

/**
 * Healthy Starter implementation
 */
public class HealthyStarter implements Starter {

   @Override
   public String getName() {
      return "Ensalada Mediterránea";
   }

   @Override
   public String getDescription() {
      return "Ensalada fresca con tomates cherry, pepino, aceitunas y queso feta bajo en grasa";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo entrada saludable: " + getName());
      System.out.println("   " + getDescription());
   }
}
