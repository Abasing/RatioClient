public class zq extends zw {
   public zq() {
      this.d(64);
      this.c(1);
      this.a(yz.i);
   }

   @Override
   public boolean w_() {
      return true;
   }

   @Override
   public boolean e() {
      return true;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (snowman.bG != null) {
         int snowman = snowman.bG.l();
         snowman.a(snowman, snowman);
         snowman.bw();
      } else {
         snowman.a((pk)snowman, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
         if (!snowman.D) {
            snowman.d(new ur(snowman, snowman));
         }

         snowman.bw();
         snowman.b(na.ad[zw.b(this)]);
      }

      return snowman;
   }

   @Override
   public boolean f_(zx var1) {
      return super.f_(snowman);
   }

   @Override
   public int b() {
      return 1;
   }
}
