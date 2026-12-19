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
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      float snowman = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, snowman, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(1.0F - snowman, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 1.0F - snowman, 1.0F, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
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
      int snowman = snowman.b(a);
      float snowmanx = snowman.o() + (6.0F + 3 * snowman) / 16.0F;
      if (!snowman.D && snowman.at() && snowman > 0 && snowman.aR().b <= snowmanx) {
         snowman.N();
         this.a(snowman, snowman, snowman, snowman - 1);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         zx snowman = snowman.bi.h();
         if (snowman == null) {
            return true;
         } else {
            int snowmanx = snowman.b(a);
            zw snowmanxx = snowman.b();
            if (snowmanxx == zy.ax) {
               if (snowmanx < 3) {
                  if (!snowman.bA.d) {
                     snowman.bi.a(snowman.bi.c, new zx(zy.aw));
                  }

                  snowman.b(na.I);
                  this.a(snowman, snowman, snowman, 3);
               }

               return true;
            } else if (snowmanxx == zy.bA) {
               if (snowmanx > 0) {
                  if (!snowman.bA.d) {
                     zx snowmanxxx = new zx(zy.bz, 1, 0);
                     if (!snowman.bi.a(snowmanxxx)) {
                        snowman.d(new uz(snowman, snowman.n() + 0.5, snowman.o() + 1.5, snowman.p() + 0.5, snowmanxxx));
                     } else if (snowman instanceof lf) {
                        ((lf)snowman).a(snowman.bj);
                     }

                     snowman.b(na.J);
                     snowman.b--;
                     if (snowman.b <= 0) {
                        snowman.bi.a(snowman.bi.c, null);
                     }
                  }

                  this.a(snowman, snowman, snowman, snowmanx - 1);
               }

               return true;
            } else {
               if (snowmanx > 0 && snowmanxx instanceof yj) {
                  yj snowmanxxxx = (yj)snowmanxx;
                  if (snowmanxxxx.x_() == yj.a.a && snowmanxxxx.d_(snowman)) {
                     snowmanxxxx.c(snowman);
                     this.a(snowman, snowman, snowman, snowmanx - 1);
                     snowman.b(na.K);
                     return true;
                  }
               }

               if (snowmanx > 0 && snowmanxx instanceof ym && aku.c(snowman) > 0) {
                  zx snowmanxxxx = snowman.k();
                  snowmanxxxx.b = 1;
                  aku.e(snowmanxxxx);
                  if (snowman.b <= 1 && !snowman.bA.d) {
                     snowman.bi.a(snowman.bi.c, snowmanxxxx);
                  } else {
                     if (!snowman.bi.a(snowmanxxxx)) {
                        snowman.d(new uz(snowman, snowman.n() + 0.5, snowman.o() + 1.5, snowman.p() + 0.5, snowmanxxxx));
                     } else if (snowman instanceof lf) {
                        ((lf)snowman).a(snowman.bj);
                     }

                     snowman.b(na.L);
                     if (!snowman.bA.d) {
                        snowman.b--;
                     }
                  }

                  if (!snowman.bA.d) {
                     this.a(snowman, snowman, snowman, snowmanx - 1);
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
      snowman.a(snowman, snowman.a(a, ns.a(snowman, 0, 3)), 2);
      snowman.e(snowman, this);
   }

   @Override
   public void k(adm var1, cj var2) {
      if (snowman.s.nextInt(20) == 1) {
         alz snowman = snowman.p(snowman);
         if (snowman.b(a) < 3) {
            snowman.a(snowman, snowman.a(a), 2);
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
      return snowman.p(snowman).b(a);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
