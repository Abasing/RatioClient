public class zb extends zw {
   private afh a;

   public zb(afh var1) {
      this.a = snowman;
      this.a(yz.d);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman != cq.b) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         afh snowmanx = snowman.c();
         if (!snowmanx.a(snowman, snowman)) {
            snowman = snowman.a(snowman);
         }

         if (!snowman.a(snowman, snowman, snowman)) {
            return false;
         } else if (!this.a.d(snowman, snowman)) {
            return false;
         } else {
            a(snowman, snowman, cq.a((double)snowman.y), this.a);
            snowman.b--;
            return true;
         }
      }
   }

   public static void a(adm var0, cj var1, cq var2, afh var3) {
      cj snowman = snowman.a(snowman.e());
      cj snowmanx = snowman.a(snowman.f());
      int snowmanxx = (snowman.p(snowmanx).c().v() ? 1 : 0) + (snowman.p(snowmanx.a()).c().v() ? 1 : 0);
      int snowmanxxx = (snowman.p(snowman).c().v() ? 1 : 0) + (snowman.p(snowman.a()).c().v() ? 1 : 0);
      boolean snowmanxxxx = snowman.p(snowmanx).c() == snowman || snowman.p(snowmanx.a()).c() == snowman;
      boolean snowmanxxxxx = snowman.p(snowman).c() == snowman || snowman.p(snowman.a()).c() == snowman;
      boolean snowmanxxxxxx = false;
      if (snowmanxxxx && !snowmanxxxxx || snowmanxxx > snowmanxx) {
         snowmanxxxxxx = true;
      }

      cj snowmanxxxxxxx = snowman.a();
      alz snowmanxxxxxxxx = snowman.Q().a(agh.a, snowman).a(agh.N, snowmanxxxxxx ? agh.b.b : agh.b.a);
      snowman.a(snowman, snowmanxxxxxxxx.a(agh.P, agh.a.b), 2);
      snowman.a(snowmanxxxxxxx, snowmanxxxxxxxx.a(agh.P, agh.a.a), 2);
      snowman.c(snowman, snowman);
      snowman.c(snowmanxxxxxxx, snowman);
   }
}
