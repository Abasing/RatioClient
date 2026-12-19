package net.badlion.a;

class pS implements Runnable {
   pS(pR var1) {
      this.KO = var1;
   }

   @Override
   public void run() {
      pL.b(this.KO.KM).Rx().m(this.KO.KN.getUuid());
   }
}
