public class aad extends zw {
   private static final cr a = new cn() {
      private final cn b = new cn();

      @Override
      public zx b(ck var1, zx var2) {
         cq ☃ = agg.b(☃.f());
         adm ☃x = ☃.i();
         double ☃xx = ☃.a() + ☃.g() * 1.125;
         double ☃xxx = Math.floor(☃.b()) + ☃.h();
         double ☃xxxx = ☃.c() + ☃.i() * 1.125;
         cj ☃xxxxx = ☃.d().a(☃);
         alz ☃xxxxxx = ☃x.p(☃xxxxx);
         afe.b ☃xxxxxxx = ☃xxxxxx.c() instanceof afe ? ☃xxxxxx.b(((afe)☃xxxxxx.c()).n()) : afe.b.a;
         double ☃xxxxxxxx;
         if (afe.d(☃xxxxxx)) {
            if (☃xxxxxxx.c()) {
               ☃xxxxxxxx = 0.6;
            } else {
               ☃xxxxxxxx = 0.1;
            }
         } else {
            if (☃xxxxxx.c().t() != arm.a || !afe.d(☃x.p(☃xxxxx.b()))) {
               return this.b.a(☃, ☃);
            }

            alz ☃xxxxxxxxx = ☃x.p(☃xxxxx.b());
            afe.b ☃xxxxxxxxxx = ☃xxxxxxxxx.c() instanceof afe ? ☃xxxxxxxxx.b(((afe)☃xxxxxxxxx.c()).n()) : afe.b.a;
            if (☃ != cq.a && ☃xxxxxxxxxx.c()) {
               ☃xxxxxxxx = -0.4;
            } else {
               ☃xxxxxxxx = -0.9;
            }
         }

         va ☃xxxxxxxxx = va.a(☃x, ☃xx, ☃xxx + ☃xxxxxxxx, ☃xxxx, ((aad)☃.b()).b);
         if (☃.s()) {
            ☃xxxxxxxxx.a(☃.q());
         }

         ☃x.d(☃xxxxxxxxx);
         ☃.a(1);
         return ☃;
      }

      @Override
      protected void a(ck var1) {
         ☃.i().b(1000, ☃.d(), 0);
      }
   };
   private final va.a b;

   public aad(va.a var1) {
      this.h = 1;
      this.b = ☃;
      this.a(yz.e);
      agg.N.a(this, a);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz ☃ = ☃.p(☃);
      if (afe.d(☃)) {
         if (!☃.D) {
            afe.b ☃x = ☃.c() instanceof afe ? ☃.b(((afe)☃.c()).n()) : afe.b.a;
            double ☃xx = 0.0;
            if (☃x.c()) {
               ☃xx = 0.5;
            }

            va ☃xxx = va.a(☃, ☃.n() + 0.5, ☃.o() + 0.0625 + ☃xx, ☃.p() + 0.5, this.b);
            if (☃.s()) {
               ☃xxx.a(☃.q());
            }

            ☃.d(☃xxx);
         }

         ☃.b--;
         return true;
      } else {
         return false;
      }
   }
}
