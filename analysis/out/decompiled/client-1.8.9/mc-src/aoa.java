import java.util.List;
import java.util.Random;

public class aoa implements amv {
   private Random h;
   private arc i;
   private arc j;
   private arc k;
   private ard l;
   public arc a;
   public arc b;
   public arc c;
   private adm m;
   private final boolean n;
   private adr o;
   private final double[] p;
   private final float[] q;
   private ant r;
   private afh s = afi.j;
   private double[] t = new double[256];
   private any u = new anx();
   private aqo v = new aqo();
   private aqv w = new aqv();
   private aqf x = new aqf();
   private aqm y = new aqm();
   private any z = new anr();
   private aqk A = new aqk();
   private ady[] B;
   double[] d;
   double[] e;
   double[] f;
   double[] g;

   public aoa(adm var1, long var2, boolean var4, String var5) {
      this.m = ☃;
      this.n = ☃;
      this.o = ☃.P().u();
      this.h = new Random(☃);
      this.i = new arc(this.h, 16);
      this.j = new arc(this.h, 16);
      this.k = new arc(this.h, 8);
      this.l = new ard(this.h, 4);
      this.a = new arc(this.h, 10);
      this.b = new arc(this.h, 16);
      this.c = new arc(this.h, 8);
      this.p = new double[825];
      this.q = new float[25];

      for (int ☃ = -2; ☃ <= 2; ☃++) {
         for (int ☃x = -2; ☃x <= 2; ☃x++) {
            float ☃xx = 10.0F / ns.c(☃ * ☃ + ☃x * ☃x + 0.2F);
            this.q[☃ + 2 + (☃x + 2) * 5] = ☃xx;
         }
      }

      if (☃ != null) {
         this.r = ant.a.a(☃).b();
         this.s = this.r.E ? afi.l : afi.j;
         ☃.b(this.r.q);
      }
   }

   public void a(int var1, int var2, ans var3) {
      this.B = this.m.v().a(this.B, ☃ * 4 - 2, ☃ * 4 - 2, 10, 10);
      this.a(☃ * 4, 0, ☃ * 4);

      for (int ☃ = 0; ☃ < 4; ☃++) {
         int ☃x = ☃ * 5;
         int ☃xx = (☃ + 1) * 5;

         for (int ☃xxx = 0; ☃xxx < 4; ☃xxx++) {
            int ☃xxxx = (☃x + ☃xxx) * 33;
            int ☃xxxxx = (☃x + ☃xxx + 1) * 33;
            int ☃xxxxxx = (☃xx + ☃xxx) * 33;
            int ☃xxxxxxx = (☃xx + ☃xxx + 1) * 33;

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 32; ☃xxxxxxxx++) {
               double ☃xxxxxxxxx = 0.125;
               double ☃xxxxxxxxxx = this.p[☃xxxx + ☃xxxxxxxx];
               double ☃xxxxxxxxxxx = this.p[☃xxxxx + ☃xxxxxxxx];
               double ☃xxxxxxxxxxxx = this.p[☃xxxxxx + ☃xxxxxxxx];
               double ☃xxxxxxxxxxxxx = this.p[☃xxxxxxx + ☃xxxxxxxx];
               double ☃xxxxxxxxxxxxxx = (this.p[☃xxxx + ☃xxxxxxxx + 1] - ☃xxxxxxxxxx) * ☃xxxxxxxxx;
               double ☃xxxxxxxxxxxxxxx = (this.p[☃xxxxx + ☃xxxxxxxx + 1] - ☃xxxxxxxxxxx) * ☃xxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxx = (this.p[☃xxxxxx + ☃xxxxxxxx + 1] - ☃xxxxxxxxxxxx) * ☃xxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxx = (this.p[☃xxxxxxx + ☃xxxxxxxx + 1] - ☃xxxxxxxxxxxxx) * ☃xxxxxxxxx;

               for (int ☃xxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxx < 8; ☃xxxxxxxxxxxxxxxxxx++) {
                  double ☃xxxxxxxxxxxxxxxxxxx = 0.25;
                  double ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx - ☃xxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxx - ☃xxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxx;

                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = 0.25;
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
                     double var45 = ☃xxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        if ((var45 += ☃xxxxxxxxxxxxxxxxxxxxxxxxxx) > 0.0) {
                           ☃.a(☃ * 4 + ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxx * 8 + ☃xxxxxxxxxxxxxxxxxx, ☃xxx * 4 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.b.Q());
                        } else if (☃xxxxxxxx * 8 + ☃xxxxxxxxxxxxxxxxxx < this.r.q) {
                           ☃.a(☃ * 4 + ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxx * 8 + ☃xxxxxxxxxxxxxxxxxx, ☃xxx * 4 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, this.s.Q());
                        }
                     }

                     ☃xxxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  ☃xxxxxxxxxx += ☃xxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx += ☃xxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void a(int var1, int var2, ans var3, ady[] var4) {
      double ☃ = 0.03125;
      this.t = this.l.a(this.t, ☃ * 16, ☃ * 16, 16, 16, ☃ * 2.0, ☃ * 2.0, 1.0);

      for (int ☃x = 0; ☃x < 16; ☃x++) {
         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            ady ☃xxx = ☃[☃xx + ☃x * 16];
            ☃xxx.a(this.m, this.h, ☃, ☃ * 16 + ☃x, ☃ * 16 + ☃xx, this.t[☃xx + ☃x * 16]);
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.h.setSeed(☃ * 341873128712L + ☃ * 132897987541L);
      ans ☃ = new ans();
      this.a(☃, ☃, ☃);
      this.B = this.m.v().b(this.B, ☃ * 16, ☃ * 16, 16, 16);
      this.a(☃, ☃, ☃, this.B);
      if (this.r.r) {
         this.u.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.z) {
         this.z.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.w && this.n) {
         this.x.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.v && this.n) {
         this.w.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.u && this.n) {
         this.v.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.x && this.n) {
         this.y.a(this, this.m, ☃, ☃, ☃);
      }

      if (this.r.y && this.n) {
         this.A.a(this, this.m, ☃, ☃, ☃);
      }

      amy ☃x = new amy(this.m, ☃, ☃, ☃);
      byte[] ☃xx = ☃x.k();

      for (int ☃xxx = 0; ☃xxx < ☃xx.length; ☃xxx++) {
         ☃xx[☃xxx] = (byte)this.B[☃xxx].az;
      }

      ☃x.b();
      return ☃x;
   }

   private void a(int var1, int var2, int var3) {
      this.g = this.b.a(this.g, ☃, ☃, 5, 5, this.r.e, this.r.f, this.r.g);
      float ☃ = this.r.a;
      float ☃x = this.r.b;
      this.d = this.k.a(this.d, ☃, ☃, ☃, 5, 33, 5, ☃ / this.r.h, ☃x / this.r.i, ☃ / this.r.j);
      this.e = this.i.a(this.e, ☃, ☃, ☃, 5, 33, 5, ☃, ☃x, ☃);
      this.f = this.j.a(this.f, ☃, ☃, ☃, 5, 33, 5, ☃, ☃x, ☃);
      int var37 = false;
      int var36 = false;
      int ☃xx = 0;
      int ☃xxx = 0;

      for (int ☃xxxx = 0; ☃xxxx < 5; ☃xxxx++) {
         for (int ☃xxxxx = 0; ☃xxxxx < 5; ☃xxxxx++) {
            float ☃xxxxxx = 0.0F;
            float ☃xxxxxxx = 0.0F;
            float ☃xxxxxxxx = 0.0F;
            int ☃xxxxxxxxx = 2;
            ady ☃xxxxxxxxxx = this.B[☃xxxx + 2 + (☃xxxxx + 2) * 10];

            for (int ☃xxxxxxxxxxx = -☃xxxxxxxxx; ☃xxxxxxxxxxx <= ☃xxxxxxxxx; ☃xxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxx = -☃xxxxxxxxx; ☃xxxxxxxxxxxx <= ☃xxxxxxxxx; ☃xxxxxxxxxxxx++) {
                  ady ☃xxxxxxxxxxxxx = this.B[☃xxxx + ☃xxxxxxxxxxx + 2 + (☃xxxxx + ☃xxxxxxxxxxxx + 2) * 10];
                  float ☃xxxxxxxxxxxxxx = this.r.n + ☃xxxxxxxxxxxxx.an * this.r.m;
                  float ☃xxxxxxxxxxxxxxx = this.r.p + ☃xxxxxxxxxxxxx.ao * this.r.o;
                  if (this.o == adr.e && ☃xxxxxxxxxxxxxx > 0.0F) {
                     ☃xxxxxxxxxxxxxx = 1.0F + ☃xxxxxxxxxxxxxx * 2.0F;
                     ☃xxxxxxxxxxxxxxx = 1.0F + ☃xxxxxxxxxxxxxxx * 4.0F;
                  }

                  float ☃xxxxxxxxxxxxxxxx = this.q[☃xxxxxxxxxxx + 2 + (☃xxxxxxxxxxxx + 2) * 5] / (☃xxxxxxxxxxxxxx + 2.0F);
                  if (☃xxxxxxxxxxxxx.an > ☃xxxxxxxxxx.an) {
                     ☃xxxxxxxxxxxxxxxx /= 2.0F;
                  }

                  ☃xxxxxx += ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxx += ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxxx += ☃xxxxxxxxxxxxxxxx;
               }
            }

            ☃xxxxxx /= ☃xxxxxxxx;
            ☃xxxxxxx /= ☃xxxxxxxx;
            ☃xxxxxx = ☃xxxxxx * 0.9F + 0.1F;
            ☃xxxxxxx = (☃xxxxxxx * 4.0F - 1.0F) / 8.0F;
            double ☃xxxxxxxxxxx = this.g[☃xxx] / 8000.0;
            if (☃xxxxxxxxxxx < 0.0) {
               ☃xxxxxxxxxxx = -☃xxxxxxxxxxx * 0.3;
            }

            ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * 3.0 - 2.0;
            if (☃xxxxxxxxxxx < 0.0) {
               ☃xxxxxxxxxxx /= 2.0;
               if (☃xxxxxxxxxxx < -1.0) {
                  ☃xxxxxxxxxxx = -1.0;
               }

               ☃xxxxxxxxxxx /= 1.4;
               ☃xxxxxxxxxxx /= 2.0;
            } else {
               if (☃xxxxxxxxxxx > 1.0) {
                  ☃xxxxxxxxxxx = 1.0;
               }

               ☃xxxxxxxxxxx /= 8.0;
            }

            ☃xxx++;
            double ☃xxxxxxxxxxxx = ☃xxxxxxx;
            double ☃xxxxxxxxxxxxxxxx = ☃xxxxxx;
            ☃xxxxxxxxxxxx += ☃xxxxxxxxxxx * 0.2;
            ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * this.r.k / 8.0;
            double ☃xxxxxxxxxxxxxxxxx = this.r.k + ☃xxxxxxxxxxxx * 4.0;

            for (int ☃xxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxx < 33; ☃xxxxxxxxxxxxxxxxxx++) {
               double ☃xxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxx) * this.r.l * 128.0 / 256.0 / ☃xxxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxxx < 0.0) {
                  ☃xxxxxxxxxxxxxxxxxxx *= 4.0;
               }

               double ☃xxxxxxxxxxxxxxxxxxxx = this.e[☃xx] / this.r.d;
               double ☃xxxxxxxxxxxxxxxxxxxxx = this.f[☃xx] / this.r.c;
               double ☃xxxxxxxxxxxxxxxxxxxxxx = (this.d[☃xx] / 10.0 + 1.0) / 2.0;
               double ☃xxxxxxxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx) - ☃xxxxxxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxx > 29) {
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxx - 29) / 3.0F;
                  ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx * (1.0 - ☃xxxxxxxxxxxxxxxxxxxxxxxx) + -10.0 * ☃xxxxxxxxxxxxxxxxxxxxxxxx;
               }

               this.p[☃xx] = ☃xxxxxxxxxxxxxxxxxxxxxxx;
               ☃xx++;
            }
         }
      }
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      agr.N = true;
      int ☃ = ☃ * 16;
      int ☃x = ☃ * 16;
      cj ☃xx = new cj(☃, 0, ☃x);
      ady ☃xxx = this.m.b(☃xx.a(16, 0, 16));
      this.h.setSeed(this.m.J());
      long ☃xxxx = this.h.nextLong() / 2L * 2L + 1L;
      long ☃xxxxx = this.h.nextLong() / 2L * 2L + 1L;
      this.h.setSeed(☃ * ☃xxxx + ☃ * ☃xxxxx ^ this.m.J());
      boolean ☃xxxxxx = false;
      adg ☃xxxxxxx = new adg(☃, ☃);
      if (this.r.w && this.n) {
         this.x.a(this.m, this.h, ☃xxxxxxx);
      }

      if (this.r.v && this.n) {
         ☃xxxxxx = this.w.a(this.m, this.h, ☃xxxxxxx);
      }

      if (this.r.u && this.n) {
         this.v.a(this.m, this.h, ☃xxxxxxx);
      }

      if (this.r.x && this.n) {
         this.y.a(this.m, this.h, ☃xxxxxxx);
      }

      if (this.r.y && this.n) {
         this.A.a(this.m, this.h, ☃xxxxxxx);
      }

      if (☃xxx != ady.r && ☃xxx != ady.G && this.r.A && !☃xxxxxx && this.h.nextInt(this.r.B) == 0) {
         int ☃xxxxxxxx = this.h.nextInt(16) + 8;
         int ☃xxxxxxxxx = this.h.nextInt(256);
         int ☃xxxxxxxxxx = this.h.nextInt(16) + 8;
         new apc(afi.j).b(this.m, this.h, ☃xx.a(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx));
      }

      if (!☃xxxxxx && this.h.nextInt(this.r.D / 10) == 0 && this.r.C) {
         int ☃xxxxxxxx = this.h.nextInt(16) + 8;
         int ☃xxxxxxxxx = this.h.nextInt(this.h.nextInt(248) + 8);
         int ☃xxxxxxxxxx = this.h.nextInt(16) + 8;
         if (☃xxxxxxxxx < this.m.F() || this.h.nextInt(this.r.D / 8) == 0) {
            new apc(afi.l).b(this.m, this.h, ☃xx.a(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx));
         }
      }

      if (this.r.s) {
         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < this.r.t; ☃xxxxxxxx++) {
            int ☃xxxxxxxxx = this.h.nextInt(16) + 8;
            int ☃xxxxxxxxxx = this.h.nextInt(256);
            int ☃xxxxxxxxxxx = this.h.nextInt(16) + 8;
            new api().b(this.m, this.h, ☃xx.a(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx));
         }
      }

      ☃xxx.a(this.m, this.h, new cj(☃, 0, ☃x));
      adt.a(this.m, ☃xxx, ☃ + 8, ☃x + 8, 16, 16, this.h);
      ☃xx = ☃xx.a(8, 0, 8);

      for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 16; ☃xxxxxxxx++) {
         for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 16; ☃xxxxxxxxx++) {
            cj ☃xxxxxxxxxx = this.m.q(☃xx.a(☃xxxxxxxx, 0, ☃xxxxxxxxx));
            cj ☃xxxxxxxxxxx = ☃xxxxxxxxxx.b();
            if (this.m.v(☃xxxxxxxxxxx)) {
               this.m.a(☃xxxxxxxxxxx, afi.aI.Q(), 2);
            }

            if (this.m.f(☃xxxxxxxxxx, true)) {
               this.m.a(☃xxxxxxxxxx, afi.aH.Q(), 2);
            }
         }
      }

      agr.N = false;
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      boolean ☃ = false;
      if (this.r.y && this.n && ☃.w() < 3600L) {
         ☃ |= this.A.a(this.m, this.h, new adg(☃, ☃));
      }

      return ☃;
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      return true;
   }

   @Override
   public void c() {
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean e() {
      return true;
   }

   @Override
   public String f() {
      return "RandomLevelSource";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      ady ☃ = this.m.b(☃);
      if (this.n) {
         if (☃ == pt.a && this.y.a(☃)) {
            return this.y.b();
         }

         if (☃ == pt.a && this.r.y && this.A.a(this.m, ☃)) {
            return this.A.b();
         }
      }

      return ☃.a(☃);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return "Stronghold".equals(☃) && this.v != null ? this.v.b(☃, ☃) : null;
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void a(amy var1, int var2, int var3) {
      if (this.r.w && this.n) {
         this.x.a(this, this.m, ☃, ☃, null);
      }

      if (this.r.v && this.n) {
         this.w.a(this, this.m, ☃, ☃, null);
      }

      if (this.r.u && this.n) {
         this.v.a(this, this.m, ☃, ☃, null);
      }

      if (this.r.x && this.n) {
         this.y.a(this, this.m, ☃, ☃, null);
      }

      if (this.r.y && this.n) {
         this.A.a(this, this.m, ☃, ☃, null);
      }
   }

   @Override
   public amy a(cj var1) {
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }
}
