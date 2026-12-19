import java.util.Random;

public class apf extends apg {
   private static final alz e = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz f = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);
   private static final alz g = afi.d.Q().a(agf.a, agf.a.c);
   private boolean h;

   public apf(boolean var1, boolean var2) {
      super(☃, 13, 15, e, f);
      this.h = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = this.a(☃);
      if (!this.a(☃, ☃, ☃, ☃)) {
         return false;
      } else {
         this.a(☃, ☃.n(), ☃.p(), ☃.o() + ☃, 0, ☃);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            afh ☃xx = ☃.p(☃.b(☃x)).c();
            if (☃xx.t() == arm.a || ☃xx.t() == arm.j) {
               this.a(☃, ☃.b(☃x), this.b);
            }

            if (☃x < ☃ - 1) {
               ☃xx = ☃.p(☃.a(1, ☃x, 0)).c();
               if (☃xx.t() == arm.a || ☃xx.t() == arm.j) {
                  this.a(☃, ☃.a(1, ☃x, 0), this.b);
               }

               ☃xx = ☃.p(☃.a(1, ☃x, 1)).c();
               if (☃xx.t() == arm.a || ☃xx.t() == arm.j) {
                  this.a(☃, ☃.a(1, ☃x, 1), this.b);
               }

               ☃xx = ☃.p(☃.a(0, ☃x, 1)).c();
               if (☃xx.t() == arm.a || ☃xx.t() == arm.j) {
                  this.a(☃, ☃.a(0, ☃x, 1), this.b);
               }
            }
         }

         return true;
      }
   }

   private void a(adm var1, int var2, int var3, int var4, int var5, Random var6) {
      int ☃ = ☃.nextInt(5) + (this.h ? this.a : 3);
      int ☃x = 0;

      for (int ☃xx = ☃ - ☃; ☃xx <= ☃; ☃xx++) {
         int ☃xxx = ☃ - ☃xx;
         int ☃xxxx = ☃ + ns.d((float)☃xxx / ☃ * 3.5F);
         this.a(☃, new cj(☃, ☃xx, ☃), ☃xxxx + (☃xxx > 0 && ☃xxxx == ☃x && (☃xx & 1) == 0 ? 1 : 0));
         ☃x = ☃xxxx;
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      this.b(☃, ☃.e().c());
      this.b(☃, ☃.g(2).c());
      this.b(☃, ☃.e().e(2));
      this.b(☃, ☃.g(2).e(2));

      for (int ☃ = 0; ☃ < 5; ☃++) {
         int ☃x = ☃.nextInt(64);
         int ☃xx = ☃x % 8;
         int ☃xxx = ☃x / 8;
         if (☃xx == 0 || ☃xx == 7 || ☃xxx == 0 || ☃xxx == 7) {
            this.b(☃, ☃.a(-3 + ☃xx, 0, -3 + ☃xxx));
         }
      }
   }

   private void b(adm var1, cj var2) {
      for (int ☃ = -2; ☃ <= 2; ☃++) {
         for (int ☃x = -2; ☃x <= 2; ☃x++) {
            if (Math.abs(☃) != 2 || Math.abs(☃x) != 2) {
               this.c(☃, ☃.a(☃, 0, ☃x));
            }
         }
      }
   }

   private void c(adm var1, cj var2) {
      for (int ☃ = 2; ☃ >= -3; ☃--) {
         cj ☃x = ☃.b(☃);
         afh ☃xx = ☃.p(☃x).c();
         if (☃xx == afi.c || ☃xx == afi.d) {
            this.a(☃, ☃x, g);
            break;
         }

         if (☃xx.t() != arm.a && ☃ < 0) {
            break;
         }
      }
   }
}
