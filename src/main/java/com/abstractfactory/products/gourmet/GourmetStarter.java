package com.abstractfactory.products.gourmet;

import com.abstractfactory.products.Starter;

/**
 * Gourmet Starter implementation
 */
public class GourmetStarter implements Starter {

   @Override
   public String getName() {
      return "Carpaccio de Res con Parmesano";
   }

   @Override
   public String getDescription() {
      return "Finas láminas de res cruda marinada con aceite de trufa, alcaparras y virutas de parmesano";
   }

   @Override
   public void serve() {
      System.out.println("Sirviendo entrada gourmet: " + getName());
      System.out.println("   " + getDescription());
   }
}
