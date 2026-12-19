import java.util.Random;

public class afz extends afm implements afj {
   public static final amn a = amn.a("age", 0, 7);

   protected afz() {
      this.j(this.M.b().a(a, 0));
      this.a(true);
      float ☃ = 0.5F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.25F, 0.5F + ☃);
      this.a(null);
      this.c(0.0F);
      this.a(h);
      this.K();
   }

   @Override
   protected boolean c(afh var1) {
      return ☃ == afi.ak;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(☃, ☃, ☃, ☃);
      if (☃.l(☃.a()) >= 9) {
         int ☃ = ☃.b(a);
         if (☃ < 7) {
            float ☃x = a(this, ☃, ☃);
            if (☃.nextInt((int)(25.0F / ☃x) + 1) == 0) {
               ☃.a(☃, ☃.a(a, ☃ + 1), 2);
            }
         }
      }
   }

   public void g(adm var1, cj var2, alz var3) {
      int ☃ = ☃.b(a) + ns.a(☃.s, 2, 5);
      if (☃ > 7) {
         ☃ = 7;
      }

      ☃.a(☃, ☃.a(a, ☃), 2);
   }

   protected static float a(afh var0, adm var1, cj var2) {
      float ☃ = 1.0F;
      cj ☃x = ☃.b();

      for (int ☃xx = -1; ☃xx <= 1; ☃xx++) {
         for (int ☃xxx = -1; ☃xxx <= 1; ☃xxx++) {
            float ☃xxxx = 0.0F;
            alz ☃xxxxx = ☃.p(☃x.a(☃xx, 0, ☃xxx));
            if (☃xxxxx.c() == afi.ak) {
               ☃xxxx = 1.0F;
               if (☃xxxxx.b(ags.a) > 0) {
                  ☃xxxx = 3.0F;
               }
            }

            if (☃xx != 0 || ☃xxx != 0) {
               ☃xxxx /= 4.0F;
            }

            ☃ += ☃xxxx;
         }
      }

      cj ☃xx = ☃.c();
      cj ☃xxx = ☃.d();
      cj ☃xxxxxx = ☃.e();
      cj ☃xxxxxxx = ☃.f();
      boolean ☃xxxxxxxx = ☃ == ☃.p(☃xxxxxx).c() || ☃ == ☃.p(☃xxxxxxx).c();
      boolean ☃xxxxxxxxx = ☃ == ☃.p(☃xx).c() || ☃ == ☃.p(☃xxx).c();
      if (☃xxxxxxxx && ☃xxxxxxxxx) {
         ☃ /= 2.0F;
      } else {
         boolean ☃xxxxxxxxxx = ☃ == ☃.p(☃xxxxxx.c()).c() || ☃ == ☃.p(☃xxxxxxx.c()).c() || ☃ == ☃.p(☃xxxxxxx.d()).c() || ☃ == ☃.p(☃xxxxxx.d()).c();
         if (☃xxxxxxxxxx) {
            ☃ /= 2.0F;
         }
      }

      return ☃;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      return (☃.k(☃) >= 8 || ☃.i(☃)) && this.c(☃.p(☃.b()).c());
   }

   protected zw l() {
      return zy.N;
   }

   protected zw n() {
      return zy.O;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(☃, ☃, ☃, ☃, 0);
      if (!☃.D) {
         int ☃ = ☃.b(a);
         if (☃ >= 7) {
            int ☃x = 3 + ☃;

            for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
               if (☃.s.nextInt(15) <= ☃) {
                  a(☃, ☃, new zx(this.l(), 1, 0));
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return ☃.b(a) == 7 ? this.n() : this.l();
   }

   @Override
   public zw c(adm var1, cj var2) {
      return this.l();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return ☃.b(a) < 7;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.g(☃, ☃, ☃);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
