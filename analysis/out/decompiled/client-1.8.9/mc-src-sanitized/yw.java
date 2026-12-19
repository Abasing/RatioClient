public class yw extends zw {
   public yw() {
      this.a(yz.e);
      this.c(1);
      this.d(25);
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
      if (snowman.au() && snowman.m instanceof tt) {
         tt snowman = (tt)snowman.m;
         if (snowman.cm().h() && snowman.j() - snowman.i() >= 7) {
            snowman.cm().g();
            snowman.a(7, snowman);
            if (snowman.b == 0) {
               zx snowmanx = new zx(zy.aR);
               snowmanx.d(snowman.o());
               return snowmanx;
            }
         }
      }

      snowman.b(na.ad[zw.b(this)]);
      return snowman;
   }
}
