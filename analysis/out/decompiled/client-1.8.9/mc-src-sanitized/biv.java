import org.lwjgl.opengl.GL11;

public abstract class biv<T extends pk> {
   private static final jy a = new jy("textures/misc/shadow.png");
   protected final biu b;
   protected float c;
   protected float d = 1.0F;

   protected biv(biu var1) {
      this.b = snowman;
   }

   public boolean a(T var1, bia var2, double var3, double var5, double var7) {
      aug snowman = snowman.aR();
      if (snowman.b() || snowman.a() == 0.0) {
         snowman = new aug(snowman.s - 2.0, snowman.t - 2.0, snowman.u - 2.0, snowman.s + 2.0, snowman.t + 2.0, snowman.u + 2.0);
      }

      return snowman.h(snowman, snowman, snowman) && (snowman.ah || snowman.a(snowman));
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      this.a(snowman, snowman, snowman, snowman);
   }

   protected void a(T var1, double var2, double var4, double var6) {
      if (this.b(snowman)) {
         this.a(snowman, snowman.f_().d(), snowman, snowman, snowman, 64);
      }
   }

   protected boolean b(T var1) {
      return snowman.aO() && snowman.l_();
   }

   protected void a(T var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      this.a(snowman, snowman, snowman, snowman, snowman, 64);
   }

   protected abstract jy a(T var1);

   protected boolean c(T var1) {
      jy snowman = this.a(snowman);
      if (snowman == null) {
         return false;
      } else {
         this.a(snowman);
         return true;
      }
   }

   public void a(jy var1) {
      this.b.a.a(snowman);
   }

   private void a(pk var1, double var2, double var4, double var6, float var8) {
      bfl.f();
      bmh snowman = ave.A().T();
      bmi snowmanx = snowman.a("minecraft:blocks/fire_layer_0");
      bmi snowmanxx = snowman.a("minecraft:blocks/fire_layer_1");
      bfl.E();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      float snowmanxxx = snowman.J * 1.4F;
      bfl.a(snowmanxxx, snowmanxxx, snowmanxxx);
      bfx snowmanxxxx = bfx.a();
      bfd snowmanxxxxx = snowmanxxxx.c();
      float snowmanxxxxxx = 0.5F;
      float snowmanxxxxxxx = 0.0F;
      float snowmanxxxxxxxx = snowman.K / snowmanxxx;
      float snowmanxxxxxxxxx = (float)(snowman.t - snowman.aR().b);
      bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(0.0F, 0.0F, -0.3F + (int)snowmanxxxxxxxx * 0.02F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float snowmanxxxxxxxxxx = 0.0F;
      int snowmanxxxxxxxxxxx = 0;
      snowmanxxxxx.a(7, bms.g);

      while (snowmanxxxxxxxx > 0.0F) {
         bmi snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx % 2 == 0 ? snowmanx : snowmanxx;
         this.a(bmh.g);
         float snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.e();
         float snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.g();
         float snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.f();
         float snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.h();
         if (snowmanxxxxxxxxxxx / 2 % 2 == 0) {
            float snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx;
            snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx;
         }

         snowmanxxxxx.b((double)(snowmanxxxxxx - snowmanxxxxxxx), (double)(0.0F - snowmanxxxxxxxxx), (double)snowmanxxxxxxxxxx).a((double)snowmanxxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)(-snowmanxxxxxx - snowmanxxxxxxx), (double)(0.0F - snowmanxxxxxxxxx), (double)snowmanxxxxxxxxxx).a((double)snowmanxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)(-snowmanxxxxxx - snowmanxxxxxxx), (double)(1.4F - snowmanxxxxxxxxx), (double)snowmanxxxxxxxxxx).a((double)snowmanxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)(snowmanxxxxxx - snowmanxxxxxxx), (double)(1.4F - snowmanxxxxxxxxx), (double)snowmanxxxxxxxxxx).a((double)snowmanxxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxx).d();
         snowmanxxxxxxxx -= 0.45F;
         snowmanxxxxxxxxx -= 0.45F;
         snowmanxxxxxx *= 0.9F;
         snowmanxxxxxxxxxx += 0.03F;
         snowmanxxxxxxxxxxx++;
      }

      snowmanxxxx.b();
      bfl.F();
      bfl.e();
   }

   private void c(pk var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.l();
      bfl.b(770, 771);
      this.b.a.a(a);
      adm snowman = this.a();
      bfl.a(false);
      float snowmanx = this.c;
      if (snowman instanceof ps) {
         ps snowmanxx = (ps)snowman;
         snowmanx *= snowmanxx.bT();
         if (snowmanxx.j_()) {
            snowmanx *= 0.5F;
         }
      }

      double snowmanxx = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanxxx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxxxx = snowman.R + (snowman.u - snowman.R) * snowman;
      int snowmanxxxxx = ns.c(snowmanxx - snowmanx);
      int snowmanxxxxxx = ns.c(snowmanxx + snowmanx);
      int snowmanxxxxxxx = ns.c(snowmanxxx - snowmanx);
      int snowmanxxxxxxxx = ns.c(snowmanxxx);
      int snowmanxxxxxxxxx = ns.c(snowmanxxxx - snowmanx);
      int snowmanxxxxxxxxxx = ns.c(snowmanxxxx + snowmanx);
      double snowmanxxxxxxxxxxx = snowman - snowmanxx;
      double snowmanxxxxxxxxxxxx = snowman - snowmanxxx;
      double snowmanxxxxxxxxxxxxx = snowman - snowmanxxxx;
      bfx snowmanxxxxxxxxxxxxxx = bfx.a();
      bfd snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx.c();
      snowmanxxxxxxxxxxxxxxx.a(7, bms.i);

      for (cj snowmanxxxxxxxxxxxxxxxx : cj.b(new cj(snowmanxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxx), new cj(snowmanxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxxx))) {
         afh snowmanxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxx.b()).c();
         if (snowmanxxxxxxxxxxxxxxxxx.b() != -1 && snowman.l(snowmanxxxxxxxxxxxxxxxx) > 3) {
            this.a(snowmanxxxxxxxxxxxxxxxxx, snowman, snowman, snowman, snowmanxxxxxxxxxxxxxxxx, snowman, snowmanx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
         }
      }

      snowmanxxxxxxxxxxxxxx.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.a(true);
   }

   private adm a() {
      return this.b.b;
   }

   private void a(afh var1, double var2, double var4, double var6, cj var8, float var9, float var10, double var11, double var13, double var15) {
      if (snowman.d()) {
         bfx snowman = bfx.a();
         bfd snowmanx = snowman.c();
         double snowmanxx = (snowman - (snowman - (snowman.o() + snowman)) / 2.0) * 0.5 * this.a().o(snowman);
         if (!(snowmanxx < 0.0)) {
            if (snowmanxx > 1.0) {
               snowmanxx = 1.0;
            }

            double snowmanxxx = snowman.n() + snowman.B() + snowman;
            double snowmanxxxx = snowman.n() + snowman.C() + snowman;
            double snowmanxxxxx = snowman.o() + snowman.D() + snowman + 0.015625;
            double snowmanxxxxxx = snowman.p() + snowman.F() + snowman;
            double snowmanxxxxxxx = snowman.p() + snowman.G() + snowman;
            float snowmanxxxxxxxx = (float)((snowman - snowmanxxx) / 2.0 / snowman + 0.5);
            float snowmanxxxxxxxxx = (float)((snowman - snowmanxxxx) / 2.0 / snowman + 0.5);
            float snowmanxxxxxxxxxx = (float)((snowman - snowmanxxxxxx) / 2.0 / snowman + 0.5);
            float snowmanxxxxxxxxxxx = (float)((snowman - snowmanxxxxxxx) / 2.0 / snowman + 0.5);
            snowmanx.b(snowmanxxx, snowmanxxxxx, snowmanxxxxxx).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)snowmanxx).d();
            snowmanx.b(snowmanxxx, snowmanxxxxx, snowmanxxxxxxx).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)snowmanxx).d();
            snowmanx.b(snowmanxxxx, snowmanxxxxx, snowmanxxxxxxx).a((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)snowmanxx).d();
            snowmanx.b(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx).a((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxx).a(1.0F, 1.0F, 1.0F, (float)snowmanxx).d();
         }
      }
   }

   public static void a(aug var0, double var1, double var3, double var5) {
      bfl.x();
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      snowmanx.c(snowman, snowman, snowman);
      snowmanx.a(7, bms.h);
      snowmanx.b(snowman.a, snowman.e, snowman.c).c(0.0F, 0.0F, -1.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).c(0.0F, 0.0F, -1.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).c(0.0F, 0.0F, -1.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.c).c(0.0F, 0.0F, -1.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).c(0.0F, 0.0F, 1.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).c(0.0F, 0.0F, 1.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).c(0.0F, 0.0F, 1.0F).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).c(0.0F, 0.0F, 1.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.c).c(0.0F, -1.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).c(0.0F, -1.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).c(0.0F, -1.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).c(0.0F, -1.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).c(-1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).c(-1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).c(-1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.a, snowman.b, snowman.c).c(-1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).c(1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).c(1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).c(1.0F, 0.0F, 0.0F).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).c(1.0F, 0.0F, 0.0F).d();
      snowman.b();
      snowmanx.c(0.0, 0.0, 0.0);
      bfl.w();
   }

   public void b(pk var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.b.g != null) {
         if (this.b.g.W && this.c > 0.0F && !snowman.ax() && this.b.a()) {
            double snowman = this.b.b(snowman.s, snowman.t, snowman.u);
            float snowmanx = (float)((1.0 - snowman / 256.0) * this.d);
            if (snowmanx > 0.0F) {
               this.c(snowman, snowman, snowman, snowman, snowmanx, snowman);
            }
         }

         if (snowman.aJ() && (!(snowman instanceof wn) || !((wn)snowman).v())) {
            this.a(snowman, snowman, snowman, snowman, snowman);
         }
      }
   }

   public avn c() {
      return this.b.c();
   }

   protected void a(T var1, String var2, double var3, double var5, double var7, int var9) {
      double snowman = snowman.h(this.b.c);
      if (!(snowman > snowman * snowman)) {
         avn snowmanx = this.c();
         float snowmanxx = 1.6F;
         float snowmanxxx = 0.016666668F * snowmanxx;
         bfl.E();
         bfl.b((float)snowman + 0.0F, (float)snowman + snowman.K + 0.5F, (float)snowman);
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
         bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
         bfl.a(-snowmanxxx, -snowmanxxx, snowmanxxx);
         bfl.f();
         bfl.a(false);
         bfl.i();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfx snowmanxxxx = bfx.a();
         bfd snowmanxxxxx = snowmanxxxx.c();
         int snowmanxxxxxx = 0;
         if (snowman.equals("deadmau5")) {
            snowmanxxxxxx = -10;
         }

         int snowmanxxxxxxx = snowmanx.a(snowman) / 2;
         bfl.x();
         snowmanxxxxx.a(7, bms.f);
         snowmanxxxxx.b((double)(-snowmanxxxxxxx - 1), (double)(-1 + snowmanxxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         snowmanxxxxx.b((double)(-snowmanxxxxxxx - 1), (double)(8 + snowmanxxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         snowmanxxxxx.b((double)(snowmanxxxxxxx + 1), (double)(8 + snowmanxxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         snowmanxxxxx.b((double)(snowmanxxxxxxx + 1), (double)(-1 + snowmanxxxxxx), 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
         snowmanxxxx.b();
         bfl.w();
         snowmanx.a(snowman, -snowmanx.a(snowman) / 2, snowmanxxxxxx, 553648127);
         bfl.j();
         bfl.a(true);
         snowmanx.a(snowman, -snowmanx.a(snowman) / 2, snowmanxxxxxx, -1);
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
