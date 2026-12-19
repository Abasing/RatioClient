public class zl extends zw {
   public zl() {
      this.a(yz.f);
   }

   @Override
   public boolean f(zx var1) {
      return true;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (!snowman.bA.d) {
         snowman.b--;
      }

      snowman.a((pk)snowman, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
      if (!snowman.D) {
         snowman.d(new xb(snowman, snowman));
      }

      snowman.b(na.ad[zw.b(this)]);
      return snowman;
   }
}
