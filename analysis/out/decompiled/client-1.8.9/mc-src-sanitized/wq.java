import java.util.List;

public class wq extends pk implements wv {
   private int d = -1;
   private int e = -1;
   private int f = -1;
   private afh g;
   private int h;
   private boolean i;
   public int a;
   public int b;
   public pk c;
   private int ar;
   private int as;
   private double at = 2.0;
   private int au;

   public wq(adm var1) {
      super(snowman);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
   }

   public wq(adm var1, double var2, double var4, double var6) {
      super(snowman);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
      this.b(snowman, snowman, snowman);
   }

   public wq(adm var1, pr var2, pr var3, float var4, float var5) {
      super(snowman);
      this.j = 10.0;
      this.c = snowman;
      if (snowman instanceof wn) {
         this.a = 1;
      }

      this.t = snowman.t + snowman.aS() - 0.1F;
      double snowman = snowman.s - snowman.s;
      double snowmanx = snowman.aR().b + snowman.K / 3.0F - this.t;
      double snowmanxx = snowman.u - snowman.u;
      double snowmanxxx = ns.a(snowman * snowman + snowmanxx * snowmanxx);
      if (!(snowmanxxx < 1.0E-7)) {
         float snowmanxxxx = (float)(ns.b(snowmanxx, snowman) * 180.0 / (float) Math.PI) - 90.0F;
         float snowmanxxxxx = (float)(-(ns.b(snowmanx, snowmanxxx) * 180.0 / (float) Math.PI));
         double snowmanxxxxxx = snowman / snowmanxxx;
         double snowmanxxxxxxx = snowmanxx / snowmanxxx;
         this.b(snowman.s + snowmanxxxxxx, this.t, snowman.u + snowmanxxxxxxx, snowmanxxxx, snowmanxxxxx);
         float snowmanxxxxxxxx = (float)(snowmanxxx * 0.2F);
         this.c(snowman, snowmanx + snowmanxxxxxxxx, snowmanxx, snowman, snowman);
      }
   }

   public wq(adm var1, pr var2, float var3) {
      super(snowman);
      this.j = 10.0;
      this.c = snowman;
      if (snowman instanceof wn) {
         this.a = 1;
      }

      this.a(0.5F, 0.5F);
      this.b(snowman.s, snowman.t + snowman.aS(), snowman.u, snowman.y, snowman.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI);
      this.c(this.v, this.w, this.x, snowman * 1.5F, 1.0F);
   }

   @Override
   protected void h() {
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float snowman = ns.a(snowman * snowman + snowman * snowman + snowman * snowman);
      snowman /= snowman;
      snowman /= snowman;
      snowman /= snowman;
      snowman += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * snowman;
      snowman *= snowman;
      snowman *= snowman;
      snowman *= snowman;
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      float snowmanx = ns.a(snowman * snowman + snowman * snowman);
      this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(snowman, (double)snowmanx) * 180.0 / (float) Math.PI);
      this.ar = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(snowman, snowman, snowman);
      this.b(snowman, snowman);
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      if (this.B == 0.0F && this.A == 0.0F) {
         float snowman = ns.a(snowman * snowman + snowman * snowman);
         this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(snowman, (double)snowman) * 180.0 / (float) Math.PI);
         this.B = this.z;
         this.A = this.y;
         this.b(this.s, this.t, this.u, this.y, this.z);
         this.ar = 0;
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (this.B == 0.0F && this.A == 0.0F) {
         float snowman = ns.a(this.v * this.v + this.x * this.x);
         this.A = this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(this.w, (double)snowman) * 180.0 / (float) Math.PI);
      }

      cj snowman = new cj(this.d, this.e, this.f);
      alz snowmanx = this.o.p(snowman);
      afh snowmanxx = snowmanx.c();
      if (snowmanxx.t() != arm.a) {
         snowmanxx.a((adq)this.o, snowman);
         aug snowmanxxx = snowmanxx.a(this.o, snowman, snowmanx);
         if (snowmanxxx != null && snowmanxxx.a(new aui(this.s, this.t, this.u))) {
            this.i = true;
         }
      }

      if (this.b > 0) {
         this.b--;
      }

      if (this.i) {
         int snowmanxxx = snowmanxx.c(snowmanx);
         if (snowmanxx == this.g && snowmanxxx == this.h) {
            this.ar++;
            if (this.ar >= 1200) {
               this.J();
            }
         } else {
            this.i = false;
            this.v = this.v * (this.V.nextFloat() * 0.2F);
            this.w = this.w * (this.V.nextFloat() * 0.2F);
            this.x = this.x * (this.V.nextFloat() * 0.2F);
            this.ar = 0;
            this.as = 0;
         }
      } else {
         this.as++;
         aui snowmanxxx = new aui(this.s, this.t, this.u);
         aui snowmanxxxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh snowmanxxxxx = this.o.a(snowmanxxx, snowmanxxxx, false, true, false);
         snowmanxxx = new aui(this.s, this.t, this.u);
         snowmanxxxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (snowmanxxxxx != null) {
            snowmanxxxx = new aui(snowmanxxxxx.c.a, snowmanxxxxx.c.b, snowmanxxxxx.c.c);
         }

         pk snowmanxxxxxx = null;
         List<pk> snowmanxxxxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double snowmanxxxxxxxx = 0.0;

         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanxxxxxxx.size(); snowmanxxxxxxxxx++) {
            pk snowmanxxxxxxxxxx = snowmanxxxxxxx.get(snowmanxxxxxxxxx);
            if (snowmanxxxxxxxxxx.ad() && (snowmanxxxxxxxxxx != this.c || this.as >= 5)) {
               float snowmanxxxxxxxxxxx = 0.3F;
               aug snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.aR().b(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxx);
               auh snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.a(snowmanxxx, snowmanxxxx);
               if (snowmanxxxxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxxxxx = snowmanxxx.g(snowmanxxxxxxxxxxxxx.c);
                  if (snowmanxxxxxxxxxxxxxx < snowmanxxxxxxxx || snowmanxxxxxxxx == 0.0) {
                     snowmanxxxxxx = snowmanxxxxxxxxxx;
                     snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxx;
                  }
               }
            }
         }

         if (snowmanxxxxxx != null) {
            snowmanxxxxx = new auh(snowmanxxxxxx);
         }

         if (snowmanxxxxx != null && snowmanxxxxx.d != null && snowmanxxxxx.d instanceof wn) {
            wn snowmanxxxxxxxxxx = (wn)snowmanxxxxx.d;
            if (snowmanxxxxxxxxxx.bA.a || this.c instanceof wn && !((wn)this.c).a(snowmanxxxxxxxxxx)) {
               snowmanxxxxx = null;
            }
         }

         if (snowmanxxxxx != null) {
            if (snowmanxxxxx.d != null) {
               float snowmanxxxxxxxxxx = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               int snowmanxxxxxxxxxxx = ns.f(snowmanxxxxxxxxxx * this.at);
               if (this.l()) {
                  snowmanxxxxxxxxxxx += this.V.nextInt(snowmanxxxxxxxxxxx / 2 + 2);
               }

               ow snowmanxxxxxxxxxxxx;
               if (this.c == null) {
                  snowmanxxxxxxxxxxxx = ow.a(this, this);
               } else {
                  snowmanxxxxxxxxxxxx = ow.a(this, this.c);
               }

               if (this.at() && !(snowmanxxxxx.d instanceof vo)) {
                  snowmanxxxxx.d.e(5);
               }

               if (snowmanxxxxx.d.a(snowmanxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxx)) {
                  if (snowmanxxxxx.d instanceof pr) {
                     pr snowmanxxxxxxxxxxxxx = (pr)snowmanxxxxx.d;
                     if (!this.o.D) {
                        snowmanxxxxxxxxxxxxx.o(snowmanxxxxxxxxxxxxx.bv() + 1);
                     }

                     if (this.au > 0) {
                        float snowmanxxxxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
                        if (snowmanxxxxxxxxxxxxxx > 0.0F) {
                           snowmanxxxxx.d.g(this.v * this.au * 0.6F / snowmanxxxxxxxxxxxxxx, 0.1, this.x * this.au * 0.6F / snowmanxxxxxxxxxxxxxx);
                        }
                     }

                     if (this.c instanceof pr) {
                        ack.a(snowmanxxxxxxxxxxxxx, this.c);
                        ack.b((pr)this.c, snowmanxxxxxxxxxxxxx);
                     }

                     if (this.c != null && snowmanxxxxx.d != this.c && snowmanxxxxx.d instanceof wn && this.c instanceof lf) {
                        ((lf)this.c).a.a(new gm(6, 0.0F));
                     }
                  }

                  this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
                  if (!(snowmanxxxxx.d instanceof vo)) {
                     this.J();
                  }
               } else {
                  this.v *= -0.1F;
                  this.w *= -0.1F;
                  this.x *= -0.1F;
                  this.y += 180.0F;
                  this.A += 180.0F;
                  this.as = 0;
               }
            } else {
               cj snowmanxxxxxxxxxxxxxx = snowmanxxxxx.a();
               this.d = snowmanxxxxxxxxxxxxxx.n();
               this.e = snowmanxxxxxxxxxxxxxx.o();
               this.f = snowmanxxxxxxxxxxxxxx.p();
               alz snowmanxxxxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxxxxx);
               this.g = snowmanxxxxxxxxxxxxxxx.c();
               this.h = this.g.c(snowmanxxxxxxxxxxxxxxx);
               this.v = (float)(snowmanxxxxx.c.a - this.s);
               this.w = (float)(snowmanxxxxx.c.b - this.t);
               this.x = (float)(snowmanxxxxx.c.c - this.u);
               float snowmanxxxxxxxxxxxxxxxx = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               this.s = this.s - this.v / snowmanxxxxxxxxxxxxxxxx * 0.05F;
               this.t = this.t - this.w / snowmanxxxxxxxxxxxxxxxx * 0.05F;
               this.u = this.u - this.x / snowmanxxxxxxxxxxxxxxxx * 0.05F;
               this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
               this.i = true;
               this.b = 7;
               this.a(false);
               if (this.g.t() != arm.a) {
                  this.g.a(this.o, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, this);
               }
            }
         }

         if (this.l()) {
            for (int snowmanxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxx++) {
               this.o
                  .a(
                     cy.j,
                     this.s + this.v * snowmanxxxxxxxxxxxxxx / 4.0,
                     this.t + this.w * snowmanxxxxxxxxxxxxxx / 4.0,
                     this.u + this.x * snowmanxxxxxxxxxxxxxx / 4.0,
                     -this.v,
                     -this.w + 0.2,
                     -this.x
                  );
            }
         }

         this.s = this.s + this.v;
         this.t = this.t + this.w;
         this.u = this.u + this.x;
         float snowmanxxxxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
         this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
         this.z = (float)(ns.b(this.w, (double)snowmanxxxxxxxxxxxxxx) * 180.0 / (float) Math.PI);

         while (this.z - this.B < -180.0F) {
            this.B -= 360.0F;
         }

         while (this.z - this.B >= 180.0F) {
            this.B += 360.0F;
         }

         while (this.y - this.A < -180.0F) {
            this.A -= 360.0F;
         }

         while (this.y - this.A >= 180.0F) {
            this.A += 360.0F;
         }

         this.z = this.B + (this.z - this.B) * 0.2F;
         this.y = this.A + (this.y - this.A) * 0.2F;
         float snowmanxxxxxxxxxxxxxxx = 0.99F;
         float snowmanxxxxxxxxxxxxxxxx = 0.05F;
         if (this.V()) {
            for (int snowmanxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxx++) {
               float snowmanxxxxxxxxxxxxxxxxxx = 0.25F;
               this.o
                  .a(
                     cy.e,
                     this.s - this.v * snowmanxxxxxxxxxxxxxxxxxx,
                     this.t - this.w * snowmanxxxxxxxxxxxxxxxxxx,
                     this.u - this.x * snowmanxxxxxxxxxxxxxxxxxx,
                     this.v,
                     this.w,
                     this.x
                  );
            }

            snowmanxxxxxxxxxxxxxxx = 0.6F;
         }

         if (this.U()) {
            this.N();
         }

         this.v *= snowmanxxxxxxxxxxxxxxx;
         this.w *= snowmanxxxxxxxxxxxxxxx;
         this.x *= snowmanxxxxxxxxxxxxxxx;
         this.w -= snowmanxxxxxxxxxxxxxxxx;
         this.b(this.s, this.t, this.u);
         this.Q();
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("xTile", (short)this.d);
      snowman.a("yTile", (short)this.e);
      snowman.a("zTile", (short)this.f);
      snowman.a("life", (short)this.ar);
      jy snowman = afh.c.c(this.g);
      snowman.a("inTile", snowman == null ? "" : snowman.toString());
      snowman.a("inData", (byte)this.h);
      snowman.a("shake", (byte)this.b);
      snowman.a("inGround", (byte)(this.i ? 1 : 0));
      snowman.a("pickup", (byte)this.a);
      snowman.a("damage", this.at);
   }

   @Override
   public void a(dn var1) {
      this.d = snowman.e("xTile");
      this.e = snowman.e("yTile");
      this.f = snowman.e("zTile");
      this.ar = snowman.e("life");
      if (snowman.b("inTile", 8)) {
         this.g = afh.b(snowman.j("inTile"));
      } else {
         this.g = afh.c(snowman.d("inTile") & 255);
      }

      this.h = snowman.d("inData") & 255;
      this.b = snowman.d("shake") & 255;
      this.i = snowman.d("inGround") == 1;
      if (snowman.b("damage", 99)) {
         this.at = snowman.i("damage");
      }

      if (snowman.b("pickup", 99)) {
         this.a = snowman.d("pickup");
      } else if (snowman.b("player", 99)) {
         this.a = snowman.n("player") ? 1 : 0;
      }
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D && this.i && this.b <= 0) {
         boolean snowman = this.a == 1 || this.a == 2 && snowman.bA.d;
         if (this.a == 1 && !snowman.bi.a(new zx(zy.g, 1))) {
            snowman = false;
         }

         if (snowman) {
            this.a("random.pop", 0.2F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            snowman.a(this, 1);
            this.J();
         }
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public void b(double var1) {
      this.at = snowman;
   }

   public double j() {
      return this.at;
   }

   public void a(int var1) {
      this.au = snowman;
   }

   @Override
   public boolean aD() {
      return false;
   }

   @Override
   public float aS() {
      return 0.0F;
   }

   public void a(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 1));
      } else {
         this.ac.b(16, (byte)(snowman & -2));
      }
   }

   public boolean l() {
      byte snowman = this.ac.a(16);
      return (snowman & 1) != 0;
   }
}
