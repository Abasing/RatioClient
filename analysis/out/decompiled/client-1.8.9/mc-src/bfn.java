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
      this.c = ☃;
      this.g = ☃.af();
      this.h = ☃.ag();
   }

   public void a(pr var1, zx var2, bgr.b var3) {
      if (☃ != null) {
         zw ☃ = ☃.b();
         afh ☃x = afh.a(☃);
         bfl.E();
         if (this.h.a(☃)) {
            bfl.a(2.0F, 2.0F, 2.0F);
            if (this.a(☃x)) {
               bfl.a(false);
            }
         }

         this.h.a(☃, ☃, ☃);
         if (this.a(☃x)) {
            bfl.a(true);
         }

         bfl.F();
      }
   }

   private boolean a(afh var1) {
      return ☃ != null && ☃.m() == adf.d;
   }

   private void a(float var1, float var2) {
      bfl.E();
      bfl.b(☃, 1.0F, 0.0F, 0.0F);
      bfl.b(☃, 0.0F, 1.0F, 0.0F);
      avc.b();
      bfl.F();
   }

   private void a(bet var1) {
      int ☃ = this.c.f.b(new cj(☃.s, ☃.t + ☃.aS(), ☃.u), 0);
      float ☃x = ☃ & 65535;
      float ☃xx = ☃ >> 16;
      bqs.a(bqs.r, ☃x, ☃xx);
   }

   private void a(bew var1, float var2) {
      float ☃ = ☃.i + (☃.g - ☃.i) * ☃;
      float ☃x = ☃.h + (☃.f - ☃.h) * ☃;
      bfl.b((☃.z - ☃) * 0.1F, 1.0F, 0.0F, 0.0F);
      bfl.b((☃.y - ☃x) * 0.1F, 0.0F, 1.0F, 0.0F);
   }

   private float c(float var1) {
      float ☃ = 1.0F - ☃ / 45.0F + 0.1F;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      return -ns.b(☃ * (float) Math.PI) * 0.5F + 0.5F;
   }

   private void a(bln var1) {
      bfl.E();
      bfl.b(54.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(64.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-62.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.25F, -0.85F, 0.75F);
      ☃.b(this.c.h);
      bfl.F();
   }

   private void b(bln var1) {
      bfl.E();
      bfl.b(92.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(45.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(41.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(-0.3F, -1.1F, 0.45F);
      ☃.c(this.c.h);
      bfl.F();
   }

   private void b(bet var1) {
      this.c.P().a(☃.i());
      biv<bet> ☃ = this.g.a(this.c.h);
      bln ☃x = (bln)☃;
      if (!☃.ax()) {
         bfl.p();
         this.a(☃x);
         this.b(☃x);
         bfl.o();
      }
   }

   private void a(bet var1, float var2, float var3, float var4) {
      float ☃ = -0.4F * ns.a(ns.c(☃) * (float) Math.PI);
      float ☃x = 0.2F * ns.a(ns.c(☃) * (float) Math.PI * 2.0F);
      float ☃xx = -0.2F * ns.a(☃ * (float) Math.PI);
      bfl.b(☃, ☃x, ☃xx);
      float ☃xxx = this.c(☃);
      bfl.b(0.0F, 0.04F, -0.72F);
      bfl.b(0.0F, ☃ * -1.2F, 0.0F);
      bfl.b(0.0F, ☃xxx * -0.5F, 0.0F);
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃xxx * -85.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.0F, 1.0F, 0.0F, 0.0F);
      this.b(☃);
      float ☃xxxx = ns.a(☃ * ☃ * (float) Math.PI);
      float ☃xxxxx = ns.a(ns.c(☃) * (float) Math.PI);
      bfl.b(☃xxxx * -20.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃xxxxx * -20.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(☃xxxxx * -80.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(0.38F, 0.38F, 0.38F);
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-1.0F, -1.0F, 0.0F);
      bfl.a(0.015625F, 0.015625F, 0.015625F);
      this.c.P().a(a);
      bfx ☃xxxxxx = bfx.a();
      bfd ☃xxxxxxx = ☃xxxxxx.c();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      ☃xxxxxxx.a(7, bms.g);
      ☃xxxxxxx.b(-7.0, 135.0, 0.0).a(0.0, 1.0).d();
      ☃xxxxxxx.b(135.0, 135.0, 0.0).a(1.0, 1.0).d();
      ☃xxxxxxx.b(135.0, -7.0, 0.0).a(1.0, 0.0).d();
      ☃xxxxxxx.b(-7.0, -7.0, 0.0).a(0.0, 0.0).d();
      ☃xxxxxx.b();
      atg ☃xxxxxxxx = zy.bd.a(this.d, this.c.f);
      if (☃xxxxxxxx != null) {
         this.c.o.k().a(☃xxxxxxxx, false);
      }
   }

   private void a(bet var1, float var2, float var3) {
      float ☃ = -0.3F * ns.a(ns.c(☃) * (float) Math.PI);
      float ☃x = 0.4F * ns.a(ns.c(☃) * (float) Math.PI * 2.0F);
      float ☃xx = -0.4F * ns.a(☃ * (float) Math.PI);
      bfl.b(☃, ☃x, ☃xx);
      bfl.b(0.64000005F, -0.6F, -0.71999997F);
      bfl.b(0.0F, ☃ * -0.6F, 0.0F);
      bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
      float ☃xxx = ns.a(☃ * ☃ * (float) Math.PI);
      float ☃xxxx = ns.a(ns.c(☃) * (float) Math.PI);
      bfl.b(☃xxxx * 70.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃xxx * -20.0F, 0.0F, 0.0F, 1.0F);
      this.c.P().a(☃.i());
      bfl.b(-1.0F, 3.6F, 3.5F);
      bfl.b(120.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(200.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
      bfl.a(1.0F, 1.0F, 1.0F);
      bfl.b(5.6F, 0.0F, 0.0F);
      biv<bet> ☃xxxxx = this.g.a(this.c.h);
      bfl.p();
      bln ☃xxxxxx = (bln)☃xxxxx;
      ☃xxxxxx.b(this.c.h);
      bfl.o();
   }

   private void d(float var1) {
      float ☃ = -0.4F * ns.a(ns.c(☃) * (float) Math.PI);
      float ☃x = 0.2F * ns.a(ns.c(☃) * (float) Math.PI * 2.0F);
      float ☃xx = -0.2F * ns.a(☃ * (float) Math.PI);
      bfl.b(☃, ☃x, ☃xx);
   }

   private void a(bet var1, float var2) {
      float ☃ = ☃.bR() - ☃ + 1.0F;
      float ☃x = ☃ / this.d.l();
      float ☃xx = ns.e(ns.b(☃ / 4.0F * (float) Math.PI) * 0.1F);
      if (☃x >= 0.8F) {
         ☃xx = 0.0F;
      }

      bfl.b(0.0F, ☃xx, 0.0F);
      float ☃xxx = 1.0F - (float)Math.pow(☃x, 27.0);
      bfl.b(☃xxx * 0.6F, ☃xxx * -0.5F, ☃xxx * 0.0F);
      bfl.b(☃xxx * 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃xxx * 10.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(☃xxx * 30.0F, 0.0F, 0.0F, 1.0F);
   }

   private void b(float var1, float var2) {
      bfl.b(0.56F, -0.52F, -0.71999997F);
      bfl.b(0.0F, ☃ * -0.6F, 0.0F);
      bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
      float ☃ = ns.a(☃ * ☃ * (float) Math.PI);
      float ☃x = ns.a(ns.c(☃) * (float) Math.PI);
      bfl.b(☃ * -20.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃x * -20.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(☃x * -80.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(0.4F, 0.4F, 0.4F);
   }

   private void a(float var1, bet var2) {
      bfl.b(-18.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(-12.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-8.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(-0.9F, 0.2F, 0.0F);
      float ☃ = this.d.l() - (☃.bR() - ☃ + 1.0F);
      float ☃x = ☃ / 20.0F;
      ☃x = (☃x * ☃x + ☃x * 2.0F) / 3.0F;
      if (☃x > 1.0F) {
         ☃x = 1.0F;
      }

      if (☃x > 0.1F) {
         float ☃xx = ns.a((☃ - 0.1F) * 1.3F);
         float ☃xxx = ☃x - 0.1F;
         float ☃xxxx = ☃xx * ☃xxx;
         bfl.b(☃xxxx * 0.0F, ☃xxxx * 0.01F, ☃xxxx * 0.0F);
      }

      bfl.b(☃x * 0.0F, ☃x * 0.0F, ☃x * 0.1F);
      bfl.a(1.0F, 1.0F, 1.0F + ☃x * 0.2F);
   }

   private void d() {
      bfl.b(-0.5F, 0.2F, 0.0F);
      bfl.b(30.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-80.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(60.0F, 0.0F, 1.0F, 0.0F);
   }

   public void a(float var1) {
      float ☃ = 1.0F - (this.f + (this.e - this.f) * ☃);
      bet ☃x = this.c.h;
      float ☃xx = ☃x.l(☃);
      float ☃xxx = ☃x.B + (☃x.z - ☃x.B) * ☃;
      float ☃xxxx = ☃x.A + (☃x.y - ☃x.A) * ☃;
      this.a(☃xxx, ☃xxxx);
      this.a(☃x);
      this.a((bew)☃x, ☃);
      bfl.B();
      bfl.E();
      if (this.d != null) {
         if (this.d.b() == zy.bd) {
            this.a(☃x, ☃xxx, ☃, ☃xx);
         } else if (☃x.bR() > 0) {
            aba ☃xxxxx = this.d.m();
            switch (☃xxxxx) {
               case a:
                  this.b(☃, 0.0F);
                  break;
               case b:
               case c:
                  this.a(☃x, ☃);
                  this.b(☃, 0.0F);
                  break;
               case d:
                  this.b(☃, 0.0F);
                  this.d();
                  break;
               case e:
                  this.b(☃, 0.0F);
                  this.a(☃, ☃x);
            }
         } else {
            this.d(☃xx);
            this.b(☃, ☃xx);
         }

         this.a(☃x, this.d, bgr.b.c);
      } else if (!☃x.ax()) {
         this.a(☃x, ☃, ☃xx);
      }

      bfl.F();
      bfl.C();
      avc.a();
   }

   public void b(float var1) {
      bfl.c();
      if (this.c.h.aj()) {
         alz ☃ = this.c.f.p(new cj(this.c.h));
         wn ☃x = this.c.h;

         for (int ☃xx = 0; ☃xx < 8; ☃xx++) {
            double ☃xxx = ☃x.s + ((☃xx >> 0) % 2 - 0.5F) * ☃x.J * 0.8F;
            double ☃xxxx = ☃x.t + ((☃xx >> 1) % 2 - 0.5F) * 0.1F;
            double ☃xxxxx = ☃x.u + ((☃xx >> 2) % 2 - 0.5F) * ☃x.J * 0.8F;
            cj ☃xxxxxx = new cj(☃xxx, ☃xxxx + ☃x.aS(), ☃xxxxx);
            alz ☃xxxxxxx = this.c.f.p(☃xxxxxx);
            if (☃xxxxxxx.c().w()) {
               ☃ = ☃xxxxxxx;
            }
         }

         if (☃.c().b() != -1) {
            this.a(☃, this.c.ae().a().a(☃));
         }
      }

      if (!this.c.h.v()) {
         if (this.c.h.a(arm.h)) {
            this.e(☃);
         }

         if (this.c.h.at()) {
            this.f(☃);
         }
      }

      bfl.d();
   }

   private void a(float var1, bmi var2) {
      this.c.P().a(bmh.g);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      float ☃xx = 0.1F;
      bfl.c(0.1F, 0.1F, 0.1F, 0.5F);
      bfl.E();
      float ☃xxx = -1.0F;
      float ☃xxxx = 1.0F;
      float ☃xxxxx = -1.0F;
      float ☃xxxxxx = 1.0F;
      float ☃xxxxxxx = -0.5F;
      float ☃xxxxxxxx = ☃.e();
      float ☃xxxxxxxxx = ☃.f();
      float ☃xxxxxxxxxx = ☃.g();
      float ☃xxxxxxxxxxx = ☃.h();
      ☃x.a(7, bms.g);
      ☃x.b(-1.0, -1.0, -0.5).a((double)☃xxxxxxxxx, (double)☃xxxxxxxxxxx).d();
      ☃x.b(1.0, -1.0, -0.5).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxxx).d();
      ☃x.b(1.0, 1.0, -0.5).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃x.b(-1.0, 1.0, -0.5).a((double)☃xxxxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃.b();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void e(float var1) {
      this.c.P().a(b);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      float ☃xx = this.c.h.c(☃);
      bfl.c(☃xx, ☃xx, ☃xx, 0.5F);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.E();
      float ☃xxx = 4.0F;
      float ☃xxxx = -1.0F;
      float ☃xxxxx = 1.0F;
      float ☃xxxxxx = -1.0F;
      float ☃xxxxxxx = 1.0F;
      float ☃xxxxxxxx = -0.5F;
      float ☃xxxxxxxxx = -this.c.h.y / 64.0F;
      float ☃xxxxxxxxxx = this.c.h.z / 64.0F;
      ☃x.a(7, bms.g);
      ☃x.b(-1.0, -1.0, -0.5).a((double)(4.0F + ☃xxxxxxxxx), (double)(4.0F + ☃xxxxxxxxxx)).d();
      ☃x.b(1.0, -1.0, -0.5).a((double)(0.0F + ☃xxxxxxxxx), (double)(4.0F + ☃xxxxxxxxxx)).d();
      ☃x.b(1.0, 1.0, -0.5).a((double)(0.0F + ☃xxxxxxxxx), (double)(0.0F + ☃xxxxxxxxxx)).d();
      ☃x.b(-1.0, 1.0, -0.5).a((double)(4.0F + ☃xxxxxxxxx), (double)(0.0F + ☃xxxxxxxxxx)).d();
      ☃.b();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
   }

   private void f(float var1) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      bfl.c(1.0F, 1.0F, 1.0F, 0.9F);
      bfl.c(519);
      bfl.a(false);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      float ☃xx = 1.0F;

      for (int ☃xxx = 0; ☃xxx < 2; ☃xxx++) {
         bfl.E();
         bmi ☃xxxx = this.c.T().a("minecraft:blocks/fire_layer_1");
         this.c.P().a(bmh.g);
         float ☃xxxxx = ☃xxxx.e();
         float ☃xxxxxx = ☃xxxx.f();
         float ☃xxxxxxx = ☃xxxx.g();
         float ☃xxxxxxxx = ☃xxxx.h();
         float ☃xxxxxxxxx = (0.0F - ☃xx) / 2.0F;
         float ☃xxxxxxxxxx = ☃xxxxxxxxx + ☃xx;
         float ☃xxxxxxxxxxx = 0.0F - ☃xx / 2.0F;
         float ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx + ☃xx;
         float ☃xxxxxxxxxxxxx = -0.5F;
         bfl.b(-(☃xxx * 2 - 1) * 0.24F, -0.3F, 0.0F);
         bfl.b((☃xxx * 2 - 1) * 10.0F, 0.0F, 1.0F, 0.0F);
         ☃x.a(7, bms.g);
         ☃x.b((double)☃xxxxxxxxx, (double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).a((double)☃xxxxxx, (double)☃xxxxxxxx).d();
         ☃x.b((double)☃xxxxxxxxxx, (double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).a((double)☃xxxxx, (double)☃xxxxxxxx).d();
         ☃x.b((double)☃xxxxxxxxxx, (double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).a((double)☃xxxxx, (double)☃xxxxxxx).d();
         ☃x.b((double)☃xxxxxxxxx, (double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).a((double)☃xxxxxx, (double)☃xxxxxxx).d();
         ☃.b();
         bfl.F();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.a(true);
      bfl.c(515);
   }

   public void a() {
      this.f = this.e;
      wn ☃ = this.c.h;
      zx ☃x = ☃.bi.h();
      boolean ☃xx = false;
      if (this.d != null && ☃x != null) {
         if (!this.d.c(☃x)) {
            ☃xx = true;
         }
      } else if (this.d == null && ☃x == null) {
         ☃xx = false;
      } else {
         ☃xx = true;
      }

      float ☃xxx = 0.4F;
      float ☃xxxx = ☃xx ? 0.0F : 1.0F;
      float ☃xxxxx = ns.a(☃xxxx - this.e, -☃xxx, ☃xxx);
      this.e += ☃xxxxx;
      if (this.e < 0.1F) {
         this.d = ☃x;
         this.i = ☃.bi.c;
      }
   }

   public void b() {
      this.e = 0.0F;
   }

   public void c() {
      this.e = 0.0F;
   }
}
