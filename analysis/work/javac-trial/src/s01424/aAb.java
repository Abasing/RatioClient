package net.badlion.a;

class aAb implements Runnable {
   aAb(aAa var1, String var2) {
      this.cpL = var1;
      this.cpK = var2;
   }

   @Override
   public void run() {
      aAa.a(this.cpL, this.cpK);
   }
}
