public class yv extends zw {
   private afh a;

   public yv(afh var1) {
      this.h = 1;
      this.a = ☃;
      this.a(yz.f);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      boolean ☃ = this.a == afi.a;
      auh ☃x = this.a(☃, ☃, ☃);
      if (☃x == null) {
         return ☃;
      } else {
         if (☃x.a == auh.a.b) {
            cj ☃xx = ☃x.a();
            if (!☃.a(☃, ☃xx)) {
               return ☃;
            }

            if (☃) {
               if (!☃.a(☃xx.a(☃x.b), ☃x.b, ☃)) {
                  return ☃;
               }

               alz ☃xxx = ☃.p(☃xx);
               arm ☃xxxx = ☃xxx.c().t();
               if (☃xxxx == arm.h && ☃xxx.b(ahv.b) == 0) {
                  ☃.g(☃xx);
                  ☃.b(na.ad[zw.b(this)]);
                  return this.a(☃, ☃, zy.ax);
               }

               if (☃xxxx == arm.i && ☃xxx.b(ahv.b) == 0) {
                  ☃.g(☃xx);
                  ☃.b(na.ad[zw.b(this)]);
                  return this.a(☃, ☃, zy.ay);
               }
            } else {
               if (this.a == afi.a) {
                  return new zx(zy.aw);
               }

               cj ☃xxxxx = ☃xx.a(☃x.b);
               if (!☃.a(☃xxxxx, ☃x.b, ☃)) {
                  return ☃;
               }

               if (this.a(☃, ☃xxxxx) && !☃.bA.d) {
                  ☃.b(na.ad[zw.b(this)]);
                  return new zx(zy.aw);
               }
            }
         }

         return ☃;
      }
   }

   private zx a(zx var1, wn var2, zw var3) {
      if (☃.bA.d) {
         return ☃;
      } else if (--☃.b <= 0) {
         return new zx(☃);
      } else {
         if (!☃.bi.a(new zx(☃))) {
            ☃.a(new zx(☃, 1, 0), false);
         }

         return ☃;
      }
   }

   public boolean a(adm var1, cj var2) {
      if (this.a == afi.a) {
         return false;
      } else {
         arm ☃ = ☃.p(☃).c().t();
         boolean ☃x = !☃.a();
         if (!☃.d(☃) && !☃x) {
            return false;
         } else {
            if (☃.t.n() && this.a == afi.i) {
               int ☃xx = ☃.n();
               int ☃xxx = ☃.o();
               int ☃xxxx = ☃.p();
               ☃.a(☃xx + 0.5F, ☃xxx + 0.5F, ☃xxxx + 0.5F, "random.fizz", 0.5F, 2.6F + (☃.s.nextFloat() - ☃.s.nextFloat()) * 0.8F);

               for (int ☃xxxxx = 0; ☃xxxxx < 8; ☃xxxxx++) {
                  ☃.a(cy.m, ☃xx + Math.random(), ☃xxx + Math.random(), ☃xxxx + Math.random(), 0.0, 0.0, 0.0);
               }
            } else {
               if (!☃.D && ☃x && !☃.d()) {
                  ☃.b(☃, true);
               }

               ☃.a(☃, this.a.Q(), 3);
            }

            return true;
         }
      }
   }
}
