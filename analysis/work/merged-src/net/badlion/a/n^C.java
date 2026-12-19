package net.badlion.a;

class nC implements At.a {
   nC(nB var1) {
      this.Hi = var1;
   }

   @Override
   public void onClick() {
      this.Hi.close(true);
   }
}
