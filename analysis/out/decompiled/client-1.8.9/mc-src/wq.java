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
      super(☃);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
   }

   public wq(adm var1, double var2, double var4, double var6) {
      super(☃);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
      this.b(☃, ☃, ☃);
   }

   public wq(adm var1, pr var2, pr var3, float var4, float var5) {
      super(☃);
      this.j = 10.0;
      this.c = ☃;
      if (☃ instanceof wn) {
         this.a = 1;
      }

      this.t = ☃.t + ☃.aS() - 0.1F;
      double ☃ = ☃.s - ☃.s;
      double ☃x = ☃.aR().b + ☃.K / 3.0F - this.t;
      double ☃xx = ☃.u - ☃.u;
      double ☃xxx = ns.a(☃ * ☃ + ☃xx * ☃xx);
      if (!(☃xxx < 1.0E-7)) {
         float ☃xxxx = (float)(ns.b(☃xx, ☃) * 180.0 / (float) Math.PI) - 90.0F;
         float ☃xxxxx = (float)(-(ns.b(☃x, ☃xxx) * 180.0 / (float) Math.PI));
         double ☃xxxxxx = ☃ / ☃xxx;
         double ☃xxxxxxx = ☃xx / ☃xxx;
         this.b(☃.s + ☃xxxxxx, this.t, ☃.u + ☃xxxxxxx, ☃xxxx, ☃xxxxx);
         float ☃xxxxxxxx = (float)(☃xxx * 0.2F);
         this.c(☃, ☃x + ☃xxxxxxxx, ☃xx, ☃, ☃);
      }
   }

   public wq(adm var1, pr var2, float var3) {
      super(☃);
      this.j = 10.0;
      this.c = ☃;
      if (☃ instanceof wn) {
         this.a = 1;
      }

      this.a(0.5F, 0.5F);
      this.b(☃.s, ☃.t + ☃.aS(), ☃.u, ☃.y, ☃.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI);
      this.c(this.v, this.w, this.x, ☃ * 1.5F, 1.0F);
   }

   @Override
   protected void h() {
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float ☃ = ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃);
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      float ☃x = ns.a(☃ * ☃ + ☃ * ☃);
      this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(☃, (double)☃x) * 180.0 / (float) Math.PI);
      this.ar = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(☃, ☃, ☃);
      this.b(☃, ☃);
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      if (this.B == 0.0F && this.A == 0.0F) {
         float ☃ = ns.a(☃ * ☃ + ☃ * ☃);
         this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(☃, (double)☃) * 180.0 / (float) Math.PI);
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
         float ☃ = ns.a(this.v * this.v + this.x * this.x);
         this.A = this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(this.w, (double)☃) * 180.0 / (float) Math.PI);
      }

      cj ☃ = new cj(this.d, this.e, this.f);
      alz ☃x = this.o.p(☃);
      afh ☃xx = ☃x.c();
      if (☃xx.t() != arm.a) {
         ☃xx.a((adq)this.o, ☃);
         aug ☃xxx = ☃xx.a(this.o, ☃, ☃x);
         if (☃xxx != null && ☃xxx.a(new aui(this.s, this.t, this.u))) {
            this.i = true;
         }
      }

      if (this.b > 0) {
         this.b--;
      }

      if (this.i) {
         int ☃xxx = ☃xx.c(☃x);
         if (☃xx == this.g && ☃xxx == this.h) {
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
         aui ☃xxx = new aui(this.s, this.t, this.u);
         aui ☃xxxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh ☃xxxxx = this.o.a(☃xxx, ☃xxxx, false, true, false);
         ☃xxx = new aui(this.s, this.t, this.u);
         ☃xxxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (☃xxxxx != null) {
            ☃xxxx = new aui(☃xxxxx.c.a, ☃xxxxx.c.b, ☃xxxxx.c.c);
         }

         pk ☃xxxxxx = null;
         List<pk> ☃xxxxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double ☃xxxxxxxx = 0.0;

         for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃xxxxxxx.size(); ☃xxxxxxxxx++) {
            pk ☃xxxxxxxxxx = ☃xxxxxxx.get(☃xxxxxxxxx);
            if (☃xxxxxxxxxx.ad() && (☃xxxxxxxxxx != this.c || this.as >= 5)) {
               float ☃xxxxxxxxxxx = 0.3F;
               aug ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.aR().b(☃xxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxx);
               auh ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.a(☃xxx, ☃xxxx);
               if (☃xxxxxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxxxxx = ☃xxx.g(☃xxxxxxxxxxxxx.c);
                  if (☃xxxxxxxxxxxxxx < ☃xxxxxxxx || ☃xxxxxxxx == 0.0) {
                     ☃xxxxxx = ☃xxxxxxxxxx;
                     ☃xxxxxxxx = ☃xxxxxxxxxxxxxx;
                  }
               }
            }
         }

         if (☃xxxxxx != null) {
            ☃xxxxx = new auh(☃xxxxxx);
         }

         if (☃xxxxx != null && ☃xxxxx.d != null && ☃xxxxx.d instanceof wn) {
            wn ☃xxxxxxxxxx = (wn)☃xxxxx.d;
            if (☃xxxxxxxxxx.bA.a || this.c instanceof wn && !((wn)this.c).a(☃xxxxxxxxxx)) {
               ☃xxxxx = null;
            }
         }

         if (☃xxxxx != null) {
            if (☃xxxxx.d != null) {
               float ☃xxxxxxxxxx = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               int ☃xxxxxxxxxxx = ns.f(☃xxxxxxxxxx * this.at);
               if (this.l()) {
                  ☃xxxxxxxxxxx += this.V.nextInt(☃xxxxxxxxxxx / 2 + 2);
               }

               ow ☃xxxxxxxxxxxx;
               if (this.c == null) {
                  ☃xxxxxxxxxxxx = ow.a(this, this);
               } else {
                  ☃xxxxxxxxxxxx = ow.a(this, this.c);
               }

               if (this.at() && !(☃xxxxx.d instanceof vo)) {
                  ☃xxxxx.d.e(5);
               }

               if (☃xxxxx.d.a(☃xxxxxxxxxxxx, (float)☃xxxxxxxxxxx)) {
                  if (☃xxxxx.d instanceof pr) {
                     pr ☃xxxxxxxxxxxxx = (pr)☃xxxxx.d;
                     if (!this.o.D) {
                        ☃xxxxxxxxxxxxx.o(☃xxxxxxxxxxxxx.bv() + 1);
                     }

                     if (this.au > 0) {
                        float ☃xxxxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
                        if (☃xxxxxxxxxxxxxx > 0.0F) {
                           ☃xxxxx.d.g(this.v * this.au * 0.6F / ☃xxxxxxxxxxxxxx, 0.1, this.x * this.au * 0.6F / ☃xxxxxxxxxxxxxx);
                        }
                     }

                     if (this.c instanceof pr) {
                        ack.a(☃xxxxxxxxxxxxx, this.c);
                        ack.b((pr)this.c, ☃xxxxxxxxxxxxx);
                     }

                     if (this.c != null && ☃xxxxx.d != this.c && ☃xxxxx.d instanceof wn && this.c instanceof lf) {
                        ((lf)this.c).a.a(new gm(6, 0.0F));
                     }
                  }

                  this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
                  if (!(☃xxxxx.d instanceof vo)) {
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
               cj ☃xxxxxxxxxxxxxx = ☃xxxxx.a();
               this.d = ☃xxxxxxxxxxxxxx.n();
               this.e = ☃xxxxxxxxxxxxxx.o();
               this.f = ☃xxxxxxxxxxxxxx.p();
               alz ☃xxxxxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxxxxx);
               this.g = ☃xxxxxxxxxxxxxxx.c();
               this.h = this.g.c(☃xxxxxxxxxxxxxxx);
               this.v = (float)(☃xxxxx.c.a - this.s);
               this.w = (float)(☃xxxxx.c.b - this.t);
               this.x = (float)(☃xxxxx.c.c - this.u);
               float ☃xxxxxxxxxxxxxxxx = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               this.s = this.s - this.v / ☃xxxxxxxxxxxxxxxx * 0.05F;
               this.t = this.t - this.w / ☃xxxxxxxxxxxxxxxx * 0.05F;
               this.u = this.u - this.x / ☃xxxxxxxxxxxxxxxx * 0.05F;
               this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
               this.i = true;
               this.b = 7;
               this.a(false);
               if (this.g.t() != arm.a) {
                  this.g.a(this.o, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, this);
               }
            }
         }

         if (this.l()) {
            for (int ☃xxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxx++) {
               this.o
                  .a(
                     cy.j,
                     this.s + this.v * ☃xxxxxxxxxxxxxx / 4.0,
                     this.t + this.w * ☃xxxxxxxxxxxxxx / 4.0,
                     this.u + this.x * ☃xxxxxxxxxxxxxx / 4.0,
                     -this.v,
                     -this.w + 0.2,
                     -this.x
                  );
            }
         }

         this.s = this.s + this.v;
         this.t = this.t + this.w;
         this.u = this.u + this.x;
         float ☃xxxxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
         this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
         this.z = (float)(ns.b(this.w, (double)☃xxxxxxxxxxxxxx) * 180.0 / (float) Math.PI);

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
         float ☃xxxxxxxxxxxxxxx = 0.99F;
         float ☃xxxxxxxxxxxxxxxx = 0.05F;
         if (this.V()) {
            for (int ☃xxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxx++) {
               float ☃xxxxxxxxxxxxxxxxxx = 0.25F;
               this.o
                  .a(
                     cy.e,
                     this.s - this.v * ☃xxxxxxxxxxxxxxxxxx,
                     this.t - this.w * ☃xxxxxxxxxxxxxxxxxx,
                     this.u - this.x * ☃xxxxxxxxxxxxxxxxxx,
                     this.v,
                     this.w,
                     this.x
                  );
            }

            ☃xxxxxxxxxxxxxxx = 0.6F;
         }

         if (this.U()) {
            this.N();
         }

         this.v *= ☃xxxxxxxxxxxxxxx;
         this.w *= ☃xxxxxxxxxxxxxxx;
         this.x *= ☃xxxxxxxxxxxxxxx;
         this.w -= ☃xxxxxxxxxxxxxxxx;
         this.b(this.s, this.t, this.u);
         this.Q();
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("xTile", (short)this.d);
      ☃.a("yTile", (short)this.e);
      ☃.a("zTile", (short)this.f);
      ☃.a("life", (short)this.ar);
      jy ☃ = afh.c.c(this.g);
      ☃.a("inTile", ☃ == null ? "" : ☃.toString());
      ☃.a("inData", (byte)this.h);
      ☃.a("shake", (byte)this.b);
      ☃.a("inGround", (byte)(this.i ? 1 : 0));
      ☃.a("pickup", (byte)this.a);
      ☃.a("damage", this.at);
   }

   @Override
   public void a(dn var1) {
      this.d = ☃.e("xTile");
      this.e = ☃.e("yTile");
      this.f = ☃.e("zTile");
      this.ar = ☃.e("life");
      if (☃.b("inTile", 8)) {
         this.g = afh.b(☃.j("inTile"));
      } else {
         this.g = afh.c(☃.d("inTile") & 255);
      }

      this.h = ☃.d("inData") & 255;
      this.b = ☃.d("shake") & 255;
      this.i = ☃.d("inGround") == 1;
      if (☃.b("damage", 99)) {
         this.at = ☃.i("damage");
      }

      if (☃.b("pickup", 99)) {
         this.a = ☃.d("pickup");
      } else if (☃.b("player", 99)) {
         this.a = ☃.n("player") ? 1 : 0;
      }
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D && this.i && this.b <= 0) {
         boolean ☃ = this.a == 1 || this.a == 2 && ☃.bA.d;
         if (this.a == 1 && !☃.bi.a(new zx(zy.g, 1))) {
            ☃ = false;
         }

         if (☃) {
            this.a("random.pop", 0.2F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            ☃.a(this, 1);
            this.J();
         }
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public void b(double var1) {
      this.at = ☃;
   }

   public double j() {
      return this.at;
   }

   public void a(int var1) {
      this.au = ☃;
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
      byte ☃ = this.ac.a(16);
      if (☃) {
         this.ac.b(16, (byte)(☃ | 1));
      } else {
         this.ac.b(16, (byte)(☃ & -2));
      }
   }

   public boolean l() {
      byte ☃ = this.ac.a(16);
      return (☃ & 1) != 0;
   }
}
