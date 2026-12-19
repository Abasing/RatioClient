package net.badlion.a;

class tY implements At.a {
   tY(tX var1) {
      this.Ov = var1;
   }

   @Override
   public void onClick() {
      tX.a(this.Ov, true);
      this.Ov.close();
   }
}
