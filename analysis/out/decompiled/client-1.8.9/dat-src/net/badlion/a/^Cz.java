package net.badlion.a;

public class Cz<T extends Cz<T>> extends zu<T> {
   Runnable abe;

   public Cz(Runnable var1) {
      this.abe = var1;
   }

   @Override
   public void nQ() {
      super.nQ();
      if (this.abe != null) {
         this.abe.run();
      }
   }
}
