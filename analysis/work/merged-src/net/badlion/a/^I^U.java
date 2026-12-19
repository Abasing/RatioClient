package net.badlion.a;

class IU implements Runnable {
   IU(IS var1) {
      this.ame = var1;
   }

   @Override
   public void run() {
      db.minecraft.q(new IV(this));
   }
}
