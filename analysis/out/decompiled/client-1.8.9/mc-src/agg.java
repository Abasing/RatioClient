import java.util.Random;

public class agg extends afc {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("triggered");
   public static final cp<zw, cr> N = new cp<>(new cn());
   protected Random O = new Random();

   protected agg() {
      super(arm.e);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.a(yz.d);
   }

   @Override
   public int a(adm var1) {
      return 4;
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(☃, ☃, ☃);
      this.e(☃, ☃, ☃);
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         cq ☃ = ☃.b(a);
         boolean ☃x = ☃.p(☃.c()).c().o();
         boolean ☃xx = ☃.p(☃.d()).c().o();
         if (☃ == cq.c && ☃x && !☃xx) {
            ☃ = cq.d;
         } else if (☃ == cq.d && ☃xx && !☃x) {
            ☃ = cq.c;
         } else {
            boolean ☃xxx = ☃.p(☃.e()).c().o();
            boolean ☃xxxx = ☃.p(☃.f()).c().o();
            if (☃ == cq.e && ☃xxx && !☃xxxx) {
               ☃ = cq.f;
            } else if (☃ == cq.f && ☃xxxx && !☃xxx) {
               ☃ = cq.e;
            }
         }

         ☃.a(☃, ☃.a(a, ☃).a(b, false), 2);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alc) {
            ☃.a((og)((alc)☃));
            if (☃ instanceof ald) {
               ☃.b(na.O);
            } else {
               ☃.b(na.Q);
            }
         }

         return true;
      }
   }

   protected void f(adm var1, cj var2) {
      cl ☃ = new cl(☃, ☃);
      alc ☃x = ☃.h();
      if (☃x != null) {
         int ☃xx = ☃x.m();
         if (☃xx < 0) {
            ☃.b(1001, ☃, 0);
         } else {
            zx ☃xxx = ☃x.a(☃xx);
            cr ☃xxxx = this.a(☃xxx);
            if (☃xxxx != cr.a) {
               zx ☃xxxxx = ☃xxxx.a(☃, ☃xxx);
               ☃x.a(☃xx, ☃xxxxx.b <= 0 ? null : ☃xxxxx);
            }
         }
      }
   }

   protected cr a(zx var1) {
      return N.a(☃ == null ? null : ☃.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      boolean ☃ = ☃.z(☃) || ☃.z(☃.a());
      boolean ☃x = ☃.b(b);
      if (☃ && !☃x) {
         ☃.a(☃, this, this.a(☃));
         ☃.a(☃, ☃.a(b, true), 4);
      } else if (!☃ && ☃x) {
         ☃.a(☃, ☃.a(b, false), 4);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         this.f(☃, ☃);
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alc();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, als.a(☃, ☃, ☃)).a(b, false);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      ☃.a(☃, ☃.a(a, als.a(☃, ☃, ☃)), 2);
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alc) {
            ((alc)☃).a(☃.q());
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof alc) {
         oi.a(☃, ☃, (alc)☃);
         ☃.e(☃, this);
      }

      super.b(☃, ☃, ☃);
   }

   public static cz a(ck var0) {
      cq ☃ = b(☃.f());
      double ☃x = ☃.a() + 0.7 * ☃.g();
      double ☃xx = ☃.b() + 0.7 * ☃.h();
      double ☃xxx = ☃.c() + 0.7 * ☃.i();
      return new da(☃x, ☃xx, ☃xxx);
   }

   public static cq b(int var0) {
      return cq.a(☃ & 7);
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(☃.s(☃));
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz b(alz var1) {
      return this.Q().a(a, cq.d);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(☃)).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
