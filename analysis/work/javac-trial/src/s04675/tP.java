package net.badlion.a;

class tP implements At.a {
   tP(tO var1) {
      this.Op = var1;
   }

   @Override
   public void onClick() {
      this.Op.close();
   }
}
