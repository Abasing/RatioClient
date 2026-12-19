import java.util.Arrays;
import java.util.List;

public class ur extends pk {
   private static final List<us> d = Arrays.asList(
      new us(new zx(zy.T), 10).a(0.9F),
      new us(new zx(zy.aF), 10),
      new us(new zx(zy.aX), 10),
      new us(new zx(zy.bz), 10),
      new us(new zx(zy.F), 5),
      new us(new zx(zy.aR), 2).a(0.9F),
      new us(new zx(zy.z), 10),
      new us(new zx(zy.y), 5),
      new us(new zx(zy.aW, 10, zd.p.b()), 1),
      new us(new zx(afi.bR), 10),
      new us(new zx(zy.bt), 10)
   );
   private static final List<us> e = Arrays.asList(
      new us(new zx(afi.bx), 1),
      new us(new zx(zy.co), 1),
      new us(new zx(zy.aA), 1),
      new us(new zx(zy.f), 1).a(0.25F).a(),
      new us(new zx(zy.aR), 1).a(0.25F).a(),
      new us(new zx(zy.aL), 1).a()
   );
   private static final List<us> f = Arrays.asList(
      new us(new zx(zy.aU, 1, zp.a.a.a()), 60),
      new us(new zx(zy.aU, 1, zp.a.b.a()), 25),
      new us(new zx(zy.aU, 1, zp.a.c.a()), 2),
      new us(new zx(zy.aU, 1, zp.a.d.a()), 13)
   );
   private int g = -1;
   private int h = -1;
   private int i = -1;
   private afh ar;
   private boolean as;
   public int a;
   public wn b;
   private int at;
   private int au;
   private int av;
   private int aw;
   private int ax;
   private float ay;
   public pk c;
   private int az;
   private double aA;
   private double aB;
   private double aC;
   private double aD;
   private double aE;
   private double aF;
   private double aG;
   private double aH;

   public static List<us> j() {
      return f;
   }

   public ur(adm var1) {
      super(☃);
      this.a(0.25F, 0.25F);
      this.ah = true;
   }

   public ur(adm var1, double var2, double var4, double var6, wn var8) {
      this(☃);
      this.b(☃, ☃, ☃);
      this.ah = true;
      this.b = ☃;
      ☃.bG = this;
   }

   public ur(adm var1, wn var2) {
      super(☃);
      this.ah = true;
      this.b = ☃;
      this.b.bG = this;
      this.a(0.25F, 0.25F);
      this.b(☃.s, ☃.t + ☃.aS(), ☃.u, ☃.y, ☃.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      float ☃ = 0.4F;
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃;
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃;
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI) * ☃;
      this.c(this.v, this.w, this.x, 1.5F, 1.0F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double ☃ = this.aR().a() * 4.0;
      if (Double.isNaN(☃)) {
         ☃ = 4.0;
      }

      ☃ *= 64.0;
      return ☃ < ☃ * ☃;
   }

   public void c(double var1, double var3, double var5, float var7, float var8) {
      float ☃ = ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃);
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      float ☃x = ns.a(☃ * ☃ + ☃ * ☃);
      this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(☃, (double)☃x) * 180.0 / (float) Math.PI);
      this.at = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.aA = ☃;
      this.aB = ☃;
      this.aC = ☃;
      this.aD = ☃;
      this.aE = ☃;
      this.az = ☃;
      this.v = this.aF;
      this.w = this.aG;
      this.x = this.aH;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.aF = this.v = ☃;
      this.aG = this.w = ☃;
      this.aH = this.x = ☃;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.az > 0) {
         double ☃ = this.s + (this.aA - this.s) / this.az;
         double ☃x = this.t + (this.aB - this.t) / this.az;
         double ☃xx = this.u + (this.aC - this.u) / this.az;
         double ☃xxx = ns.g(this.aD - this.y);
         this.y = (float)(this.y + ☃xxx / this.az);
         this.z = (float)(this.z + (this.aE - this.z) / this.az);
         this.az--;
         this.b(☃, ☃x, ☃xx);
         this.b(this.y, this.z);
      } else {
         if (!this.o.D) {
            zx ☃ = this.b.bZ();
            if (this.b.I || !this.b.ai() || ☃ == null || ☃.b() != zy.aR || this.h(this.b) > 1024.0) {
               this.J();
               this.b.bG = null;
               return;
            }

            if (this.c != null) {
               if (!this.c.I) {
                  this.s = this.c.s;
                  double var10002 = this.c.K;
                  this.t = this.c.aR().b + var10002 * 0.8;
                  this.u = this.c.u;
                  return;
               }

               this.c = null;
            }
         }

         if (this.a > 0) {
            this.a--;
         }

         if (this.as) {
            if (this.o.p(new cj(this.g, this.h, this.i)).c() == this.ar) {
               this.at++;
               if (this.at == 1200) {
                  this.J();
               }

               return;
            }

            this.as = false;
            this.v = this.v * (this.V.nextFloat() * 0.2F);
            this.w = this.w * (this.V.nextFloat() * 0.2F);
            this.x = this.x * (this.V.nextFloat() * 0.2F);
            this.at = 0;
            this.au = 0;
         } else {
            this.au++;
         }

         aui ☃x = new aui(this.s, this.t, this.u);
         aui ☃xx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh ☃xxx = this.o.a(☃x, ☃xx);
         ☃x = new aui(this.s, this.t, this.u);
         ☃xx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (☃xxx != null) {
            ☃xx = new aui(☃xxx.c.a, ☃xxx.c.b, ☃xxx.c.c);
         }

         pk ☃xxxx = null;
         List<pk> ☃xxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double ☃xxxxxx = 0.0;

         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxxx.size(); ☃xxxxxxx++) {
            pk ☃xxxxxxxx = ☃xxxxx.get(☃xxxxxxx);
            if (☃xxxxxxxx.ad() && (☃xxxxxxxx != this.b || this.au >= 5)) {
               float ☃xxxxxxxxx = 0.3F;
               aug ☃xxxxxxxxxx = ☃xxxxxxxx.aR().b(☃xxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxx);
               auh ☃xxxxxxxxxxx = ☃xxxxxxxxxx.a(☃x, ☃xx);
               if (☃xxxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxxx = ☃x.g(☃xxxxxxxxxxx.c);
                  if (☃xxxxxxxxxxxx < ☃xxxxxx || ☃xxxxxx == 0.0) {
                     ☃xxxx = ☃xxxxxxxx;
                     ☃xxxxxx = ☃xxxxxxxxxxxx;
                  }
               }
            }
         }

         if (☃xxxx != null) {
            ☃xxx = new auh(☃xxxx);
         }

         if (☃xxx != null) {
            if (☃xxx.d != null) {
               if (☃xxx.d.a(ow.a(this, this.b), 0.0F)) {
                  this.c = ☃xxx.d;
               }
            } else {
               this.as = true;
            }
         }

         if (!this.as) {
            this.d(this.v, this.w, this.x);
            float ☃xxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
            this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
            this.z = (float)(ns.b(this.w, (double)☃xxxxxxxx) * 180.0 / (float) Math.PI);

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
            float ☃xxxxxxxxx = 0.92F;
            if (this.C || this.D) {
               ☃xxxxxxxxx = 0.5F;
            }

            int ☃xxxxxxxxxx = 5;
            double ☃xxxxxxxxxxx = 0.0;

            for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxxxxx; ☃xxxxxxxxxxxx++) {
               aug ☃xxxxxxxxxxxxx = this.aR();
               double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.e - ☃xxxxxxxxxxxxx.b;
               double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxx / ☃xxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b + ☃xxxxxxxxxxxxxx * (☃xxxxxxxxxxxx + 1) / ☃xxxxxxxxxx;
               aug ☃xxxxxxxxxxxxxxxxx = new aug(☃xxxxxxxxxxxxx.a, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx.c, ☃xxxxxxxxxxxxx.d, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx.f);
               if (this.o.b(☃xxxxxxxxxxxxxxxxx, arm.h)) {
                  ☃xxxxxxxxxxx += 1.0 / ☃xxxxxxxxxx;
               }
            }

            if (!this.o.D && ☃xxxxxxxxxxx > 0.0) {
               le ☃xxxxxxxxxxxxx = (le)this.o;
               int ☃xxxxxxxxxxxxxx = 1;
               cj ☃xxxxxxxxxxxxxxx = new cj(this).a();
               if (this.V.nextFloat() < 0.25F && this.o.C(☃xxxxxxxxxxxxxxx)) {
                  ☃xxxxxxxxxxxxxx = 2;
               }

               if (this.V.nextFloat() < 0.5F && !this.o.i(☃xxxxxxxxxxxxxxx)) {
                  ☃xxxxxxxxxxxxxx--;
               }

               if (this.av > 0) {
                  this.av--;
                  if (this.av <= 0) {
                     this.aw = 0;
                     this.ax = 0;
                  }
               } else if (this.ax > 0) {
                  this.ax -= ☃xxxxxxxxxxxxxx;
                  if (this.ax <= 0) {
                     this.w -= 0.2F;
                     this.a("random.splash", 0.25F, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
                     float ☃xxxxxxxxxxxxxxxx = ns.c(this.aR().b);
                     ☃xxxxxxxxxxxxx.a(cy.e, this.s, ☃xxxxxxxxxxxxxxxx + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     ☃xxxxxxxxxxxxx.a(cy.g, this.s, ☃xxxxxxxxxxxxxxxx + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     this.av = ns.a(this.V, 10, 30);
                  } else {
                     this.ay = (float)(this.ay + this.V.nextGaussian() * 4.0);
                     float ☃xxxxxxxxxxxxxxxx = this.ay * (float) (Math.PI / 180.0);
                     float ☃xxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxx);
                     float ☃xxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxx);
                     double ☃xxxxxxxxxxxxxxxxxxx = this.s + ☃xxxxxxxxxxxxxxxxx * this.ax * 0.1F;
                     double ☃xxxxxxxxxxxxxxxxxxxx = ns.c(this.aR().b) + 1.0F;
                     double ☃xxxxxxxxxxxxxxxxxxxxx = this.u + ☃xxxxxxxxxxxxxxxxxx * this.ax * 0.1F;
                     afh ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.p(
                           new cj((int)☃xxxxxxxxxxxxxxxxxxx, (int)☃xxxxxxxxxxxxxxxxxxxx - 1, (int)☃xxxxxxxxxxxxxxxxxxxxx)
                        )
                        .c();
                     if (☃xxxxxxxxxxxxxxxxxxxxxx == afi.j || ☃xxxxxxxxxxxxxxxxxxxxxx == afi.i) {
                        if (this.V.nextFloat() < 0.15F) {
                           ☃xxxxxxxxxxxxx.a(
                              cy.e,
                              ☃xxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxxx - 0.1F,
                              ☃xxxxxxxxxxxxxxxxxxxxx,
                              1,
                              ☃xxxxxxxxxxxxxxxxx,
                              0.1,
                              ☃xxxxxxxxxxxxxxxxxx,
                              0.0
                           );
                        }

                        float ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx * 0.04F;
                        float ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx * 0.04F;
                        ☃xxxxxxxxxxxxx.a(
                           cy.g,
                           ☃xxxxxxxxxxxxxxxxxxx,
                           ☃xxxxxxxxxxxxxxxxxxxx,
                           ☃xxxxxxxxxxxxxxxxxxxxx,
                           0,
                           ☃xxxxxxxxxxxxxxxxxxxxxxxx,
                           0.01,
                           -☃xxxxxxxxxxxxxxxxxxxxxxx,
                           1.0
                        );
                        ☃xxxxxxxxxxxxx.a(
                           cy.g,
                           ☃xxxxxxxxxxxxxxxxxxx,
                           ☃xxxxxxxxxxxxxxxxxxxx,
                           ☃xxxxxxxxxxxxxxxxxxxxx,
                           0,
                           -☃xxxxxxxxxxxxxxxxxxxxxxxx,
                           0.01,
                           ☃xxxxxxxxxxxxxxxxxxxxxxx,
                           1.0
                        );
                     }
                  }
               } else if (this.aw > 0) {
                  this.aw -= ☃xxxxxxxxxxxxxx;
                  float ☃xxxxxxxxxxxxxxxx = 0.15F;
                  if (this.aw < 20) {
                     ☃xxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxxxx + (20 - this.aw) * 0.05);
                  } else if (this.aw < 40) {
                     ☃xxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxxxx + (40 - this.aw) * 0.02);
                  } else if (this.aw < 60) {
                     ☃xxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxxxx + (60 - this.aw) * 0.01);
                  }

                  if (this.V.nextFloat() < ☃xxxxxxxxxxxxxxxx) {
                     float ☃xxxxxxxxxxxxxxxxx = ns.a(this.V, 0.0F, 360.0F) * (float) (Math.PI / 180.0);
                     float ☃xxxxxxxxxxxxxxxxxx = ns.a(this.V, 25.0F, 60.0F);
                     double ☃xxxxxxxxxxxxxxxxxxx = this.s + ns.a(☃xxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxx * 0.1F;
                     double ☃xxxxxxxxxxxxxxxxxxxx = ns.c(this.aR().b) + 1.0F;
                     double ☃xxxxxxxxxxxxxxxxxxxxx = this.u + ns.b(☃xxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxx * 0.1F;
                     afh ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.p(
                           new cj((int)☃xxxxxxxxxxxxxxxxxxx, (int)☃xxxxxxxxxxxxxxxxxxxx - 1, (int)☃xxxxxxxxxxxxxxxxxxxxx)
                        )
                        .c();
                     if (☃xxxxxxxxxxxxxxxxxxxxxx == afi.j || ☃xxxxxxxxxxxxxxxxxxxxxx == afi.i) {
                        ☃xxxxxxxxxxxxx.a(cy.f, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, 2 + this.V.nextInt(2), 0.1F, 0.0, 0.1F, 0.0);
                     }
                  }

                  if (this.aw <= 0) {
                     this.ay = ns.a(this.V, 0.0F, 360.0F);
                     this.ax = ns.a(this.V, 20, 80);
                  }
               } else {
                  this.aw = ns.a(this.V, 100, 900);
                  this.aw = this.aw - ack.h(this.b) * 20 * 5;
               }

               if (this.av > 0) {
                  this.w = this.w - this.V.nextFloat() * this.V.nextFloat() * this.V.nextFloat() * 0.2;
               }
            }

            double ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * 2.0 - 1.0;
            this.w += 0.04F * ☃xxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxx > 0.0) {
               ☃xxxxxxxxx = (float)(☃xxxxxxxxx * 0.9);
               this.w *= 0.8;
            }

            this.v *= ☃xxxxxxxxx;
            this.w *= ☃xxxxxxxxx;
            this.x *= ☃xxxxxxxxx;
            this.b(this.s, this.t, this.u);
         }
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("xTile", (short)this.g);
      ☃.a("yTile", (short)this.h);
      ☃.a("zTile", (short)this.i);
      jy ☃ = afh.c.c(this.ar);
      ☃.a("inTile", ☃ == null ? "" : ☃.toString());
      ☃.a("shake", (byte)this.a);
      ☃.a("inGround", (byte)(this.as ? 1 : 0));
   }

   @Override
   public void a(dn var1) {
      this.g = ☃.e("xTile");
      this.h = ☃.e("yTile");
      this.i = ☃.e("zTile");
      if (☃.b("inTile", 8)) {
         this.ar = afh.b(☃.j("inTile"));
      } else {
         this.ar = afh.c(☃.d("inTile") & 255);
      }

      this.a = ☃.d("shake") & 255;
      this.as = ☃.d("inGround") == 1;
   }

   public int l() {
      if (this.o.D) {
         return 0;
      } else {
         int ☃ = 0;
         if (this.c != null) {
            double ☃x = this.b.s - this.s;
            double ☃xx = this.b.t - this.t;
            double ☃xxx = this.b.u - this.u;
            double ☃xxxx = ns.a(☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx);
            double ☃xxxxx = 0.1;
            this.c.v += ☃x * ☃xxxxx;
            this.c.w = this.c.w + (☃xx * ☃xxxxx + ns.a(☃xxxx) * 0.08);
            this.c.x += ☃xxx * ☃xxxxx;
            ☃ = 3;
         } else if (this.av > 0) {
            uz ☃x = new uz(this.o, this.s, this.t, this.u, this.m());
            double ☃xx = this.b.s - this.s;
            double ☃xxx = this.b.t - this.t;
            double ☃xxxx = this.b.u - this.u;
            double ☃xxxxx = ns.a(☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx);
            double ☃xxxxxx = 0.1;
            ☃x.v = ☃xx * ☃xxxxxx;
            ☃x.w = ☃xxx * ☃xxxxxx + ns.a(☃xxxxx) * 0.08;
            ☃x.x = ☃xxxx * ☃xxxxxx;
            this.o.d(☃x);
            this.b.o.d(new pp(this.b.o, this.b.s, this.b.t + 0.5, this.b.u + 0.5, this.V.nextInt(6) + 1));
            ☃ = 1;
         }

         if (this.as) {
            ☃ = 2;
         }

         this.J();
         this.b.bG = null;
         return ☃;
      }
   }

   private zx m() {
      float ☃ = this.o.s.nextFloat();
      int ☃x = ack.g(this.b);
      int ☃xx = ack.h(this.b);
      float ☃xxx = 0.1F - ☃x * 0.025F - ☃xx * 0.01F;
      float ☃xxxx = 0.05F + ☃x * 0.01F - ☃xx * 0.01F;
      ☃xxx = ns.a(☃xxx, 0.0F, 1.0F);
      ☃xxxx = ns.a(☃xxxx, 0.0F, 1.0F);
      if (☃ < ☃xxx) {
         this.b.b(na.D);
         return oa.a(this.V, d).a(this.V);
      } else {
         ☃ -= ☃xxx;
         if (☃ < ☃xxxx) {
            this.b.b(na.E);
            return oa.a(this.V, e).a(this.V);
         } else {
            ☃ -= ☃xxxx;
            this.b.b(na.C);
            return oa.a(this.V, f).a(this.V);
         }
      }
   }

   @Override
   public void J() {
      super.J();
      if (this.b != null) {
         this.b.bG = null;
      }
   }
}
