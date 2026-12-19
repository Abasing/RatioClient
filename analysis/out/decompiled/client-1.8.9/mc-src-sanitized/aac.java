public class aac extends zw {
   public aac() {
      this.c(1);
      this.a(yz.f);
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      if (!snowman.bA.d) {
         snowman.b--;
      }

      if (!snowman.D) {
         snowman.bk();
      }

      snowman.b(na.ad[zw.b(this)]);
      return snowman.b <= 0 ? new zx(zy.aw) : snowman;
   }

   @Override
   public int d(zx var1) {
      return 32;
   }

   @Override
   public aba e(zx var1) {
      return aba.c;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      snowman.a(snowman, this.d(snowman));
      return snowman;
   }
}
