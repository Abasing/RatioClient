package net.badlion.a;

class PG implements Runnable {
   PG(PF var1) {
      this.aGj = var1;
   }

   @Override
   public void run() {
      PF.a(this.aGj);
   }
}
