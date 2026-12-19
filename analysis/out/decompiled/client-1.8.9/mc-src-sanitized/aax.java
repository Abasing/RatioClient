import java.util.List;

public class aax extends zw {
   public aax() {
      this.a(true);
      this.a(yz.f);
   }

   @Override
   public String a(zx var1) {
      String snowman = ("" + di.a(this.a() + ".name")).trim();
      String snowmanx = pm.b(snowman.i());
      if (snowmanx != null) {
         snowman = snowman + " " + di.a("entity." + snowmanx + ".name");
      }

      return snowman;
   }

   @Override
   public int a(zx var1, int var2) {
      pm.a snowman = pm.a.get(snowman.i());
      if (snowman != null) {
         return snowman == 0 ? snowman.b : snowman.c;
      } else {
         return 16777215;
      }
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else if (!snowman.a(snowman.a(snowman), snowman, snowman)) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         if (snowman.c() == afi.ac) {
            akw snowmanx = snowman.s(snowman);
            if (snowmanx instanceof all) {
               add snowmanxx = ((all)snowmanx).b();
               snowmanxx.a(pm.b(snowman.i()));
               snowmanx.p_();
               snowman.h(snowman);
               if (!snowman.bA.d) {
                  snowman.b--;
               }

               return true;
            }
         }

         snowman = snowman.a(snowman);
         double snowmanx = 0.0;
         if (snowman == cq.b && snowman instanceof agt) {
            snowmanx = 0.5;
         }

         pk snowmanxx = a(snowman, snowman.i(), snowman.n() + 0.5, snowman.o() + snowmanx, snowman.p() + 0.5);
         if (snowmanxx != null) {
            if (snowmanxx instanceof pr && snowman.s()) {
               snowmanxx.a(snowman.q());
            }

            if (!snowman.bA.d) {
               snowman.b--;
            }
         }

         return true;
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (snowman.D) {
         return snowman;
      } else {
         auh snowman = this.a(snowman, snowman, true);
         if (snowman == null) {
            return snowman;
         } else {
            if (snowman.a == auh.a.b) {
               cj snowmanx = snowman.a();
               if (!snowman.a(snowman, snowmanx)) {
                  return snowman;
               }

               if (!snowman.a(snowmanx, snowman.b, snowman)) {
                  return snowman;
               }

               if (snowman.p(snowmanx).c() instanceof ahv) {
                  pk snowmanxx = a(snowman, snowman.i(), snowmanx.n() + 0.5, snowmanx.o() + 0.5, snowmanx.p() + 0.5);
                  if (snowmanxx != null) {
                     if (snowmanxx instanceof pr && snowman.s()) {
                        ((ps)snowmanxx).a(snowman.q());
                     }

                     if (!snowman.bA.d) {
                        snowman.b--;
                     }

                     snowman.b(na.ad[zw.b(this)]);
                  }
               }
            }

            return snowman;
         }
      }
   }

   public static pk a(adm var0, int var1, double var2, double var4, double var6) {
      if (!pm.a.containsKey(snowman)) {
         return null;
      } else {
         pk snowman = null;

         for (int snowmanx = 0; snowmanx < 1; snowmanx++) {
            snowman = pm.a(snowman, snowman);
            if (snowman instanceof pr) {
               ps snowmanxx = (ps)snowman;
               snowman.b(snowman, snowman, snowman, ns.g(snowman.s.nextFloat() * 360.0F), 0.0F);
               snowmanxx.aK = snowmanxx.y;
               snowmanxx.aI = snowmanxx.y;
               snowmanxx.a(snowman.E(new cj(snowmanxx)), null);
               snowman.d(snowman);
               snowmanxx.x();
            }
         }

         return snowman;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (pm.a snowman : pm.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a));
      }
   }
}
