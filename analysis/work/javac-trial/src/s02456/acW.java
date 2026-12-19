package net.badlion.a;

class acW implements Runnable {
   acW(acT var1, acK var2) {
      this.aWK = var1;
      this.aWI = var2;
   }

   @Override
   public void run() {
      this.aWI.logout();
   }
}
