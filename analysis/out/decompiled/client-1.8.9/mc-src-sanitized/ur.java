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
      super(snowman);
      this.a(0.25F, 0.25F);
      this.ah = true;
   }

   public ur(adm var1, double var2, double var4, double var6, wn var8) {
      this(snowman);
      this.b(snowman, snowman, snowman);
      this.ah = true;
      this.b = snowman;
      snowman.bG = this;
   }

   public ur(adm var1, wn var2) {
      super(snowman);
      this.ah = true;
      this.b = snowman;
      this.b.bG = this;
      this.a(0.25F, 0.25F);
      this.b(snowman.s, snowman.t + snowman.aS(), snowman.u, snowman.y, snowman.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      float snowman = 0.4F;
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowman;
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowman;
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI) * snowman;
      this.c(this.v, this.w, this.x, 1.5F, 1.0F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double snowman = this.aR().a() * 4.0;
      if (Double.isNaN(snowman)) {
         snowman = 4.0;
      }

      snowman *= 64.0;
      return snowman < snowman * snowman;
   }

   public void c(double var1, double var3, double var5, float var7, float var8) {
      float snowman = ns.a(snowman * snowman + snowman * snowman + snowman * snowman);
      snowman /= snowman;
      snowman /= snowman;
      snowman /= snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman *= snowman;
      snowman *= snowman;
      snowman *= snowman;
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      float snowmanx = ns.a(snowman * snowman + snowman * snowman);
      this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(snowman, (double)snowmanx) * 180.0 / (float) Math.PI);
      this.at = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.aA = snowman;
      this.aB = snowman;
      this.aC = snowman;
      this.aD = snowman;
      this.aE = snowman;
      this.az = snowman;
      this.v = this.aF;
      this.w = this.aG;
      this.x = this.aH;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.aF = this.v = snowman;
      this.aG = this.w = snowman;
      this.aH = this.x = snowman;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.az > 0) {
         double snowman = this.s + (this.aA - this.s) / this.az;
         double snowmanx = this.t + (this.aB - this.t) / this.az;
         double snowmanxx = this.u + (this.aC - this.u) / this.az;
         double snowmanxxx = ns.g(this.aD - this.y);
         this.y = (float)(this.y + snowmanxxx / this.az);
         this.z = (float)(this.z + (this.aE - this.z) / this.az);
         this.az--;
         this.b(snowman, snowmanx, snowmanxx);
         this.b(this.y, this.z);
      } else {
         if (!this.o.D) {
            zx snowman = this.b.bZ();
            if (this.b.I || !this.b.ai() || snowman == null || snowman.b() != zy.aR || this.h(this.b) > 1024.0) {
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

         aui snowmanx = new aui(this.s, this.t, this.u);
         aui snowmanxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh snowmanxxx = this.o.a(snowmanx, snowmanxx);
         snowmanx = new aui(this.s, this.t, this.u);
         snowmanxx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (snowmanxxx != null) {
            snowmanxx = new aui(snowmanxxx.c.a, snowmanxxx.c.b, snowmanxxx.c.c);
         }

         pk snowmanxxxx = null;
         List<pk> snowmanxxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double snowmanxxxxxx = 0.0;

         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxxx.size(); snowmanxxxxxxx++) {
            pk snowmanxxxxxxxx = snowmanxxxxx.get(snowmanxxxxxxx);
            if (snowmanxxxxxxxx.ad() && (snowmanxxxxxxxx != this.b || this.au >= 5)) {
               float snowmanxxxxxxxxx = 0.3F;
               aug snowmanxxxxxxxxxx = snowmanxxxxxxxx.aR().b(snowmanxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxx);
               auh snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.a(snowmanx, snowmanxx);
               if (snowmanxxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxxx = snowmanx.g(snowmanxxxxxxxxxxx.c);
                  if (snowmanxxxxxxxxxxxx < snowmanxxxxxx || snowmanxxxxxx == 0.0) {
                     snowmanxxxx = snowmanxxxxxxxx;
                     snowmanxxxxxx = snowmanxxxxxxxxxxxx;
                  }
               }
            }
         }

         if (snowmanxxxx != null) {
            snowmanxxx = new auh(snowmanxxxx);
         }

         if (snowmanxxx != null) {
            if (snowmanxxx.d != null) {
               if (snowmanxxx.d.a(ow.a(this, this.b), 0.0F)) {
                  this.c = snowmanxxx.d;
               }
            } else {
               this.as = true;
            }
         }

         if (!this.as) {
            this.d(this.v, this.w, this.x);
            float snowmanxxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
            this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
            this.z = (float)(ns.b(this.w, (double)snowmanxxxxxxxx) * 180.0 / (float) Math.PI);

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
            float snowmanxxxxxxxxx = 0.92F;
            if (this.C || this.D) {
               snowmanxxxxxxxxx = 0.5F;
            }

            int snowmanxxxxxxxxxx = 5;
            double snowmanxxxxxxxxxxx = 0.0;

            for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxx++) {
               aug snowmanxxxxxxxxxxxxx = this.aR();
               double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.e - snowmanxxxxxxxxxxxxx.b;
               double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxx / snowmanxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b + snowmanxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxx + 1) / snowmanxxxxxxxxxx;
               aug snowmanxxxxxxxxxxxxxxxxx = new aug(snowmanxxxxxxxxxxxxx.a, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.c, snowmanxxxxxxxxxxxxx.d, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.f);
               if (this.o.b(snowmanxxxxxxxxxxxxxxxxx, arm.h)) {
                  snowmanxxxxxxxxxxx += 1.0 / snowmanxxxxxxxxxx;
               }
            }

            if (!this.o.D && snowmanxxxxxxxxxxx > 0.0) {
               le snowmanxxxxxxxxxxxxx = (le)this.o;
               int snowmanxxxxxxxxxxxxxx = 1;
               cj snowmanxxxxxxxxxxxxxxx = new cj(this).a();
               if (this.V.nextFloat() < 0.25F && this.o.C(snowmanxxxxxxxxxxxxxxx)) {
                  snowmanxxxxxxxxxxxxxx = 2;
               }

               if (this.V.nextFloat() < 0.5F && !this.o.i(snowmanxxxxxxxxxxxxxxx)) {
                  snowmanxxxxxxxxxxxxxx--;
               }

               if (this.av > 0) {
                  this.av--;
                  if (this.av <= 0) {
                     this.aw = 0;
                     this.ax = 0;
                  }
               } else if (this.ax > 0) {
                  this.ax -= snowmanxxxxxxxxxxxxxx;
                  if (this.ax <= 0) {
                     this.w -= 0.2F;
                     this.a("random.splash", 0.25F, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
                     float snowmanxxxxxxxxxxxxxxxx = ns.c(this.aR().b);
                     snowmanxxxxxxxxxxxxx.a(cy.e, this.s, snowmanxxxxxxxxxxxxxxxx + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     snowmanxxxxxxxxxxxxx.a(cy.g, this.s, snowmanxxxxxxxxxxxxxxxx + 1.0F, this.u, (int)(1.0F + this.J * 20.0F), this.J, 0.0, this.J, 0.2F);
                     this.av = ns.a(this.V, 10, 30);
                  } else {
                     this.ay = (float)(this.ay + this.V.nextGaussian() * 4.0);
                     float snowmanxxxxxxxxxxxxxxxx = this.ay * (float) (Math.PI / 180.0);
                     float snowmanxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxx);
                     float snowmanxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxx);
                     double snowmanxxxxxxxxxxxxxxxxxxx = this.s + snowmanxxxxxxxxxxxxxxxxx * this.ax * 0.1F;
                     double snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(this.aR().b) + 1.0F;
                     double snowmanxxxxxxxxxxxxxxxxxxxxx = this.u + snowmanxxxxxxxxxxxxxxxxxx * this.ax * 0.1F;
                     afh snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.p(
                           new cj((int)snowmanxxxxxxxxxxxxxxxxxxx, (int)snowmanxxxxxxxxxxxxxxxxxxxx - 1, (int)snowmanxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .c();
                     if (snowmanxxxxxxxxxxxxxxxxxxxxxx == afi.j || snowmanxxxxxxxxxxxxxxxxxxxxxx == afi.i) {
                        if (this.V.nextFloat() < 0.15F) {
                           snowmanxxxxxxxxxxxxx.a(
                              cy.e,
                              snowmanxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxxx - 0.1F,
                              snowmanxxxxxxxxxxxxxxxxxxxxx,
                              1,
                              snowmanxxxxxxxxxxxxxxxxx,
                              0.1,
                              snowmanxxxxxxxxxxxxxxxxxx,
                              0.0
                           );
                        }

                        float snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx * 0.04F;
                        float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx * 0.04F;
                        snowmanxxxxxxxxxxxxx.a(
                           cy.g,
                           snowmanxxxxxxxxxxxxxxxxxxx,
                           snowmanxxxxxxxxxxxxxxxxxxxx,
                           snowmanxxxxxxxxxxxxxxxxxxxxx,
                           0,
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                           0.01,
                           -snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                           1.0
                        );
                        snowmanxxxxxxxxxxxxx.a(
                           cy.g,
                           snowmanxxxxxxxxxxxxxxxxxxx,
                           snowmanxxxxxxxxxxxxxxxxxxxx,
                           snowmanxxxxxxxxxxxxxxxxxxxxx,
                           0,
                           -snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                           0.01,
                           snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                           1.0
                        );
                     }
                  }
               } else if (this.aw > 0) {
                  this.aw -= snowmanxxxxxxxxxxxxxx;
                  float snowmanxxxxxxxxxxxxxxxx = 0.15F;
                  if (this.aw < 20) {
                     snowmanxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxxxx + (20 - this.aw) * 0.05);
                  } else if (this.aw < 40) {
                     snowmanxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxxxx + (40 - this.aw) * 0.02);
                  } else if (this.aw < 60) {
                     snowmanxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxxxx + (60 - this.aw) * 0.01);
                  }

                  if (this.V.nextFloat() < snowmanxxxxxxxxxxxxxxxx) {
                     float snowmanxxxxxxxxxxxxxxxxx = ns.a(this.V, 0.0F, 360.0F) * (float) (Math.PI / 180.0);
                     float snowmanxxxxxxxxxxxxxxxxxx = ns.a(this.V, 25.0F, 60.0F);
                     double snowmanxxxxxxxxxxxxxxxxxxx = this.s + ns.a(snowmanxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxx * 0.1F;
                     double snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(this.aR().b) + 1.0F;
                     double snowmanxxxxxxxxxxxxxxxxxxxxx = this.u + ns.b(snowmanxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxx * 0.1F;
                     afh snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.p(
                           new cj((int)snowmanxxxxxxxxxxxxxxxxxxx, (int)snowmanxxxxxxxxxxxxxxxxxxxx - 1, (int)snowmanxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .c();
                     if (snowmanxxxxxxxxxxxxxxxxxxxxxx == afi.j || snowmanxxxxxxxxxxxxxxxxxxxxxx == afi.i) {
                        snowmanxxxxxxxxxxxxx.a(cy.f, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, 2 + this.V.nextInt(2), 0.1F, 0.0, 0.1F, 0.0);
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

            double snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx * 2.0 - 1.0;
            this.w += 0.04F * snowmanxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxx > 0.0) {
               snowmanxxxxxxxxx = (float)(snowmanxxxxxxxxx * 0.9);
               this.w *= 0.8;
            }

            this.v *= snowmanxxxxxxxxx;
            this.w *= snowmanxxxxxxxxx;
            this.x *= snowmanxxxxxxxxx;
            this.b(this.s, this.t, this.u);
         }
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("xTile", (short)this.g);
      snowman.a("yTile", (short)this.h);
      snowman.a("zTile", (short)this.i);
      jy snowman = afh.c.c(this.ar);
      snowman.a("inTile", snowman == null ? "" : snowman.toString());
      snowman.a("shake", (byte)this.a);
      snowman.a("inGround", (byte)(this.as ? 1 : 0));
   }

   @Override
   public void a(dn var1) {
      this.g = snowman.e("xTile");
      this.h = snowman.e("yTile");
      this.i = snowman.e("zTile");
      if (snowman.b("inTile", 8)) {
         this.ar = afh.b(snowman.j("inTile"));
      } else {
         this.ar = afh.c(snowman.d("inTile") & 255);
      }

      this.a = snowman.d("shake") & 255;
      this.as = snowman.d("inGround") == 1;
   }

   public int l() {
      if (this.o.D) {
         return 0;
      } else {
         int snowman = 0;
         if (this.c != null) {
            double snowmanx = this.b.s - this.s;
            double snowmanxx = this.b.t - this.t;
            double snowmanxxx = this.b.u - this.u;
            double snowmanxxxx = ns.a(snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx);
            double snowmanxxxxx = 0.1;
            this.c.v += snowmanx * snowmanxxxxx;
            this.c.w = this.c.w + (snowmanxx * snowmanxxxxx + ns.a(snowmanxxxx) * 0.08);
            this.c.x += snowmanxxx * snowmanxxxxx;
            snowman = 3;
         } else if (this.av > 0) {
            uz snowmanx = new uz(this.o, this.s, this.t, this.u, this.m());
            double snowmanxx = this.b.s - this.s;
            double snowmanxxx = this.b.t - this.t;
            double snowmanxxxx = this.b.u - this.u;
            double snowmanxxxxx = ns.a(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx);
            double snowmanxxxxxx = 0.1;
            snowmanx.v = snowmanxx * snowmanxxxxxx;
            snowmanx.w = snowmanxxx * snowmanxxxxxx + ns.a(snowmanxxxxx) * 0.08;
            snowmanx.x = snowmanxxxx * snowmanxxxxxx;
            this.o.d(snowmanx);
            this.b.o.d(new pp(this.b.o, this.b.s, this.b.t + 0.5, this.b.u + 0.5, this.V.nextInt(6) + 1));
            snowman = 1;
         }

         if (this.as) {
            snowman = 2;
         }

         this.J();
         this.b.bG = null;
         return snowman;
      }
   }

   private zx m() {
      float snowman = this.o.s.nextFloat();
      int snowmanx = ack.g(this.b);
      int snowmanxx = ack.h(this.b);
      float snowmanxxx = 0.1F - snowmanx * 0.025F - snowmanxx * 0.01F;
      float snowmanxxxx = 0.05F + snowmanx * 0.01F - snowmanxx * 0.01F;
      snowmanxxx = ns.a(snowmanxxx, 0.0F, 1.0F);
      snowmanxxxx = ns.a(snowmanxxxx, 0.0F, 1.0F);
      if (snowman < snowmanxxx) {
         this.b.b(na.D);
         return oa.a(this.V, d).a(this.V);
      } else {
         snowman -= snowmanxxx;
         if (snowman < snowmanxxxx) {
            this.b.b(na.E);
            return oa.a(this.V, e).a(this.V);
         } else {
            snowman -= snowmanxxxx;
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
