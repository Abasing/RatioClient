import java.util.Random;

public abstract class agd extends age {
   protected final boolean N;

   protected agd(boolean var1) {
      super(arm.q);
      this.N = ☃;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(☃, ☃.b()) ? super.d(☃, ☃) : false;
   }

   public boolean e(adm var1, cj var2) {
      return adm.a(☃, ☃.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!this.b(☃, ☃, ☃)) {
         boolean ☃ = this.e(☃, ☃, ☃);
         if (this.N && !☃) {
            ☃.a(☃, this.k(☃), 2);
         } else if (!this.N) {
            ☃.a(☃, this.e(☃), 2);
            if (!☃) {
               ☃.a(☃, this.e(☃).c(), this.m(☃), -1);
            }
         }
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return ☃.k() != cq.a.b;
   }

   protected boolean l(alz var1) {
      return this.N;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return this.a(☃, ☃, ☃, ☃);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      if (!this.l(☃)) {
         return 0;
      } else {
         return ☃.b(O) == ☃ ? this.a(☃, ☃, ☃) : 0;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (this.e(☃, ☃)) {
         this.g(☃, ☃, ☃);
      } else {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);

         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }
      }
   }

   protected void g(adm var1, cj var2, alz var3) {
      if (!this.b(☃, ☃, ☃)) {
         boolean ☃ = this.e(☃, ☃, ☃);
         if ((this.N && !☃ || !this.N && ☃) && !☃.a(☃, this)) {
            int ☃x = -1;
            if (this.i(☃, ☃, ☃)) {
               ☃x = -3;
            } else if (this.N) {
               ☃x = -2;
            }

            ☃.a(☃, this, this.d(☃), ☃x);
         }
      }
   }

   public boolean b(adq var1, cj var2, alz var3) {
      return false;
   }

   protected boolean e(adm var1, cj var2, alz var3) {
      return this.f(☃, ☃, ☃) > 0;
   }

   protected int f(adm var1, cj var2, alz var3) {
      cq ☃ = ☃.b(O);
      cj ☃x = ☃.a(☃);
      int ☃xx = ☃.c(☃x, ☃);
      if (☃xx >= 15) {
         return ☃xx;
      } else {
         alz ☃xxx = ☃.p(☃x);
         return Math.max(☃xx, ☃xxx.c() == afi.af ? ☃xxx.b(ajb.P) : 0);
      }
   }

   protected int c(adq var1, cj var2, alz var3) {
      cq ☃ = ☃.b(O);
      cq ☃x = ☃.e();
      cq ☃xx = ☃.f();
      return Math.max(this.c(☃, ☃.a(☃x), ☃x), this.c(☃, ☃.a(☃xx), ☃xx));
   }

   protected int c(adq var1, cj var2, cq var3) {
      alz ☃ = ☃.p(☃);
      afh ☃x = ☃.c();
      if (this.c(☃x)) {
         return ☃x == afi.af ? ☃.b(ajb.P) : ☃.a(☃, ☃);
      } else {
         return 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, ☃.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      if (this.e(☃, ☃, ☃)) {
         ☃.a(☃, this, 1);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.h(☃, ☃, ☃);
   }

   protected void h(adm var1, cj var2, alz var3) {
      cq ☃ = ☃.b(O);
      cj ☃x = ☃.a(☃.d());
      ☃.d(☃x, this);
      ☃.a(☃x, this, ☃);
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      if (this.N) {
         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }
      }

      super.d(☃, ☃, ☃);
   }

   @Override
   public boolean c() {
      return false;
   }

   protected boolean c(afh var1) {
      return ☃.i();
   }

   protected int a(adq var1, cj var2, alz var3) {
      return 15;
   }

   public static boolean d(afh var0) {
      return afi.bb.e(☃) || afi.cj.e(☃);
   }

   public boolean e(afh var1) {
      return ☃ == this.e(this.Q()).c() || ☃ == this.k(this.Q()).c();
   }

   public boolean i(adm var1, cj var2, alz var3) {
      cq ☃ = ☃.b(O).d();
      cj ☃x = ☃.a(☃);
      return d(☃.p(☃x).c()) ? ☃.p(☃x).b(O) != ☃ : false;
   }

   protected int m(alz var1) {
      return this.d(☃);
   }

   protected abstract int d(alz var1);

   protected abstract alz e(alz var1);

   protected abstract alz k(alz var1);

   @Override
   public boolean b(afh var1) {
      return this.e(☃);
   }

   @Override
   public adf m() {
      return adf.c;
   }
}
