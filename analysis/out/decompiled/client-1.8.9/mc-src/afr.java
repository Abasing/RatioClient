import java.util.List;
import java.util.Random;

public class afr extends afh {
   public static final amn a = amn.a("level", 0, 3);

   public afr() {
      super(arm.f, arn.m);
      this.j(this.M.b().a(a, 0));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.3125F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      float ☃ = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, ☃, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(1.0F - ☃, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 1.0F - ☃, 1.0F, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.j();
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      int ☃ = ☃.b(a);
      float ☃x = ☃.o() + (6.0F + 3 * ☃) / 16.0F;
      if (!☃.D && ☃.at() && ☃ > 0 && ☃.aR().b <= ☃x) {
         ☃.N();
         this.a(☃, ☃, ☃, ☃ - 1);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         zx ☃ = ☃.bi.h();
         if (☃ == null) {
            return true;
         } else {
            int ☃x = ☃.b(a);
            zw ☃xx = ☃.b();
            if (☃xx == zy.ax) {
               if (☃x < 3) {
                  if (!☃.bA.d) {
                     ☃.bi.a(☃.bi.c, new zx(zy.aw));
                  }

                  ☃.b(na.I);
                  this.a(☃, ☃, ☃, 3);
               }

               return true;
            } else if (☃xx == zy.bA) {
               if (☃x > 0) {
                  if (!☃.bA.d) {
                     zx ☃xxx = new zx(zy.bz, 1, 0);
                     if (!☃.bi.a(☃xxx)) {
                        ☃.d(new uz(☃, ☃.n() + 0.5, ☃.o() + 1.5, ☃.p() + 0.5, ☃xxx));
                     } else if (☃ instanceof lf) {
                        ((lf)☃).a(☃.bj);
                     }

                     ☃.b(na.J);
                     ☃.b--;
                     if (☃.b <= 0) {
                        ☃.bi.a(☃.bi.c, null);
                     }
                  }

                  this.a(☃, ☃, ☃, ☃x - 1);
               }

               return true;
            } else {
               if (☃x > 0 && ☃xx instanceof yj) {
                  yj ☃xxxx = (yj)☃xx;
                  if (☃xxxx.x_() == yj.a.a && ☃xxxx.d_(☃)) {
                     ☃xxxx.c(☃);
                     this.a(☃, ☃, ☃, ☃x - 1);
                     ☃.b(na.K);
                     return true;
                  }
               }

               if (☃x > 0 && ☃xx instanceof ym && aku.c(☃) > 0) {
                  zx ☃xxxx = ☃.k();
                  ☃xxxx.b = 1;
                  aku.e(☃xxxx);
                  if (☃.b <= 1 && !☃.bA.d) {
                     ☃.bi.a(☃.bi.c, ☃xxxx);
                  } else {
                     if (!☃.bi.a(☃xxxx)) {
                        ☃.d(new uz(☃, ☃.n() + 0.5, ☃.o() + 1.5, ☃.p() + 0.5, ☃xxxx));
                     } else if (☃ instanceof lf) {
                        ((lf)☃).a(☃.bj);
                     }

                     ☃.b(na.L);
                     if (!☃.bA.d) {
                        ☃.b--;
                     }
                  }

                  if (!☃.bA.d) {
                     this.a(☃, ☃, ☃, ☃x - 1);
                  }

                  return true;
               } else {
                  return false;
               }
            }
         }
      }
   }

   public void a(adm var1, cj var2, alz var3, int var4) {
      ☃.a(☃, ☃.a(a, ns.a(☃, 0, 3)), 2);
      ☃.e(☃, this);
   }

   @Override
   public void k(adm var1, cj var2) {
      if (☃.s.nextInt(20) == 1) {
         alz ☃ = ☃.p(☃);
         if (☃.b(a) < 3) {
            ☃.a(☃, ☃.a(a), 2);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bG;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.bG;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return ☃.p(☃).b(a);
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
