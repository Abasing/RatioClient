import java.util.Random;

public class alv extends afc {
   public static final aml a = alt.a;
   public static final amm<alt.a> b = alt.b;

   public alv() {
      super(arm.H);
      this.j(this.M.b().a(a, cq.c).a(b, alt.a.a));
      this.c(-1.0F);
   }

   @Override
   public akw a(adm var1, int var2) {
      return null;
   }

   public static akw a(alz var0, cq var1, boolean var2, boolean var3) {
      return new alu(☃, ☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof alu) {
         ((alu)☃).h();
      } else {
         super.b(☃, ☃, ☃);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return false;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return false;
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      cj ☃ = ☃.a(☃.b(a).d());
      alz ☃x = ☃.p(☃);
      if (☃x.c() instanceof als && ☃x.b(als.b)) {
         ☃.g(☃);
      }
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
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!☃.D && ☃.s(☃) == null) {
         ☃.g(☃);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!☃.D) {
         alu ☃ = this.e(☃, ☃);
         if (☃ != null) {
            alz ☃x = ☃.b();
            ☃x.c().b(☃, ☃, ☃x, 0);
         }
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      return null;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         ☃.s(☃);
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      alu ☃ = this.e(☃, ☃);
      if (☃ == null) {
         return null;
      } else {
         float ☃x = ☃.a(0.0F);
         if (☃.d()) {
            ☃x = 1.0F - ☃x;
         }

         return this.a(☃, ☃, ☃.b(), ☃x, ☃.e());
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      alu ☃ = this.e(☃, ☃);
      if (☃ != null) {
         alz ☃x = ☃.b();
         afh ☃xx = ☃x.c();
         if (☃xx == this || ☃xx.t() == arm.a) {
            return;
         }

         float ☃xxx = ☃.a(0.0F);
         if (☃.d()) {
            ☃xxx = 1.0F - ☃xxx;
         }

         ☃xx.a(☃, ☃);
         if (☃xx == afi.J || ☃xx == afi.F) {
            ☃xxx = 0.0F;
         }

         cq ☃xxxx = ☃.e();
         this.B = ☃xx.B() - ☃xxxx.g() * ☃xxx;
         this.C = ☃xx.D() - ☃xxxx.h() * ☃xxx;
         this.D = ☃xx.F() - ☃xxxx.i() * ☃xxx;
         this.E = ☃xx.C() - ☃xxxx.g() * ☃xxx;
         this.F = ☃xx.E() - ☃xxxx.h() * ☃xxx;
         this.G = ☃xx.G() - ☃xxxx.i() * ☃xxx;
      }
   }

   public aug a(adm var1, cj var2, alz var3, float var4, cq var5) {
      if (☃.c() != this && ☃.c().t() != arm.a) {
         aug ☃ = ☃.c().a(☃, ☃, ☃);
         if (☃ == null) {
            return null;
         } else {
            double ☃x = ☃.a;
            double ☃xx = ☃.b;
            double ☃xxx = ☃.c;
            double ☃xxxx = ☃.d;
            double ☃xxxxx = ☃.e;
            double ☃xxxxxx = ☃.f;
            if (☃.g() < 0) {
               ☃x -= ☃.g() * ☃;
            } else {
               ☃xxxx -= ☃.g() * ☃;
            }

            if (☃.h() < 0) {
               ☃xx -= ☃.h() * ☃;
            } else {
               ☃xxxxx -= ☃.h() * ☃;
            }

            if (☃.i() < 0) {
               ☃xxx -= ☃.i() * ☃;
            } else {
               ☃xxxxxx -= ☃.i() * ☃;
            }

            return new aug(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx);
         }
      } else {
         return null;
      }
   }

   private alu e(adq var1, cj var2) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof alu ? (alu)☃ : null;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, alt.b(☃)).a(b, (☃ & 8) > 0 ? alt.a.b : alt.a.a);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b) == alt.a.b) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
