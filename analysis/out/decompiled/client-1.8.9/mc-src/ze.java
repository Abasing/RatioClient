import java.util.List;

public class ze extends zw {
   public static final int[] a = new int[]{
      1973019, 11743532, 3887386, 5320730, 2437522, 8073150, 2651799, 11250603, 4408131, 14188952, 4312372, 14602026, 6719955, 12801229, 15435844, 15790320
   };

   public ze() {
      this.a(true);
      this.d(0);
      this.a(yz.l);
   }

   @Override
   public String e_(zx var1) {
      int ☃ = ☃.i();
      return super.a() + "." + zd.a(☃).d();
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (!☃.a(☃.a(☃), ☃, ☃)) {
         return false;
      } else {
         zd ☃ = zd.a(☃.i());
         if (☃ == zd.a) {
            if (a(☃, ☃, ☃)) {
               if (!☃.D) {
                  ☃.b(2005, ☃, 0);
               }

               return true;
            }
         } else if (☃ == zd.m) {
            alz ☃x = ☃.p(☃);
            afh ☃xx = ☃x.c();
            if (☃xx == afi.r && ☃x.b(aio.a) == aio.a.d) {
               if (☃ == cq.a) {
                  return false;
               }

               if (☃ == cq.b) {
                  return false;
               }

               ☃ = ☃.a(☃);
               if (☃.d(☃)) {
                  alz ☃xxx = afi.bN.a(☃, ☃, ☃, ☃, ☃, ☃, 0, ☃);
                  ☃.a(☃, ☃xxx, 2);
                  if (!☃.bA.d) {
                     ☃.b--;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(zx var0, adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() instanceof afj) {
         afj ☃x = (afj)☃.c();
         if (☃x.a(☃, ☃, ☃, ☃.D)) {
            if (!☃.D) {
               if (☃x.a(☃, ☃.s, ☃, ☃)) {
                  ☃x.b(☃, ☃.s, ☃, ☃);
               }

               ☃.b--;
            }

            return true;
         }
      }

      return false;
   }

   public static void a(adm var0, cj var1, int var2) {
      if (☃ == 0) {
         ☃ = 15;
      }

      afh ☃ = ☃.p(☃).c();
      if (☃.t() != arm.a) {
         ☃.a((adq)☃, ☃);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            double ☃xx = g.nextGaussian() * 0.02;
            double ☃xxx = g.nextGaussian() * 0.02;
            double ☃xxxx = g.nextGaussian() * 0.02;
            ☃.a(cy.v, ☃.n() + g.nextFloat(), ☃.o() + g.nextFloat() * ☃.E(), ☃.p() + g.nextFloat(), ☃xx, ☃xxx, ☃xxxx);
         }
      }
   }

   @Override
   public boolean a(zx var1, wn var2, pr var3) {
      if (☃ instanceof tv) {
         tv ☃ = (tv)☃;
         zd ☃x = zd.a(☃.i());
         if (!☃.cm() && ☃.cl() != ☃x) {
            ☃.b(☃x);
            ☃.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int ☃ = 0; ☃ < 16; ☃++) {
         ☃.add(new zx(☃, 1, ☃));
      }
   }
}
