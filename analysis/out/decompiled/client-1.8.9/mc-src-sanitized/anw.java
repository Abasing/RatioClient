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
      this.h = snowman;
      this.i = snowman;
      this.j = new Random(snowman);
      this.o = new arc(this.j, 16);
      this.p = new arc(this.j, 16);
      this.q = new arc(this.j, 8);
      this.r = new arc(this.j, 4);
      this.s = new arc(this.j, 4);
      this.a = new arc(this.j, 10);
      this.b = new arc(this.j, 16);
      snowman.b(63);
   }

   public void a(int var1, int var2, ans var3) {
      int snowman = 4;
      int snowmanx = this.h.F() / 2 + 1;
      int snowmanxx = snowman + 1;
      int snowmanxxx = 17;
      int snowmanxxxx = snowman + 1;
      this.n = this.a(this.n, snowman * snowman, 0, snowman * snowman, snowmanxx, snowmanxxx, snowmanxxxx);

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowman; snowmanxxxxx++) {
         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
            for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 16; snowmanxxxxxxx++) {
               double snowmanxxxxxxxx = 0.125;
               double snowmanxxxxxxxxx = this.n[((snowmanxxxxx + 0) * snowmanxxxx + snowmanxxxxxx + 0) * snowmanxxx + snowmanxxxxxxx + 0];
               double snowmanxxxxxxxxxx = this.n[((snowmanxxxxx + 0) * snowmanxxxx + snowmanxxxxxx + 1) * snowmanxxx + snowmanxxxxxxx + 0];
               double snowmanxxxxxxxxxxx = this.n[((snowmanxxxxx + 1) * snowmanxxxx + snowmanxxxxxx + 0) * snowmanxxx + snowmanxxxxxxx + 0];
               double snowmanxxxxxxxxxxxx = this.n[((snowmanxxxxx + 1) * snowmanxxxx + snowmanxxxxxx + 1) * snowmanxxx + snowmanxxxxxxx + 0];
               double snowmanxxxxxxxxxxxxx = (this.n[((snowmanxxxxx + 0) * snowmanxxxx + snowmanxxxxxx + 0) * snowmanxxx + snowmanxxxxxxx + 1] - snowmanxxxxxxxxx) * snowmanxxxxxxxx;
               double snowmanxxxxxxxxxxxxxx = (this.n[((snowmanxxxxx + 0) * snowmanxxxx + snowmanxxxxxx + 1) * snowmanxxx + snowmanxxxxxxx + 1] - snowmanxxxxxxxxxx) * snowmanxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxx = (this.n[((snowmanxxxxx + 1) * snowmanxxxx + snowmanxxxxxx + 0) * snowmanxxx + snowmanxxxxxxx + 1] - snowmanxxxxxxxxxxx) * snowmanxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxx = (this.n[((snowmanxxxxx + 1) * snowmanxxxx + snowmanxxxxxx + 1) * snowmanxxx + snowmanxxxxxxx + 1] - snowmanxxxxxxxxxxxx) * snowmanxxxxxxxx;

               for (int snowmanxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxx < 8; snowmanxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxx = 0.25;
                  double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx - snowmanxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxx;

                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.25;
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx;
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxxxxxxx;

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                        if (snowmanxxxxxxx * 8 + snowmanxxxxxxxxxxxxxxxxx < snowmanx) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.l.Q();
                        }

                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx > 0.0) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.aV.Q();
                        }

                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxx * 4;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxx * 8;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxx * 4;
                        snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     snowmanxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  snowmanxxxxxxxxx += snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxx += snowmanxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void b(int var1, int var2, ans var3) {
      int snowman = this.h.F() + 1;
      double snowmanx = 0.03125;
      this.k = this.r.a(this.k, snowman * 16, snowman * 16, 0, 16, 16, 1, snowmanx, snowmanx, 1.0);
      this.l = this.r.a(this.l, snowman * 16, 109, snowman * 16, 16, 1, 16, snowmanx, 1.0, snowmanx);
      this.m = this.s.a(this.m, snowman * 16, snowman * 16, 0, 16, 16, 1, snowmanx * 2.0, snowmanx * 2.0, snowmanx * 2.0);

      for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
            boolean snowmanxxxx = this.k[snowmanxx + snowmanxxx * 16] + this.j.nextDouble() * 0.2 > 0.0;
            boolean snowmanxxxxx = this.l[snowmanxx + snowmanxxx * 16] + this.j.nextDouble() * 0.2 > 0.0;
            int snowmanxxxxxx = (int)(this.m[snowmanxx + snowmanxxx * 16] / 3.0 + 3.0 + this.j.nextDouble() * 0.25);
            int snowmanxxxxxxx = -1;
            alz snowmanxxxxxxxx = afi.aV.Q();
            alz snowmanxxxxxxxxx = afi.aV.Q();

            for (int snowmanxxxxxxxxxx = 127; snowmanxxxxxxxxxx >= 0; snowmanxxxxxxxxxx--) {
               if (snowmanxxxxxxxxxx < 127 - this.j.nextInt(5) && snowmanxxxxxxxxxx > this.j.nextInt(5)) {
                  alz snowmanxxxxxxxxxxx = snowman.a(snowmanxxx, snowmanxxxxxxxxxx, snowmanxx);
                  if (snowmanxxxxxxxxxxx.c() == null || snowmanxxxxxxxxxxx.c().t() == arm.a) {
                     snowmanxxxxxxx = -1;
                  } else if (snowmanxxxxxxxxxxx.c() == afi.aV) {
                     if (snowmanxxxxxxx == -1) {
                        if (snowmanxxxxxx <= 0) {
                           snowmanxxxxxxxx = null;
                           snowmanxxxxxxxxx = afi.aV.Q();
                        } else if (snowmanxxxxxxxxxx >= snowman - 4 && snowmanxxxxxxxxxx <= snowman + 1) {
                           snowmanxxxxxxxx = afi.aV.Q();
                           snowmanxxxxxxxxx = afi.aV.Q();
                           if (snowmanxxxxx) {
                              snowmanxxxxxxxx = afi.n.Q();
                              snowmanxxxxxxxxx = afi.aV.Q();
                           }

                           if (snowmanxxxx) {
                              snowmanxxxxxxxx = afi.aW.Q();
                              snowmanxxxxxxxxx = afi.aW.Q();
                           }
                        }

                        if (snowmanxxxxxxxxxx < snowman && (snowmanxxxxxxxx == null || snowmanxxxxxxxx.c().t() == arm.a)) {
                           snowmanxxxxxxxx = afi.l.Q();
                        }

                        snowmanxxxxxxx = snowmanxxxxxx;
                        if (snowmanxxxxxxxxxx >= snowman - 1) {
                           snowman.a(snowmanxxx, snowmanxxxxxxxxxx, snowmanxx, snowmanxxxxxxxx);
                        } else {
                           snowman.a(snowmanxxx, snowmanxxxxxxxxxx, snowmanxx, snowmanxxxxxxxxx);
                        }
                     } else if (snowmanxxxxxxx > 0) {
                        snowmanxxxxxxx--;
                        snowman.a(snowmanxxx, snowmanxxxxxxxxxx, snowmanxx, snowmanxxxxxxxxx);
                     }
                  }
               } else {
                  snowman.a(snowmanxxx, snowmanxxxxxxxxxx, snowmanxx, afi.h.Q());
               }
            }
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.j.setSeed(snowman * 341873128712L + snowman * 132897987541L);
      ans snowman = new ans();
      this.a(snowman, snowman, snowman);
      this.b(snowman, snowman, snowman);
      this.C.a(this, this.h, snowman, snowman, snowman);
      if (this.i) {
         this.B.a(this, this.h, snowman, snowman, snowman);
      }

      amy snowmanx = new amy(this.h, snowman, snowman, snowman);
      ady[] snowmanxx = this.h.v().b(null, snowman * 16, snowman * 16, 16, 16);
      byte[] snowmanxxx = snowmanx.k();

      for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.length; snowmanxxxx++) {
         snowmanxxx[snowmanxxxx] = (byte)snowmanxx[snowmanxxxx].az;
      }

      snowmanx.l();
      return snowmanx;
   }

   private double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (snowman == null) {
         snowman = new double[snowman * snowman * snowman];
      }

      double snowman = 684.412;
      double snowmanx = 2053.236;
      this.f = this.a.a(this.f, snowman, snowman, snowman, snowman, 1, snowman, 1.0, 0.0, 1.0);
      this.g = this.b.a(this.g, snowman, snowman, snowman, snowman, 1, snowman, 100.0, 0.0, 100.0);
      this.c = this.q.a(this.c, snowman, snowman, snowman, snowman, snowman, snowman, snowman / 80.0, snowmanx / 60.0, snowman / 80.0);
      this.d = this.o.a(this.d, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowmanx, snowman);
      this.e = this.p.a(this.e, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowmanx, snowman);
      int snowmanxx = 0;
      double[] snowmanxxx = new double[snowman];

      for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
         snowmanxxx[snowmanxxxx] = Math.cos(snowmanxxxx * Math.PI * 6.0 / snowman) * 2.0;
         double snowmanxxxxx = snowmanxxxx;
         if (snowmanxxxx > snowman / 2) {
            snowmanxxxxx = snowman - 1 - snowmanxxxx;
         }

         if (snowmanxxxxx < 4.0) {
            snowmanxxxxx = 4.0 - snowmanxxxxx;
            snowmanxxx[snowmanxxxx] -= snowmanxxxxx * snowmanxxxxx * snowmanxxxxx * 10.0;
         }
      }

      for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
            double snowmanxxxxxxx = 0.0;

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman; snowmanxxxxxxxx++) {
               double snowmanxxxxxxxxx = 0.0;
               double snowmanxxxxxxxxxx = snowmanxxx[snowmanxxxxxxxx];
               double snowmanxxxxxxxxxxx = this.d[snowmanxx] / 512.0;
               double snowmanxxxxxxxxxxxx = this.e[snowmanxx] / 512.0;
               double snowmanxxxxxxxxxxxxx = (this.c[snowmanxx] / 10.0 + 1.0) / 2.0;
               if (snowmanxxxxxxxxxxxxx < 0.0) {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxxx;
               } else if (snowmanxxxxxxxxxxxxx > 1.0) {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxxxx;
               } else {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxxx + (snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxxx) * snowmanxxxxxxxxxxxxx;
               }

               snowmanxxxxxxxxx -= snowmanxxxxxxxxxx;
               if (snowmanxxxxxxxx > snowman - 4) {
                  double snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxx - (snowman - 4)) / 3.0F;
                  snowmanxxxxxxxxx = snowmanxxxxxxxxx * (1.0 - snowmanxxxxxxxxxxxxxx) + -10.0 * snowmanxxxxxxxxxxxxxx;
               }

               if (snowmanxxxxxxxx < snowmanxxxxxxx) {
                  double snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxx - snowmanxxxxxxxx) / 4.0;
                  snowmanxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxx, 0.0, 1.0);
                  snowmanxxxxxxxxx = snowmanxxxxxxxxx * (1.0 - snowmanxxxxxxxxxxxxxx) + -10.0 * snowmanxxxxxxxxxxxxxx;
               }

               snowman[snowmanxx] = snowmanxxxxxxxxx;
               snowmanxx++;
            }
         }
      }

      return snowman;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      agr.N = true;
      cj snowman = new cj(snowman * 16, 0, snowman * 16);
      adg snowmanx = new adg(snowman, snowman);
      this.B.a(this.h, this.j, snowmanx);

      for (int snowmanxx = 0; snowmanxx < 8; snowmanxx++) {
         this.y.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int snowmanxx = 0; snowmanxx < this.j.nextInt(this.j.nextInt(10) + 1) + 1; snowmanxx++) {
         this.t.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int snowmanxx = 0; snowmanxx < this.j.nextInt(this.j.nextInt(10) + 1); snowmanxx++) {
         this.u.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(120) + 4, this.j.nextInt(16) + 8));
      }

      for (int snowmanxx = 0; snowmanxx < 10; snowmanxx++) {
         this.v.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      if (this.j.nextBoolean()) {
         this.z.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      if (this.j.nextBoolean()) {
         this.A.b(this.h, this.j, snowman.a(this.j.nextInt(16) + 8, this.j.nextInt(128), this.j.nextInt(16) + 8));
      }

      for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
         this.w.b(this.h, this.j, snowman.a(this.j.nextInt(16), this.j.nextInt(108) + 10, this.j.nextInt(16)));
      }

      for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
         this.x.b(this.h, this.j, snowman.a(this.j.nextInt(16), this.j.nextInt(108) + 10, this.j.nextInt(16)));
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
      if (snowman == pt.a) {
         if (this.B.b(snowman)) {
            return this.B.b();
         }

         if (this.B.a(this.h, snowman) && this.h.p(snowman.b()).c() == afi.by) {
            return this.B.b();
         }
      }

      ady snowman = this.h.b(snowman);
      return snowman.a(snowman);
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
      this.B.a(this, this.h, snowman, snowman, null);
   }

   @Override
   public amy a(cj var1) {
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
