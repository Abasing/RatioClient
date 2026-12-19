public class zh extends yy {
   protected zh() {
      this.a(yz.f);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      zx snowman = new zx(zy.bd, 1, snowman.b("map"));
      String snowmanx = "map_" + snowman.i();
      atg snowmanxx = new atg(snowmanx);
      snowman.a(snowmanx, snowmanxx);
      snowmanxx.e = 0;
      snowmanxx.a(snowman.s, snowman.u, snowmanxx.e);
      snowmanxx.d = (byte)snowman.t.q();
      snowmanxx.c();
      snowman.b--;
      if (snowman.b <= 0) {
         return snowman;
      } else {
         if (!snowman.bi.a(snowman.k())) {
            snowman.a(snowman, false);
         }

         snowman.b(na.ad[zw.b(this)]);
         return snowman;
      }
   }
}
