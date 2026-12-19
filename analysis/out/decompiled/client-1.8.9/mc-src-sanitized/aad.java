public class aad extends zw {
   private static final cr a = new cn() {
      private final cn b = new cn();

      @Override
      public zx b(ck var1, zx var2) {
         cq snowman = agg.b(snowman.f());
         adm snowmanx = snowman.i();
         double snowmanxx = snowman.a() + snowman.g() * 1.125;
         double snowmanxxx = Math.floor(snowman.b()) + snowman.h();
         double snowmanxxxx = snowman.c() + snowman.i() * 1.125;
         cj snowmanxxxxx = snowman.d().a(snowman);
         alz snowmanxxxxxx = snowmanx.p(snowmanxxxxx);
         afe.b snowmanxxxxxxx = snowmanxxxxxx.c() instanceof afe ? snowmanxxxxxx.b(((afe)snowmanxxxxxx.c()).n()) : afe.b.a;
         double snowmanxxxxxxxx;
         if (afe.d(snowmanxxxxxx)) {
            if (snowmanxxxxxxx.c()) {
               snowmanxxxxxxxx = 0.6;
            } else {
               snowmanxxxxxxxx = 0.1;
            }
         } else {
            if (snowmanxxxxxx.c().t() != arm.a || !afe.d(snowmanx.p(snowmanxxxxx.b()))) {
               return this.b.a(snowman, snowman);
            }

            alz snowmanxxxxxxxxx = snowmanx.p(snowmanxxxxx.b());
            afe.b snowmanxxxxxxxxxx = snowmanxxxxxxxxx.c() instanceof afe ? snowmanxxxxxxxxx.b(((afe)snowmanxxxxxxxxx.c()).n()) : afe.b.a;
            if (snowman != cq.a && snowmanxxxxxxxxxx.c()) {
               snowmanxxxxxxxx = -0.4;
            } else {
               snowmanxxxxxxxx = -0.9;
            }
         }

         va snowmanxxxxxxxxx = va.a(snowmanx, snowmanxx, snowmanxxx + snowmanxxxxxxxx, snowmanxxxx, ((aad)snowman.b()).b);
         if (snowman.s()) {
            snowmanxxxxxxxxx.a(snowman.q());
         }

         snowmanx.d(snowmanxxxxxxxxx);
         snowman.a(1);
         return snowman;
      }

      @Override
      protected void a(ck var1) {
         snowman.i().b(1000, snowman.d(), 0);
      }
   };
   private final va.a b;

   public aad(va.a var1) {
      this.h = 1;
      this.b = snowman;
      this.a(yz.e);
      agg.N.a(this, a);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz snowman = snowman.p(snowman);
      if (afe.d(snowman)) {
         if (!snowman.D) {
            afe.b snowmanx = snowman.c() instanceof afe ? snowman.b(((afe)snowman.c()).n()) : afe.b.a;
            double snowmanxx = 0.0;
            if (snowmanx.c()) {
               snowmanxx = 0.5;
            }

            va snowmanxxx = va.a(snowman, snowman.n() + 0.5, snowman.o() + 0.0625 + snowmanxx, snowman.p() + 0.5, this.b);
            if (snowman.s()) {
               snowmanxxx.a(snowman.q());
            }

            snowman.d(snowmanxxx);
         }

         snowman.b--;
         return true;
      } else {
         return false;
      }
   }
}
