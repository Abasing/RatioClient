package net.badlion.a;

class xz implements At.a {
   xz(xw var1) {
      this.Sf = var1;
   }

   @Override
   public void onClick() {
      this.Sf.close();
      xw.a(this.Sf).update(false);
   }
}
