package net.badlion.a;

class HY implements Runnable {
   HY(HX var1) {
      this.akb = var1;
   }

   @Override
   public void run() {
      db.minecraft.q(new HZ(this));
   }
}
