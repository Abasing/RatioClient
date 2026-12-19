package net.badlion.a;

class vp implements Runnable {
   vp(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void run() {
      uT.g(this.PZ);
      this.PZ.xf();
      uT.h(this.PZ);
   }
}
