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
      int snowman = snowman.i();
      return super.a() + "." + zd.a(snowman).d();
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.a(snowman.a(snowman), snowman, snowman)) {
         return false;
      } else {
         zd snowman = zd.a(snowman.i());
         if (snowman == zd.a) {
            if (a(snowman, snowman, snowman)) {
               if (!snowman.D) {
                  snowman.b(2005, snowman, 0);
               }

               return true;
            }
         } else if (snowman == zd.m) {
            alz snowmanx = snowman.p(snowman);
            afh snowmanxx = snowmanx.c();
            if (snowmanxx == afi.r && snowmanx.b(aio.a) == aio.a.d) {
               if (snowman == cq.a) {
                  return false;
               }

               if (snowman == cq.b) {
                  return false;
               }

               snowman = snowman.a(snowman);
               if (snowman.d(snowman)) {
                  alz snowmanxxx = afi.bN.a(snowman, snowman, snowman, snowman, snowman, snowman, 0, snowman);
                  snowman.a(snowman, snowmanxxx, 2);
                  if (!snowman.bA.d) {
                     snowman.b--;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(zx var0, adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() instanceof afj) {
         afj snowmanx = (afj)snowman.c();
         if (snowmanx.a(snowman, snowman, snowman, snowman.D)) {
            if (!snowman.D) {
               if (snowmanx.a(snowman, snowman.s, snowman, snowman)) {
                  snowmanx.b(snowman, snowman.s, snowman, snowman);
               }

               snowman.b--;
            }

            return true;
         }
      }

      return false;
   }

   public static void a(adm var0, cj var1, int var2) {
      if (snowman == 0) {
         snowman = 15;
      }

      afh snowman = snowman.p(snowman).c();
      if (snowman.t() != arm.a) {
         snowman.a((adq)snowman, snowman);

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            double snowmanxx = g.nextGaussian() * 0.02;
            double snowmanxxx = g.nextGaussian() * 0.02;
            double snowmanxxxx = g.nextGaussian() * 0.02;
            snowman.a(cy.v, snowman.n() + g.nextFloat(), snowman.o() + g.nextFloat() * snowman.E(), snowman.p() + g.nextFloat(), snowmanxx, snowmanxxx, snowmanxxxx);
         }
      }
   }

   @Override
   public boolean a(zx var1, wn var2, pr var3) {
      if (snowman instanceof tv) {
         tv snowman = (tv)snowman;
         zd snowmanx = zd.a(snowman.i());
         if (!snowman.cm() && snowman.cl() != snowmanx) {
            snowman.b(snowmanx);
            snowman.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int snowman = 0; snowman < 16; snowman++) {
         snowman.add(new zx(snowman, 1, snowman));
      }
   }
}
