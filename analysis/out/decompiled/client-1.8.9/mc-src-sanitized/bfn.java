import org.lwjgl.opengl.GL11;

public class bfn {
   private static final jy a = new jy("textures/map/map_background.png");
   private static final jy b = new jy("textures/misc/underwater.png");
   private final ave c;
   private zx d;
   private float e;
   private float f;
   private final biu g;
   private final bjh h;
   private int i = -1;

   public bfn(ave var1) {
      this.c = snowman;
      this.g = snowman.af();
      this.h = snowman.ag();
   }

   public void a(pr var1, zx var2, bgr.b var3) {
      if (snowman != null) {
         zw snowman = snowman.b();
         afh snowmanx = afh.a(snowman);
         bfl.E();
         if (this.h.a(snowman)) {
            bfl.a(2.0F, 2.0F, 2.0F);
            if (this.a(snowmanx)) {
               bfl.a(false);
            }
         }

         this.h.a(snowman, snowman, snowman);
         if (this.a(snowmanx)) {
            bfl.a(true);
         }

         bfl.F();
      }
   }

   private boolean a(afh var1) {
      return snowman != null && snowman.m() == adf.d;
   }

   private void a(float var1, float var2) {
      bfl.E();
      bfl.b(snowman, 1.0F, 0.0F, 0.0F);
      bfl.b(snowman, 0.0F, 1.0F, 0.0F);
      avc.b();
      bfl.F();
   }

   private void a(bet var1) {
      int snowman = this.c.f.b(new cj(snowman.s, snowman.t + snowman.aS(), snowman.u), 0);
      float snowmanx = snowman & 65535;
      float snowmanxx = snowman >> 16;
      bqs.a(bqs.r, snowmanx, snowmanxx);
   }

   private void a(bew var1, float var2) {
      float snowman = snowman.i + (snowman.g - snowman.i) * snowman;
      float snowmanx = snowman.h + (snowman.f - snowman.h) * snowman;
      bfl.b((snowman.z - snowman) * 0.1F, 1.0F, 0.0F, 0.0F);
      bfl.b((snowman.y - snowmanx) * 0.1F, 0.0F, 1.0F, 0.0F);
   }

   private float c(float var1) {
      float snowman = 1.0F - snowman / 45.0F + 0.1F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      return -ns.b(snowman * (float) Math.PI) * 0.5F + 0.5F;
   }

   private void a(bln var1) {
      bfl.E();
      bfl.b(54.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(64.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-62.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.25F, -0.85F, 0.75F);
      snowman.b(this.c.h);
      bfl.F();
   }

   private void b(bln var1) {
      bfl.E();
      bfl.b(92.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(45.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(41.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(-0.3F, -1.1F, 0.45F);
      snowman.c(this.c.h);
      bfl.F();
   }

   private void b(bet var1) {
      this.c.P().a(snowman.i());
      biv<bet> snowman = this.g.a(this.c.h);
      bln snowmanx = (bln)snowman;
      if (!snowman.ax()) {
         bfl.p();
         this.a(snowmanx);
         this.b(snowmanx);
         bfl.o();
      }
   }

   private void a(bet var1, float var2, float var3, float var4) {
      float snowman = -0.4F * ns.a(ns.c(snowman) * (float) Math.PI);
      float snowmanx = 0.2F * ns.a(ns.c(snowman) * (float) Math.PI * 2.0F);
      float snowmanxx = -0.2F * ns.a(snowman * (float) Math.PI);
      bfl.b(snowman, snowmanx, snowmanxx);
      float snowmanxxx = this.c(snowman);
      bfl.b(0.0F, 0.04F, -0.72F);
      bfl.b(0.0F, snowman * -1.2F, 0.0F);
      bfl.b(0.0F, snowmanxxx * -0.5F, 0.0F);
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanxxx * -85.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.0F, 1.0F, 0.0F, 0.0F);
      this.b(snowman);
      float snowmanxxxx = ns.a(snowman * snowman * (float) Math.PI);
      float snowmanxxxxx = ns.a(ns.c(snowman) * (float) Math.PI);
      bfl.b(snowmanxxxx * -20.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanxxxxx * -20.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(snowmanxxxxx * -80.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(0.38F, 0.38F, 0.38F);
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-1.0F, -1.0F, 0.0F);
      bfl.a(0.015625F, 0.015625F, 0.015625F);
      this.c.P().a(a);
      bfx snowmanxxxxxx = bfx.a();
      bfd snowmanxxxxxxx = snowmanxxxxxx.c();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      snowmanxxxxxxx.a(7, bms.g);
      snowmanxxxxxxx.b(-7.0, 135.0, 0.0).a(0.0, 1.0).d();
      snowmanxxxxxxx.b(135.0, 135.0, 0.0).a(1.0, 1.0).d();
      snowmanxxxxxxx.b(135.0, -7.0, 0.0).a(1.0, 0.0).d();
      snowmanxxxxxxx.b(-7.0, -7.0, 0.0).a(0.0, 0.0).d();
      snowmanxxxxxx.b();
      atg snowmanxxxxxxxx = zy.bd.a(this.d, this.c.f);
      if (snowmanxxxxxxxx != null) {
         this.c.o.k().a(snowmanxxxxxxxx, false);
      }
   }

   private void a(bet var1, float var2, float var3) {
      float snowman = -0.3F * ns.a(ns.c(snowman) * (float) Math.PI);
      float snowmanx = 0.4F * ns.a(ns.c(snowman) * (float) Math.PI * 2.0F);
      float snowmanxx = -0.4F * ns.a(snowman * (float) Math.PI);
      bfl.b(snowman, snowmanx, snowmanxx);
      bfl.b(0.64000005F, -0.6F, -0.71999997F);
      bfl.b(0.0F, snowman * -0.6F, 0.0F);
      bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
      float snowmanxxx = ns.a(snowman * snowman * (float) Math.PI);
      float snowmanxxxx = ns.a(ns.c(snowman) * (float) Math.PI);
      bfl.b(snowmanxxxx * 70.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanxxx * -20.0F, 0.0F, 0.0F, 1.0F);
      this.c.P().a(snowman.i());
      bfl.b(-1.0F, 3.6F, 3.5F);
      bfl.b(120.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(200.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
      bfl.a(1.0F, 1.0F, 1.0F);
      bfl.b(5.6F, 0.0F, 0.0F);
      biv<bet> snowmanxxxxx = this.g.a(this.c.h);
      bfl.p();
      bln snowmanxxxxxx = (bln)snowmanxxxxx;
      snowmanxxxxxx.b(this.c.h);
      bfl.o();
   }

   private void d(float var1) {
      float snowman = -0.4F * ns.a(ns.c(snowman) * (float) Math.PI);
      float snowmanx = 0.2F * ns.a(ns.c(snowman) * (float) Math.PI * 2.0F);
      float snowmanxx = -0.2F * ns.a(snowman * (float) Math.PI);
      bfl.b(snowman, snowmanx, snowmanxx);
   }

   private void a(bet var1, float var2) {
      float snowman = snowman.bR() - snowman + 1.0F;
      float snowmanx = snowman / this.d.l();
      float snowmanxx = ns.e(ns.b(snowman / 4.0F * (float) Math.PI) * 0.1F);
      if (snowmanx >= 0.8F) {
         snowmanxx = 0.0F;
      }

      bfl.b(0.0F, snowmanxx, 0.0F);
      float snowmanxxx = 1.0F - (float)Math.pow(snowmanx, 27.0);
      bfl.b(snowmanxxx * 0.6F, snowmanxxx * -0.5F, snowmanxxx * 0.0F);
      bfl.b(snowmanxxx * 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanxxx * 10.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(snowmanxxx * 30.0F, 0.0F, 0.0F, 1.0F);
   }

   private void b(float var1, float var2) {
      bfl.b(0.56F, -0.52F, -0.71999997F);
      bfl.b(0.0F, snowman * -0.6F, 0.0F);
      bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
      float snowman = ns.a(snowman * snowman * (float) Math.PI);
      float snowmanx = ns.a(ns.c(snowman) * (float) Math.PI);
      bfl.b(snowman * -20.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanx * -20.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(snowmanx * -80.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(0.4F, 0.4F, 0.4F);
   }

   private void a(float var1, bet var2) {
      bfl.b(-18.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(-12.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-8.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-0.9F, 0.2F, 0.0F);
      float snowman = this.d.l() - (snowman.bR() - snowman + 1.0F);
      float snowmanx = snowman / 20.0F;
      snowmanx = (snowmanx * snowmanx + snowmanx * 2.0F) / 3.0F;
      if (snowmanx > 1.0F) {
         snowmanx = 1.0F;
      }

      if (snowmanx > 0.1F) {
         float snowmanxx = ns.a((snowman - 0.1F) * 1.3F);
         float snowmanxxx = snowmanx - 0.1F;
         float snowmanxxxx = snowmanxx * snowmanxxx;
         bfl.b(snowmanxxxx * 0.0F, snowmanxxxx * 0.01F, snowmanxxxx * 0.0F);
      }

      bfl.b(snowmanx * 0.0F, snowmanx * 0.0F, snowmanx * 0.1F);
      bfl.a(1.0F, 1.0F, 1.0F + snowmanx * 0.2F);
   }

   private void d() {
      bfl.b(-0.5F, 0.2F, 0.0F);
      bfl.b(30.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-80.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(60.0F, 0.0F, 1.0F, 0.0F);
   }

   public void a(float var1) {
      float snowman = 1.0F - (this.f + (this.e - this.f) * snowman);
      bet snowmanx = this.c.h;
      float snowmanxx = snowmanx.l(snowman);
      float snowmanxxx = snowmanx.B + (snowmanx.z - snowmanx.B) * snowman;
      float snowmanxxxx = snowmanx.A + (snowmanx.y - snowmanx.A) * snowman;
      this.a(snowmanxxx, snowmanxxxx);
      this.a(snowmanx);
      this.a((bew)snowmanx, snowman);
      bfl.B();
      bfl.E();
      if (this.d != null) {
         if (this.d.b() == zy.bd) {
            this.a(snowmanx, snowmanxxx, snowman, snowmanxx);
         } else if (snowmanx.bR() > 0) {
            aba snowmanxxxxx = this.d.m();
            switch (snowmanxxxxx) {
               case a:
                  this.b(snowman, 0.0F);
                  break;
               case b:
               case c:
                  this.a(snowmanx, snowman);
                  this.b(snowman, 0.0F);
                  break;
               case d:
                  this.b(snowman, 0.0F);
                  this.d();
                  break;
               case e:
                  this.b(snowman, 0.0F);
                  this.a(snowman, snowmanx);
            }
         } else {
            this.d(snowmanxx);
            this.b(snowman, snowmanxx);
         }

         this.a(snowmanx, this.d, bgr.b.c);
      } else if (!snowmanx.ax()) {
         this.a(snowmanx, snowman, snowmanxx);
      }

      bfl.F();
      bfl.C();
      avc.a();
   }

   public void b(float var1) {
      bfl.c();
      if (this.c.h.aj()) {
         alz snowman = this.c.f.p(new cj(this.c.h));
         wn snowmanx = this.c.h;

         for (int snowmanxx = 0; snowmanxx < 8; snowmanxx++) {
            double snowmanxxx = snowmanx.s + ((snowmanxx >> 0) % 2 - 0.5F) * snowmanx.J * 0.8F;
            double snowmanxxxx = snowmanx.t + ((snowmanxx >> 1) % 2 - 0.5F) * 0.1F;
            double snowmanxxxxx = snowmanx.u + ((snowmanxx >> 2) % 2 - 0.5F) * snowmanx.J * 0.8F;
            cj snowmanxxxxxx = new cj(snowmanxxx, snowmanxxxx + snowmanx.aS(), snowmanxxxxx);
            alz snowmanxxxxxxx = this.c.f.p(snowmanxxxxxx);
            if (snowmanxxxxxxx.c().w()) {
               snowman = snowmanxxxxxxx;
            }
         }

         if (snowman.c().b() != -1) {
            this.a(snowman, this.c.ae().a().a(snowman));
         }
      }

      if (!this.c.h.v()) {
         if (this.c.h.a(arm.h)) {
            this.e(snowman);
         }

         if (this.c.h.at()) {
            this.f(snowman);
         }
      }

      bfl.d();
   }

   private void a(float var1, bmi var2) {
      this.c.P().a(bmh.g);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      float snowmanxx = 0.1F;
      bfl.c(0.1F, 0.1F, 0.1F, 0.5F);
      bfl.E();
      float snowmanxxx = -1.0F;
      float snowmanxxxx = 1.0F;
      float snowmanxxxxx = -1.0F;
      float snowmanxxxxxx = 1.0F;
      float snowmanxxxxxxx = -0.5F;
      float snowmanxxxxxxxx = snowman.e();
      float snowmanxxxxxxxxx = snowman.f();
      float snowmanxxxxxxxxxx = snowman.g();
      float snowmanxxxxxxxxxxx = snowman.h();
      snowmanx.a(7, bms.g);
      snowmanx.b(-1.0, -1.0, -0.5).a((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxxx).d();
      snowmanx.b(1.0, -1.0, -0.5).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxxx).d();
      snowmanx.b(1.0, 1.0, -0.5).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowmanx.b(-1.0, 1.0, -0.5).a((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowman.b();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void e(float var1) {
      this.c.P().a(b);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      float snowmanxx = this.c.h.c(snowman);
      bfl.c(snowmanxx, snowmanxx, snowmanxx, 0.5F);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.E();
      float snowmanxxx = 4.0F;
      float snowmanxxxx = -1.0F;
      float snowmanxxxxx = 1.0F;
      float snowmanxxxxxx = -1.0F;
      float snowmanxxxxxxx = 1.0F;
      float snowmanxxxxxxxx = -0.5F;
      float snowmanxxxxxxxxx = -this.c.h.y / 64.0F;
      float snowmanxxxxxxxxxx = this.c.h.z / 64.0F;
      snowmanx.a(7, bms.g);
      snowmanx.b(-1.0, -1.0, -0.5).a((double)(4.0F + snowmanxxxxxxxxx), (double)(4.0F + snowmanxxxxxxxxxx)).d();
      snowmanx.b(1.0, -1.0, -0.5).a((double)(0.0F + snowmanxxxxxxxxx), (double)(4.0F + snowmanxxxxxxxxxx)).d();
      snowmanx.b(1.0, 1.0, -0.5).a((double)(0.0F + snowmanxxxxxxxxx), (double)(0.0F + snowmanxxxxxxxxxx)).d();
      snowmanx.b(-1.0, 1.0, -0.5).a((double)(4.0F + snowmanxxxxxxxxx), (double)(0.0F + snowmanxxxxxxxxxx)).d();
      snowman.b();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
   }

   private void f(float var1) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      bfl.c(1.0F, 1.0F, 1.0F, 0.9F);
      bfl.c(519);
      bfl.a(false);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      float snowmanxx = 1.0F;

      for (int snowmanxxx = 0; snowmanxxx < 2; snowmanxxx++) {
         bfl.E();
         bmi snowmanxxxx = this.c.T().a("minecraft:blocks/fire_layer_1");
         this.c.P().a(bmh.g);
         float snowmanxxxxx = snowmanxxxx.e();
         float snowmanxxxxxx = snowmanxxxx.f();
         float snowmanxxxxxxx = snowmanxxxx.g();
         float snowmanxxxxxxxx = snowmanxxxx.h();
         float snowmanxxxxxxxxx = (0.0F - snowmanxx) / 2.0F;
         float snowmanxxxxxxxxxx = snowmanxxxxxxxxx + snowmanxx;
         float snowmanxxxxxxxxxxx = 0.0F - snowmanxx / 2.0F;
         float snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx + snowmanxx;
         float snowmanxxxxxxxxxxxxx = -0.5F;
         bfl.b(-(snowmanxxx * 2 - 1) * 0.24F, -0.3F, 0.0F);
         bfl.b((snowmanxxx * 2 - 1) * 10.0F, 0.0F, 1.0F, 0.0F);
         snowmanx.a(7, bms.g);
         snowmanx.b((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).a((double)snowmanxxxxxx, (double)snowmanxxxxxxxx).d();
         snowmanx.b((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).a((double)snowmanxxxxx, (double)snowmanxxxxxxxx).d();
         snowmanx.b((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).a((double)snowmanxxxxx, (double)snowmanxxxxxxx).d();
         snowmanx.b((double)snowmanxxxxxxxxx, (double)snowmanxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).a((double)snowmanxxxxxx, (double)snowmanxxxxxxx).d();
         snowman.b();
         bfl.F();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.a(true);
      bfl.c(515);
   }

   public void a() {
      this.f = this.e;
      wn snowman = this.c.h;
      zx snowmanx = snowman.bi.h();
      boolean snowmanxx = false;
      if (this.d != null && snowmanx != null) {
         if (!this.d.c(snowmanx)) {
            snowmanxx = true;
         }
      } else if (this.d == null && snowmanx == null) {
         snowmanxx = false;
      } else {
         snowmanxx = true;
      }

      float snowmanxxx = 0.4F;
      float snowmanxxxx = snowmanxx ? 0.0F : 1.0F;
      float snowmanxxxxx = ns.a(snowmanxxxx - this.e, -snowmanxxx, snowmanxxx);
      this.e += snowmanxxxxx;
      if (this.e < 0.1F) {
         this.d = snowmanx;
         this.i = snowman.bi.c;
      }
   }

   public void b() {
      this.e = 0.0F;
   }

   public void c() {
      this.e = 0.0F;
   }
}
