package net.badlion.a;

class CU implements At.a {
   CU(CR var1) {
      this.abJ = var1;
   }

   @Override
   public void onClick() {
      CR.a(this.abJ, true);
   }
}
