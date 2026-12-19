import java.util.List;
import java.util.Random;

public class ajj extends afm implements afj {
   public static final amm<aio.a> a = amm.a("type", aio.a.class);
   public static final amn b = amn.a("stage", 0, 1);

   protected ajj() {
      this.j(this.M.b().a(a, aio.a.a).a(b, 0));
      float ☃ = 0.4F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, ☃ * 2.0F, 0.5F + ☃);
      this.a(yz.c);
   }

   @Override
   public String f() {
      return di.a(this.a() + "." + aio.a.a.d() + ".name");
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         super.b(☃, ☃, ☃, ☃);
         if (☃.l(☃.a()) >= 9 && ☃.nextInt(7) == 0) {
            this.d(☃, ☃, ☃, ☃);
         }
      }
   }

   public void d(adm var1, cj var2, alz var3, Random var4) {
      if (☃.b(b) == 0) {
         ☃.a(☃, ☃.a(b), 4);
      } else {
         this.e(☃, ☃, ☃, ☃);
      }
   }

   public void e(adm var1, cj var2, alz var3, Random var4) {
      aot ☃ = (aot)(☃.nextInt(10) == 0 ? new aoi(true) : new apv(true));
      int ☃x = 0;
      int ☃xx = 0;
      boolean ☃xxx = false;
      switch ((aio.a)☃.b(a)) {
         case b:
            label68:
            for (☃x = 0; ☃x >= -1; ☃x--) {
               for (☃xx = 0; ☃xx >= -1; ☃xx--) {
                  if (this.a(☃, ☃, ☃x, ☃xx, aio.a.b)) {
                     ☃ = new apf(false, ☃.nextBoolean());
                     ☃xxx = true;
                     break label68;
                  }
               }
            }

            if (!☃xxx) {
               ☃xx = 0;
               ☃x = 0;
               ☃ = new aps(true);
            }
            break;
         case c:
            ☃ = new aoj(true, false);
            break;
         case d:
            alz ☃xxxx = afi.r.Q().a(ail.b, aio.a.d);
            alz ☃xxxxx = afi.t.Q().a(aik.Q, aio.a.d).a(ahs.b, false);

            label82:
            for (☃x = 0; ☃x >= -1; ☃x--) {
               for (☃xx = 0; ☃xx >= -1; ☃xx--) {
                  if (this.a(☃, ☃, ☃x, ☃xx, aio.a.d)) {
                     ☃ = new ape(true, 10, 20, ☃xxxx, ☃xxxxx);
                     ☃xxx = true;
                     break label82;
                  }
               }
            }

            if (!☃xxx) {
               ☃xx = 0;
               ☃x = 0;
               ☃ = new apv(true, 4 + ☃.nextInt(7), ☃xxxx, ☃xxxxx, false);
            }
            break;
         case e:
            ☃ = new app(true);
            break;
         case f:
            label96:
            for (☃x = 0; ☃x >= -1; ☃x--) {
               for (☃xx = 0; ☃xx >= -1; ☃xx--) {
                  if (this.a(☃, ☃, ☃x, ☃xx, aio.a.f)) {
                     ☃ = new apn(true);
                     ☃xxx = true;
                     break label96;
                  }
               }
            }

            if (!☃xxx) {
               return;
            }
         case a:
      }

      alz ☃ = afi.a.Q();
      if (☃xxx) {
         ☃.a(☃.a(☃x, 0, ☃xx), ☃, 4);
         ☃.a(☃.a(☃x + 1, 0, ☃xx), ☃, 4);
         ☃.a(☃.a(☃x, 0, ☃xx + 1), ☃, 4);
         ☃.a(☃.a(☃x + 1, 0, ☃xx + 1), ☃, 4);
      } else {
         ☃.a(☃, ☃, 4);
      }

      if (!☃.b(☃, ☃, ☃.a(☃x, 0, ☃xx))) {
         if (☃xxx) {
            ☃.a(☃.a(☃x, 0, ☃xx), ☃, 4);
            ☃.a(☃.a(☃x + 1, 0, ☃xx), ☃, 4);
            ☃.a(☃.a(☃x, 0, ☃xx + 1), ☃, 4);
            ☃.a(☃.a(☃x + 1, 0, ☃xx + 1), ☃, 4);
         } else {
            ☃.a(☃, ☃, 4);
         }
      }
   }

   private boolean a(adm var1, cj var2, int var3, int var4, aio.a var5) {
      return this.a(☃, ☃.a(☃, 0, ☃), ☃) && this.a(☃, ☃.a(☃ + 1, 0, ☃), ☃) && this.a(☃, ☃.a(☃, 0, ☃ + 1), ☃) && this.a(☃, ☃.a(☃ + 1, 0, ☃ + 1), ☃);
   }

   public boolean a(adm var1, cj var2, aio.a var3) {
      alz ☃ = ☃.p(☃);
      return ☃.c() == this && ☃.b(a) == ☃;
   }

   @Override
   public int a(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aio.a ☃ : aio.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return ☃.s.nextFloat() < 0.45;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.d(☃, ☃, ☃, ☃);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aio.a.a(☃ & 7)).a(b, (☃ & 8) >> 3);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      return ☃ | ☃.b(b) << 3;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
