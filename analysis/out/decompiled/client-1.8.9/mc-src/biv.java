import org.lwjgl.opengl.GL11;

public abstract class biv<T extends pk> {
   private static final jy a = new jy("textures/misc/shadow.png");
   protected final biu b;
   protected float c;
   protected float d = 1.0F;

   protected biv(biu var1) {
      this.b = ☃;
   }

   public boolean a(T var1, bia var2, double var3, double var5, double var7) {
      aug ☃ = ☃.aR();
      if (☃.b() || ☃.a() == 0.0) {
         ☃ = new aug(☃.s - 2.0, ☃.t - 2.0, ☃.u - 2.0, ☃.s + 2.0, ☃.t + 2.0, ☃.u + 2.0);
      }

      return ☃.h(☃, ☃, ☃) && (☃.ah || ☃.a(☃));
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      this.a(☃, ☃, ☃, ☃);
   }

   protected void a(T var1, double var2, double var4, double var6) {
      if (this.b(☃)) {
         this.a(☃, ☃.f_().d(), ☃, ☃, ☃, 64);
      }
   }

   protected boolean b(T var1) {
      return ☃.aO() && ☃.l_();
   }

   protected void a(T var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      this.a(☃, ☃, ☃, ☃, ☃, 64);
   }

   protected abstract jy a(T var1);

   protected boolean c(T var1) {
      jy ☃ = this.a(☃);
      if (☃ == null) {
         return false;
      } else {
         this.a(☃);
         return true;
      }
   }

   public void a(jy var1) {
      this.b.a.a(☃);
   }

   private void a(pk var1, double var2, double var4, double var6, float var8) {
      bfl.f();
      bmh ☃ = ave.A().T();
      bmi ☃x = ☃.a("minecraft:blocks/fire_layer_0");
      bmi ☃xx = ☃.a("minecraft:blocks/fire_layer_1");
      bfl.E();
      bfl.b((float)☃, (float)☃, (float)☃);
      float ☃xxx = ☃.J * 1.4F;
      bfl.a(☃xxx, ☃xxx, ☃xxx);
      bfx ☃xxxx = bfx.a();
      bfd ☃xxxxx = ☃xxxx.c();
      float ☃xxxxxx = 0.5F;
      float ☃xxxxxxx = 0.0F;
      float ☃xxxxxxxx = ☃.K / ☃xxx;
      float ☃xxxxxxxxx = (float)(☃.t - ☃.aR().b);
      bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(0.0F, 0.0F, -0.3F + (int)☃xxxxxxxx * 0.02F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float ☃xxxxxxxxxx = 0.0F;
      int ☃xxxxxxxxxxx = 0;
      ☃xxxxx.a(7, bms.g);

      while (☃xxxxxxxx > 0.0F) {
         bmi ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx % 2 == 0 ? ☃x : ☃xx;
         this.a(bmh.g);
         float ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.e();
         float ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.g();
         float ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.f();
         float ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.h();
         if (☃xxxxxxxxxxx / 2 % 2 == 0) {
            float ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx;
            ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
         }

         ☃xxxxx.b((double)(☃xxxxxx - ☃xxxxxxx), (double)(0.0F - ☃xxxxxxxxx), (double)☃xxxxxxxxxx).a((double)☃xxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)(-☃xxxxxx - ☃xxxxxxx), (double)(0.0F - ☃xxxxxxxxx), (double)☃xxxxxxxxxx).a((double)☃xxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)(-☃xxxxxx - ☃xxxxxxx), (double)(1.4F - ☃xxxxxxxxx), (double)☃xxxxxxxxxx).a((double)☃xxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)(☃xxxxxx - ☃xxxxxxx), (double)(1.4F - ☃xxxxxxxxx), (double)☃xxxxxxxxxx).a((double)☃xxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx).d();
         ☃xxxxxxxx -= 0.45F;
         ☃xxxxxxxxx -= 0.45F;
         ☃xxxxxx *= 0.9F;
         ☃xxxxxxxxxx += 0.03F;
         ☃xxxxxxxxxxx++;
      }

      ☃xxxx.b();
      bfl.F();
      bfl.e();
   }

   private void c(pk var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.l();
      bfl.b(770, 771);
      this.b.a.a(a);
      adm ☃ = this.a();
      bfl.a(false);
      float ☃x = this.c;
      if (☃ instanceof ps) {
         ps ☃xx = (ps)☃;
         ☃x *= ☃xx.bT();
         if (☃xx.j_()) {
            ☃x *= 0.5F;
         }
      }

      double ☃xx = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃xxx = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xxxx = ☃.R + (☃.u - ☃.R) * ☃;
      int ☃xxxxx = ns.c(☃xx - ☃x);
      int ☃xxxxxx = ns.c(☃xx + ☃x);
      int ☃xxxxxxx = ns.c(☃xxx - ☃x);
      int ☃xxxxxxxx = ns.c(☃xxx);
      int ☃xxxxxxxxx = ns.c(☃xxxx - ☃x);
      int ☃xxxxxxxxxx = ns.c(☃xxxx + ☃x);
      double ☃xxxxxxxxxxx = ☃ - ☃xx;
      double ☃xxxxxxxxxxxx = ☃ - ☃xxx;
      double ☃xxxxxxxxxxxxx = ☃ - ☃xxxx;
      bfx ☃xxxxxxxxxxxxxx = bfx.a();
      bfd ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx.c();
      ☃xxxxxxxxxxxxxxx.a(7, bms.i);

      for (cj ☃xxxxxxxxxxxxxxxx : cj.b(new cj(☃xxxxx, ☃xxxxxxx, ☃xxxxxxxxx), new cj(☃xxxxxx, ☃xxxxxxxx, ☃xxxxxxxxxx))) {
         afh ☃xxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxx.b()).c();
         if (☃xxxxxxxxxxxxxxxxx.b() != -1 && ☃.l(☃xxxxxxxxxxxxxxxx) > 3) {
            this.a(☃xxxxxxxxxxxxxxxxx, ☃, ☃, ☃, ☃xxxxxxxxxxxxxxxx, ☃, ☃x, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx);
         }
      }

      ☃xxxxxxxxxxxxxx.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.a(true);
   }

   private adm a() {
      return this.b.b;
   }

   private void a(afh var1, double var2, double var4, double var6, cj var8, float var9, float var10, double var11, double var13, double var15) {
      if (☃.d()) {
         bfx ☃ = bfx.a();
         bfd ☃x = ☃.c();
         double ☃xx = (☃ - (☃ - (☃.o() + ☃)) / 2.0) * 0.5 * this.a().o(☃);
         if (!(☃xx < 0.0)) {
            if (☃xx > 1.0) {
               ☃xx = 1.0;
            }

            double ☃xxx = ☃.n() + ☃.B() + ☃;
            double ☃xxxx = ☃.n() + ☃.C() + ☃;
            double ☃xxxxx = ☃.o() + ☃.D() + ☃ + 0.015625;
            double ☃xxxxxx = ☃.p() + ☃.F() + ☃;
            double ☃xxxxxxx = ☃.p() + ☃.G() + ☃;
            float ☃xxxxxxxx = (float)((☃ - ☃xxx) / 2.0 / ☃ + 0.5);
            float ☃xxxxxxxxx = (float)((☃ - ☃xxxx) / 2.0 / ☃ + 0.5);
            float ☃xxxxxxxxxx = (float)((☃ - ☃xxxxxx) / 2.0 / ☃ + 0.5);
            float ☃xxxxxxxxxxx = (float)((☃ - ☃xxxxxxx) / 2.0 / ☃ + 0.5);
            ☃x.b(☃xxx, ☃xxxxx, ☃xxxxxx).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)☃xx).d();
            ☃x.b(☃xxx, ☃xxxxx, ☃xxxxxxx).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)☃xx).d();
            ☃x.b(☃xxxx, ☃xxxxx, ☃xxxxxxx).a((double)☃xxxxxxxxx, (double)☃xxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)☃xx).d();
            ☃x.b(☃xxxx, ☃xxxxx, ☃xxxxxx).a((double)☃xxxxxxxxx, (double)☃xxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)☃xx).d();
         }
      }
   }

   public static void a(aug var0, double var1, double var3, double var5) {
      bfl.x();
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      ☃x.c(☃, ☃, ☃);
      ☃x.a(7, bms.h);
      ☃x.b(☃.a, ☃.e, ☃.c).c(0.0F, 0.0F, -1.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.c).c(0.0F, 0.0F, -1.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.c).c(0.0F, 0.0F, -1.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.c).c(0.0F, 0.0F, -1.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.f).c(0.0F, 0.0F, 1.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.f).c(0.0F, 0.0F, 1.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.f).c(0.0F, 0.0F, 1.0F).d();
      ☃x.b(☃.a, ☃.e, ☃.f).c(0.0F, 0.0F, 1.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.c).c(0.0F, -1.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.c).c(0.0F, -1.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.f).c(0.0F, -1.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.f).c(0.0F, -1.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.e, ☃.f).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.f).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.c).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.e, ☃.c).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.f).c(-1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.e, ☃.f).c(-1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.e, ☃.c).c(-1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.a, ☃.b, ☃.c).c(-1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.c).c(1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.c).c(1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.e, ☃.f).c(1.0F, 0.0F, 0.0F).d();
      ☃x.b(☃.d, ☃.b, ☃.f).c(1.0F, 0.0F, 0.0F).d();
      ☃.b();
      ☃x.c(0.0, 0.0, 0.0);
      bfl.w();
   }

   public void b(pk var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.b.g != null) {
         if (this.b.g.W && this.c > 0.0F && !☃.ax() && this.b.a()) {
            double ☃ = this.b.b(☃.s, ☃.t, ☃.u);
            float ☃x = (float)((1.0 - ☃ / 256.0) * this.d);
            if (☃x > 0.0F) {
               this.c(☃, ☃, ☃, ☃, ☃x, ☃);
            }
         }

         if (☃.aJ() && (!(☃ instanceof wn) || !((wn)☃).v())) {
            this.a(☃, ☃, ☃, ☃, ☃);
         }
      }
   }

   public avn c() {
      return this.b.c();
   }

   protected void a(T var1, String var2, double var3, double var5, double var7, int var9) {
      double ☃ = ☃.h(this.b.c);
      if (!(☃ > ☃ * ☃)) {
         avn ☃x = this.c();
         float ☃xx = 1.6F;
         float ☃xxx = 0.016666668F * ☃xx;
         bfl.E();
         bfl.b((float)☃ + 0.0F, (float)☃ + ☃.K + 0.5F, (float)☃);
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
         bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
         bfl.a(-☃xxx, -☃xxx, ☃xxx);
         bfl.f();
         bfl.a(false);
         bfl.i();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfx ☃xxxx = bfx.a();
         bfd ☃xxxxx = ☃xxxx.c();
         int ☃xxxxxx = 0;
         if (☃.equals("deadmau5")) {
            ☃xxxxxx = -10;
         }

         int ☃xxxxxxx = ☃x.a(☃) / 2;
         bfl.x();
         ☃xxxxx.a(7, bms.f);
         ☃xxxxx.b((double)(-☃xxxxxxx - 1), (double)(-1 + ☃xxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         ☃xxxxx.b((double)(-☃xxxxxxx - 1), (double)(8 + ☃xxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         ☃xxxxx.b((double)(☃xxxxxxx + 1), (double)(8 + ☃xxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         ☃xxxxx.b((double)(☃xxxxxxx + 1), (double)(-1 + ☃xxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         ☃xxxx.b();
         bfl.w();
         ☃x.a(☃, -☃x.a(☃) / 2, ☃xxxxxx, 553648127);
         bfl.j();
         bfl.a(true);
         ☃x.a(☃, -☃x.a(☃) / 2, ☃xxxxxx, -1);
         bfl.e();
         bfl.k();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }

   public biu d() {
      return this.b;
   }
}
