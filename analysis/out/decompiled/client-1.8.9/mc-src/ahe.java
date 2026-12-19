import java.util.Random;

public class ahe extends afh implements afj {
   public static final amk a = amk.a("snowy");

   protected ahe() {
      super(arm.b);
      this.j(this.M.b().a(a, false));
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      afh ☃ = ☃.p(☃.a()).c();
      return ☃.a(a, ☃ == afi.aJ || ☃ == afi.aH);
   }

   @Override
   public int H() {
      return adl.a(0.5, 1.0);
   }

   @Override
   public int h(alz var1) {
      return this.H();
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return aea.a(☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.l(☃.a()) < 4 && ☃.p(☃.a()).c().p() > 2) {
            ☃.a(☃, afi.d.Q());
         } else {
            if (☃.l(☃.a()) >= 9) {
               for (int ☃ = 0; ☃ < 4; ☃++) {
                  cj ☃x = ☃.a(☃.nextInt(3) - 1, ☃.nextInt(5) - 3, ☃.nextInt(3) - 1);
                  afh ☃xx = ☃.p(☃x.a()).c();
                  alz ☃xxx = ☃.p(☃x);
                  if (☃xxx.c() == afi.d && ☃xxx.b(agf.a) == agf.a.a && ☃.l(☃x.a()) >= 4 && ☃xx.p() <= 2) {
                     ☃.a(☃x, afi.c.Q());
                  }
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      cj ☃ = ☃.a();

      label38:
      for (int ☃x = 0; ☃x < 128; ☃x++) {
         cj ☃xx = ☃;

         for (int ☃xxx = 0; ☃xxx < ☃x / 16; ☃xxx++) {
            ☃xx = ☃xx.a(☃.nextInt(3) - 1, (☃.nextInt(3) - 1) * ☃.nextInt(3) / 2, ☃.nextInt(3) - 1);
            if (☃.p(☃xx.b()).c() != afi.c || ☃.p(☃xx).c().v()) {
               continue label38;
            }
         }

         if (☃.p(☃xx).c().J == arm.a) {
            if (☃.nextInt(8) == 0) {
               agw.a ☃xxxx = ☃.b(☃xx).a(☃, ☃xx);
               agw ☃xxxxx = ☃xxxx.a().a();
               alz ☃xxxxxx = ☃xxxxx.Q().a(☃xxxxx.n(), ☃xxxx);
               if (☃xxxxx.f(☃, ☃xx, ☃xxxxxx)) {
                  ☃.a(☃xx, ☃xxxxxx, 3);
               }
            } else {
               alz ☃xxxx = afi.H.Q().a(akc.a, akc.a.b);
               if (afi.H.f(☃, ☃xx, ☃xxxx)) {
                  ☃.a(☃xx, ☃xxxx, 3);
               }
            }
         }
      }
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
