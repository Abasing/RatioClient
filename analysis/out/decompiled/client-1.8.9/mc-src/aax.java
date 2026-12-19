import java.util.List;

public class aax extends zw {
   public aax() {
      this.a(true);
      this.a(yz.f);
   }

   @Override
   public String a(zx var1) {
      String ☃ = ("" + di.a(this.a() + ".name")).trim();
      String ☃x = pm.b(☃.i());
      if (☃x != null) {
         ☃ = ☃ + " " + di.a("entity." + ☃x + ".name");
      }

      return ☃;
   }

   @Override
   public int a(zx var1, int var2) {
      pm.a ☃ = pm.a.get(☃.i());
      if (☃ != null) {
         return ☃ == 0 ? ☃.b : ☃.c;
      } else {
         return 16777215;
      }
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else if (!☃.a(☃.a(☃), ☃, ☃)) {
         return false;
      } else {
         alz ☃ = ☃.p(☃);
         if (☃.c() == afi.ac) {
            akw ☃x = ☃.s(☃);
            if (☃x instanceof all) {
               add ☃xx = ((all)☃x).b();
               ☃xx.a(pm.b(☃.i()));
               ☃x.p_();
               ☃.h(☃);
               if (!☃.bA.d) {
                  ☃.b--;
               }

               return true;
            }
         }

         ☃ = ☃.a(☃);
         double ☃x = 0.0;
         if (☃ == cq.b && ☃ instanceof agt) {
            ☃x = 0.5;
         }

         pk ☃xx = a(☃, ☃.i(), ☃.n() + 0.5, ☃.o() + ☃x, ☃.p() + 0.5);
         if (☃xx != null) {
            if (☃xx instanceof pr && ☃.s()) {
               ☃xx.a(☃.q());
            }

            if (!☃.bA.d) {
               ☃.b--;
            }
         }

         return true;
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (☃.D) {
         return ☃;
      } else {
         auh ☃ = this.a(☃, ☃, true);
         if (☃ == null) {
            return ☃;
         } else {
            if (☃.a == auh.a.b) {
               cj ☃x = ☃.a();
               if (!☃.a(☃, ☃x)) {
                  return ☃;
               }

               if (!☃.a(☃x, ☃.b, ☃)) {
                  return ☃;
               }

               if (☃.p(☃x).c() instanceof ahv) {
                  pk ☃xx = a(☃, ☃.i(), ☃x.n() + 0.5, ☃x.o() + 0.5, ☃x.p() + 0.5);
                  if (☃xx != null) {
                     if (☃xx instanceof pr && ☃.s()) {
                        ((ps)☃xx).a(☃.q());
                     }

                     if (!☃.bA.d) {
                        ☃.b--;
                     }

                     ☃.b(na.ad[zw.b(this)]);
                  }
               }
            }

            return ☃;
         }
      }
   }

   public static pk a(adm var0, int var1, double var2, double var4, double var6) {
      if (!pm.a.containsKey(☃)) {
         return null;
      } else {
         pk ☃ = null;

         for (int ☃x = 0; ☃x < 1; ☃x++) {
            ☃ = pm.a(☃, ☃);
            if (☃ instanceof pr) {
               ps ☃xx = (ps)☃;
               ☃.b(☃, ☃, ☃, ns.g(☃.s.nextFloat() * 360.0F), 0.0F);
               ☃xx.aK = ☃xx.y;
               ☃xx.aI = ☃xx.y;
               ☃xx.a(☃.E(new cj(☃xx)), null);
               ☃.d(☃);
               ☃xx.x();
            }
         }

         return ☃;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (pm.a ☃ : pm.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a));
      }
   }
}
