import java.util.List;
import java.util.Random;

public class anw implements amv {
   private final adm h;
   private final boolean i;
   private final Random j;
   private double[] k = new double[256];
   private double[] l = new double[256];
   private double[] m = new double[256];
   private double[] n;
   private final arc o;
   private final arc p;
   private final arc q;
   private final arc r;
   private final arc s;
   public final arc a;
   public final arc b;
   private final aow t = new aow();
   private final apd u = new apd();
   private final aox v = new aox();
   private final aot w = new apj(afi.co.Q(), 14, amg.a(afi.aV));
   private final aoy x = new aoy(afi.k, true);
   private final aoy y = new aoy(afi.k, false);
   private final aom z = new aom(afi.P);
   private final aom A = new aom(afi.Q);
   private final aqi B = new aqi();
   private final any C = new anz();
   double[] c;
   double[] d;
   double[] e;
   double[] f;
   double[] g;

   public anw(adm var1, boolean var2, long var3) {
      this.h = ☃;
      this.i = ☃;
      this.j = new Random(☃);
      this.o = new arc(this.j, 16);
      this.p = new arc(this.j, 16);
      this.q = new arc(this.j, 8);
      this.r = new arc(this.j, 4);
      this.s = new arc(this.j, 4);
      this.a = new arc(this.j, 10);
      this.b = new arc(this.j, 16);
      ☃.b(63);
   }

   public void a(int var1, int var2, ans var3) {
      int ☃ = 4;
      int ☃x = this.h.F() / 2 + 1;
      int ☃xx = ☃ + 1;
      int ☃xxx = 17;
      int ☃xxxx = ☃ + 1;
      this.n = this.a(this.n, ☃ * ☃, 0, ☃ * ☃, ☃xx, ☃xxx, ☃xxxx);

      for (int ☃xxxxx = 0; ☃xxxxx < ☃; ☃xxxxx++) {
         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
            for (int ☃xxxxxxx = 0; ☃xxxxxxx < 16; ☃xxxxxxx++) {
               double ☃xxxxxxxx = 0.125;
               double ☃xxxxxxxxx = this.n[((☃xxxxx + 0) * ☃xxxx + ☃xxxxxx + 0) * ☃xxx + ☃xxxxxxx + 0];
               double ☃xxxxxxxxxx = this.n[((☃xxxxx + 0) * ☃xxxx + ☃xxxxxx + 1) * ☃xxx + ☃xxxxxxx + 0];
               double ☃xxxxxxxxxxx = this.n[((☃xxxxx + 1) * ☃xxxx + ☃xxxxxx + 0) * ☃xxx + ☃xxxxxxx + 0];
               double ☃xxxxxxxxxxxx = this.n[((☃xxxxx + 1) * ☃xxxx + ☃xxxxxx + 1) * ☃xxx + ☃xxxxxxx + 0];
               double ☃xxxxxxxxxxxxx = (this.n[((☃xxxxx + 0) * ☃xxxx + ☃xxxxxx + 0) * ☃xxx + ☃xxxxxxx + 1] - ☃xxxxxxxxx) * ☃xxxxxxxx;
               double ☃xxxxxxxxxxxxxx = (this.n[((☃xxxxx + 0) * ☃xxxx + ☃xxxxxx + 1) * ☃xxx + ☃xxxxxxx + 1] - ☃xxxxxxxxxx) * ☃xxxxxxxx;
               double ☃xxxxxxxxxxxxxxx = (this.n[((☃xxxxx + 1) * ☃xxxx + ☃xxxxxx + 0) * ☃xxx + ☃xxxxxxx + 1] - ☃xxxxxxxxxxx) * ☃xxxxxxxx;
               double ☃xxxxxxxxxxxxxxxx = (this.n[((☃xxxxx + 1) * ☃xxxx + ☃xxxxxx + 1) * ☃xxx + ☃xxxxxxx + 1] - ☃xxxxxxxxxxxx) * ☃xxxxxxxx;

               for (int ☃xxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxx < 8; ☃xxxxxxxxxxxxxxxxx++) {
                  double ☃xxxxxxxxxxxxxxxxxx = 0.25;
                  double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxx - ☃xxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx - ☃xxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxx;

                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.25;
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                        if (☃xxxxxxx * 8 + ☃xxxxxxxxxxxxxxxxx < ☃x) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.l.Q();
                        }

                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxx > 0.0) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.aV.Q();
                        }

                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxx * 4;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxx * 8;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxx * 4;
                        ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     ☃xxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxx;
                  }

                  ☃xxxxxxxxx += ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxx += ☃xxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx += ☃xxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void b(int var1, int var2, ans var3) {
      int ☃ = this.h.F() + 1;
      double ☃x = 0.03125;
      this.k = this.r.a(this.k, ☃ * 16, ☃ * 16, 0, 16, 16, 1, ☃x, ☃x, 1.0);
      this.l = this.r.a(this.l, ☃ * 16, 109, ☃ * 16, 16, 1, 16, ☃x, 1.0, ☃x);
      this.m = this.s.a(this.m, ☃ * 16, ☃ * 16, 0, 16, 16, 1, ☃x * 2.0, ☃x * 2.0, ☃x * 2.0);

      for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
            boolean ☃xxxx = this.k[☃xx + ☃xxx * 16] + this.j.nextDouble() * 0.2 > 0.0;
            boolean ☃xxxxx = this.l[☃xx + ☃xxx * 16] + this.j.nextDouble() * 0.2 > 0.0;
            int ☃xxxxxx = (int)(this.m[☃xx + ☃xxx * 16] / 3.0 + 3.0 + this.j.nextDouble() * 0.25);
            int ☃xxxxxxx = -1;
            alz ☃xxxxxxxx = afi.aV.Q();
            alz ☃xxxxxxxxx = afi.aV.Q();

            for (int ☃xxxxxxxxxx = 127; ☃xxxxxxxxxx >= 0; ☃xxxxxxxxxx--) {
               if (☃xxxxxxxxxx < 127 - this.j.nextInt(5) && ☃xxxxxxxxxx > this.j.nextInt(5)) {
                  alz ☃xxxxxxxxxxx = ☃.a(☃xxx, ☃xxxxxxxxxx, ☃xx);
                  if (☃xxxxxxxxxxx.c() == null || ☃xxxxxxxxxxx.c().t() == arm.a) {
                     ☃xxxxxxx = -1;
                  } else if (☃xxxxxxxxxxx.c() == afi.aV) {
                     if (☃xxxxxxx == -1) {
                        if (☃xxxxxx <= 0) {
                           ☃xxxxxxxx = null;
                           ☃xxxxxxxxx = afi.aV.Q();
                        } else if (☃xxxxxxxxxx >= ☃ - 4 && ☃xxxxxxxxxx <= ☃ + 1) {
                           ☃xxxxxxxx = afi.aV.Q();
                           ☃xxxxxxxxx = afi.aV.Q();
                           if (☃xxxxx) {
                              ☃xxxxxxxx = afi.n.Q();
                              ☃xxxxxxxxx = afi.aV.Q();
                           }

                           if (☃xxxx) {
                              ☃xxxxxxxx = afi.aW.Q();
                              ☃xxxxxxxxx = afi.aW.Q();
                           }
                        }

                        if (☃xxxxxxxxxx < ☃ && (☃xxxxxxxx == null || ☃xxxxxxxx.c().t() == arm.a)) {
                           ☃xxxxxxxx = afi.l.Q();
                        }

                        ☃xxxxxxx = ☃xxxxxx;
                        if (☃xxxxxxxxxx >= ☃ - 1) {
                           ☃.a(☃xxx, ☃xxxxxxxxxx, ☃xx, ☃xxxxxxxx);
                        } else {
                           ☃.a(☃xxx, ☃xxxxxxxxxx, ☃xx, ☃xxxxxxxxx);
                        }
                     } else if (☃xxxxxxx > 0) {
                        ☃xxxxxxx--;
                        ☃.a(☃xxx, ☃xxxxxxxxxx, ☃xx, ☃xxxxxxxxx);
                     }
                  }
               } else {
                  ☃.a(☃xxx, ☃xxxxxxxxxx, ☃xx, afi.h.Q());
               }
            }
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.j.setSeed(☃ * 341873128712L + ☃ * 132897987541L);
      ans ☃ = new ans();
      this.a(☃, ☃, ☃);
      this.b(☃, ☃, ☃);
      this.C.a(this, this.h, ☃, ☃, ☃);
      if (this.i) {
         this.B.a(this, this.h, ☃, ☃, ☃);
      }

      amy ☃x = new amy(this.h, ☃, ☃, ☃);
      ady[] ☃xx = this.h.v().b(null, ☃ * 16, ☃ * 16, 16, 16);
      byte[] ☃xxx = ☃x.k();

      for (int ☃xxxx = 0; ☃xxxx < ☃xxx.length; ☃xxxx++) {
         ☃xxx[☃xxxx] = (byte)☃xx[☃xxxx].az;
      }

      ☃x.l();
      return ☃x;
   }

   private double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (☃ == null) {
         ☃ = new double[☃ * ☃ * ☃];
      }

      double ☃ = 684.412;
      double ☃x = 2053.236;
      this.f = this.a.a(this.f, ☃, ☃, ☃, ☃, 1, ☃, 1.0, 0.0, 1.0);
      this.g = this.b.a(this.g, ☃, ☃, ☃, ☃, 1, ☃, 100.0, 0.0, 100.0);
      this.c = this.q.a(this.c, ☃, ☃, ☃, ☃, ☃, ☃, ☃ / 80.0, ☃x / 60.0, ☃ / 80.0);
      this.d = this.o.a(this.d, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃x, ☃);
      this.e = this.p.a(this.e, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃x, ☃);
      int ☃xx = 0;
      double[] ☃xxx = new double[☃];

      for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
         ☃xxx[☃xxxx] = Math.cos(☃xxxx * Math.PI * 6.0 / ☃) * 2.0;
         double ☃xxxxx = ☃xxxx;
         if (☃xxxx > ☃ / 2) {
            ☃xxxxx = ☃ - 1 - ☃xxxx;
         }

         if (☃xxxxx < 4.0) {
            ☃xxxxx = 4.0 - ☃xxxxx;
            ☃xxx[☃xxxx] -= ☃xxxxx * ☃xxxxx * ☃xxxxx * 10.0;
         }
      }

      for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
            double ☃xxxxxxx = 0.0;

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃; ☃xxxxxxxx++) {
               double ☃xxxxxxxxx = 0.0;
               double ☃xxxxxxxxxx = ☃xxx[☃xxxxxxxx];
               double ☃xxxxxxxxxxx = this.d[☃xx] / 512.0;
               double ☃xxxxxxxxxxxx = this.e[☃xx] / 512.0;
               double ☃xxxxxxxxxxxxx = (this.c[☃xx] / 10.0 + 1.0) / 2.0;
               if (☃xxxxxxxxxxxxx < 0.0) {
                  ☃xxxxxxxxx = ☃xxxxxxxxxxx;
               } else if (☃xxxxxxxxxxxxx > 1.0) {
                  ☃xxxxxxxxx = ☃xxxxxxxxxxxx;
               } else {
                  ☃xxxxxxxxx = ☃xxxxxxxxxxx + (☃xxxxxxxxxxxx - ☃xxxxxxxxxxx) * ☃xxxxxxxxxxxxx;
               }

               ☃xxxxxxxxx -= ☃xxxxxxxxxx;
               if (☃xxxxxxxx > ☃ - 4) {
                  double ☃xxxxxxxxxxxxxx = (☃xxxxxxxx - (☃ - 4)) / 3.0F;
                  ☃xxxxxxxxx = ☃xxxxxxxxx * (1.0 - ☃xxxxxxxxxxxxxx) + -10.0 * ☃xxxxxxxxxxxxxx;
               }

               if (☃xxxxxxxx < ☃xxxxxxx) {
                  double ☃xxxxxxxxxxxxxx = (☃xxxxxxx - ☃xxxxxxxx) / 4.0;
                  ☃xxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxx, 0.0, 1.0);
                  ☃xxxxxxxxx = ☃xxxxxxxxx * (1.0 - ☃xxxxxxxxxxxxxx) + -10.0 * ☃xxxxxxxxxxxxxx;
               }

               ☃[☃xx] = ☃xxxxxxxxx;
               ☃xx++;
            }
         }
      }

      return ☃;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      agr.N = true;
      cj ☃ = new cj(☃ * 16, 0, ☃ * 16);
      adg ☃x = new adg(☃, ☃);
      this.B.a(this.h, this.j, ☃x);

      for (int ☃xx = 0; ☃xx < 8; ☃xx++) {
         this.y.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int ☃xx = 0; ☃xx < this.j.nextInt(this.j.nextInt(10) + 1) + 1; ☃xx++) {
         this.t.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int ☃xx = 0; ☃xx < this.j.nextInt(this.j.nextInt(10) + 1); ☃xx++) {
         this.u.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int ☃xx = 0; ☃xx < 10; ☃xx++) {
         this.v.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      if (this.j.nextBoolean()) {
         this.z.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      if (this.j.nextBoolean()) {
         this.A.b(this.h, this.j, ☃.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
         this.w.b(this.h, this.j, ☃.a(this.j.nextInt(16), this.j.nextInt(108) + 10, this.j.nextInt(16)));
      }

      for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
         this.x.b(this.h, this.j, ☃.a(this.j.nextInt(16), this.j.nextInt(108) + 10, this.j.nextInt(16)));
      }

      agr.N = false;
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      return false;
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
      return "HellRandomLevelSource";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      if (☃ == pt.a) {
         if (this.B.b(☃)) {
            return this.B.b();
         }

         if (this.B.a(this.h, ☃) && this.h.p(☃.b()).c() == afi.by) {
            return this.B.b();
         }
      }

      ady ☃ = this.h.b(☃);
      return ☃.a(☃);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return null;
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void a(amy var1, int var2, int var3) {
      this.B.a(this, this.h, ☃, ☃, null);
   }

   @Override
   public amy a(cj var1) {
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }
}
