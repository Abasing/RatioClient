import java.util.Random;

public abstract class agd extends age {
   protected final boolean N;

   protected agd(boolean var1) {
      super(arm.q);
      this.N = snowman;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(snowman, snowman.b()) ? super.d(snowman, snowman) : false;
   }

   public boolean e(adm var1, cj var2) {
      return adm.a(snowman, snowman.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!this.b(snowman, snowman, snowman)) {
         boolean snowman = this.e(snowman, snowman, snowman);
         if (this.N && !snowman) {
            snowman.a(snowman, this.k(snowman), 2);
         } else if (!this.N) {
            snowman.a(snowman, this.e(snowman), 2);
            if (!snowman) {
               snowman.a(snowman, this.e(snowman).c(), this.m(snowman), -1);
            }
         }
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return snowman.k() != cq.a.b;
   }

   protected boolean l(alz var1) {
      return this.N;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return this.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      if (!this.l(snowman)) {
         return 0;
      } else {
         return snowman.b(O) == snowman ? this.a(snowman, snowman, snowman) : 0;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (this.e(snowman, snowman)) {
         this.g(snowman, snowman, snowman);
      } else {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);

         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }
      }
   }

   protected void g(adm var1, cj var2, alz var3) {
      if (!this.b(snowman, snowman, snowman)) {
         boolean snowman = this.e(snowman, snowman, snowman);
         if ((this.N && !snowman || !this.N && snowman) && !snowman.a(snowman, this)) {
            int snowmanx = -1;
            if (this.i(snowman, snowman, snowman)) {
               snowmanx = -3;
            } else if (this.N) {
               snowmanx = -2;
            }

            snowman.a(snowman, this, this.d(snowman), snowmanx);
         }
      }
   }

   public boolean b(adq var1, cj var2, alz var3) {
      return false;
   }

   protected boolean e(adm var1, cj var2, alz var3) {
      return this.f(snowman, snowman, snowman) > 0;
   }

   protected int f(adm var1, cj var2, alz var3) {
      cq snowman = snowman.b(O);
      cj snowmanx = snowman.a(snowman);
      int snowmanxx = snowman.c(snowmanx, snowman);
      if (snowmanxx >= 15) {
         return snowmanxx;
      } else {
         alz snowmanxxx = snowman.p(snowmanx);
         return Math.max(snowmanxx, snowmanxxx.c() == afi.af ? snowmanxxx.b(ajb.P) : 0);
      }
   }

   protected int c(adq var1, cj var2, alz var3) {
      cq snowman = snowman.b(O);
      cq snowmanx = snowman.e();
      cq snowmanxx = snowman.f();
      return Math.max(this.c(snowman, snowman.a(snowmanx), snowmanx), this.c(snowman, snowman.a(snowmanxx), snowmanxx));
   }

   protected int c(adq var1, cj var2, cq var3) {
      alz snowman = snowman.p(snowman);
      afh snowmanx = snowman.c();
      if (this.c(snowmanx)) {
         return snowmanx == afi.af ? snowman.b(ajb.P) : snowman.a(snowman, snowman);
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
      return this.Q().a(O, snowman.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      if (this.e(snowman, snowman, snowman)) {
         snowman.a(snowman, this, 1);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.h(snowman, snowman, snowman);
   }

   protected void h(adm var1, cj var2, alz var3) {
      cq snowman = snowman.b(O);
      cj snowmanx = snowman.a(snowman.d());
      snowman.d(snowmanx, this);
      snowman.a(snowmanx, this, snowman);
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      if (this.N) {
         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }
      }

      super.d(snowman, snowman, snowman);
   }

   @Override
   public boolean c() {
      return false;
   }

   protected boolean c(afh var1) {
      return snowman.i();
   }

   protected int a(adq var1, cj var2, alz var3) {
      return 15;
   }

   public static boolean d(afh var0) {
      return afi.bb.e(snowman) || afi.cj.e(snowman);
   }

   public boolean e(afh var1) {
      return snowman == this.e(this.Q()).c() || snowman == this.k(this.Q()).c();
   }

   public boolean i(adm var1, cj var2, alz var3) {
      cq snowman = snowman.b(O).d();
      cj snowmanx = snowman.a(snowman);
      return d(snowman.p(snowmanx).c()) ? snowman.p(snowmanx).b(O) != snowman : false;
   }

   protected int m(alz var1) {
      return this.d(snowman);
   }

   protected abstract int d(alz var1);

   protected abstract alz e(alz var1);

   protected abstract alz k(alz var1);

   @Override
   public boolean b(afh var1) {
      return this.e(snowman);
   }

   @Override
   public adf m() {
      return adf.c;
   }
}
