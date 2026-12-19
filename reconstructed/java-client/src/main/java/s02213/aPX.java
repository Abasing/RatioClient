package net.badlion.a;
import mc.*;
import mc.auk;


public class aPX implements Wx {
   private final auk cWl;

   public aPX(auk var1) {
      this.cWl = var1;
   }

   @Override
   public String getDisplayName() {
      return this.cWl.d();
   }

   @Override
   public Xl agi() {
      return net.badlion.clientcommon.util.ab.mr(this.getDisplayName());
   }

   auk bJA() {
      return this.cWl;
   }
}
