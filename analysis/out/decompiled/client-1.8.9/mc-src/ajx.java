import com.google.common.base.Predicate;
import java.util.Random;

public class ajx extends afm implements afj {
   public static final amn a = amn.a("age", 0, 7);
   public static final aml b = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return ☃ != cq.a;
      }
   });
   private final afh N;

   protected ajx(afh var1) {
      this.j(this.M.b().a(a, 0).a(b, cq.b));
      this.N = ☃;
      this.a(true);
      float ☃ = 0.125F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.25F, 0.5F + ☃);
      this.a(null);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      ☃ = ☃.a(b, cq.b);

      for (cq ☃ : cq.c.a) {
         if (☃.p(☃.a(☃)).c() == this.N) {
            ☃ = ☃.a(b, ☃);
            break;
         }
      }

      return ☃;
   }

   @Override
   protected boolean c(afh var1) {
      return ☃ == afi.ak;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(☃, ☃, ☃, ☃);
      if (☃.l(☃.a()) >= 9) {
         float ☃ = afz.a(this, ☃, ☃);
         if (☃.nextInt((int)(25.0F / ☃) + 1) == 0) {
            int ☃x = ☃.b(a);
            if (☃x < 7) {
               ☃ = ☃.a(a, ☃x + 1);
               ☃.a(☃, ☃, 2);
            } else {
               for (cq ☃xx : cq.c.a) {
                  if (☃.p(☃.a(☃xx)).c() == this.N) {
                     return;
                  }
               }

               ☃ = ☃.a(cq.c.a.a(☃));
               afh ☃xxx = ☃.p(☃.b()).c();
               if (☃.p(☃).c().J == arm.a && (☃xxx == afi.ak || ☃xxx == afi.d || ☃xxx == afi.c)) {
                  ☃.a(☃, this.N.Q());
               }
            }
         }
      }
   }

   public void g(adm var1, cj var2, alz var3) {
      int ☃ = ☃.b(a) + ns.a(☃.s, 2, 5);
      ☃.a(☃, ☃.a(a, Math.min(7, ☃)), 2);
   }

   @Override
   public int h(alz var1) {
      if (☃.c() != this) {
         return super.h(☃);
      } else {
         int ☃ = ☃.b(a);
         int ☃x = ☃ * 32;
         int ☃xx = 255 - ☃ * 8;
         int ☃xxx = ☃ * 4;
         return ☃x << 16 | ☃xx << 8 | ☃xxx;
      }
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return this.h(☃.p(☃));
   }

   @Override
   public void j() {
      float ☃ = 0.125F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.25F, 0.5F + ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.F = (☃.p(☃).b(a) * 2 + 2) / 16.0F;
      float ☃ = 0.125F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, (float)this.F, 0.5F + ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (!☃.D) {
         zw ☃ = this.l();
         if (☃ != null) {
            int ☃x = ☃.b(a);

            for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
               if (☃.s.nextInt(15) <= ☃x) {
                  a(☃, ☃, new zx(☃));
               }
            }
         }
      }
   }

   protected zw l() {
      if (this.N == afi.aU) {
         return zy.bg;
      } else {
         return this.N == afi.bk ? zy.bh : null;
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public zw c(adm var1, cj var2) {
      zw ☃ = this.l();
      return ☃ != null ? ☃ : null;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return ☃.b(a) != 7;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.g(☃, ☃, ☃);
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
      return new ama(this, a, b);
   }
}
