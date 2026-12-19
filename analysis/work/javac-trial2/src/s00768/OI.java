package net.badlion.a;

class OI implements Runnable {
   OI(OG var1) {
      this.aDX = var1;
   }

   @Override
   public void run() {
      this.aDX.Rz();
   }
}
