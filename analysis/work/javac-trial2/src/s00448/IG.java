package net.badlion.a;

class IG implements At.a {
   IG(IB var1, int var2) {
      this.alj = var1;
      this.LC = var2;
   }

   @Override
   public void onClick() {
      this.alj.bt(this.LC);
   }
}
