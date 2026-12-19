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
      this.m = snowman;
      this.n = snowman;
      this.o = snowman.P().u();
      this.h = new Random(snowman);
      this.i = new arc(this.h, 16);
      this.j = new arc(this.h, 16);
      this.k = new arc(this.h, 8);
      this.l = new ard(this.h, 4);
      this.a = new arc(this.h, 10);
      this.b = new arc(this.h, 16);
      this.c = new arc(this.h, 8);
      this.p = new double[825];
      this.q = new float[25];

      for (int snowman = -2; snowman <= 2; snowman++) {
         for (int snowmanx = -2; snowmanx <= 2; snowmanx++) {
            float snowmanxx = 10.0F / ns.c(snowman * snowman + snowmanx * snowmanx + 0.2F);
            this.q[snowman + 2 + (snowmanx + 2) * 5] = snowmanxx;
         }
      }

      if (snowman != null) {
         this.r = ant.a.a(snowman).b();
         this.s = this.r.E ? afi.l : afi.j;
         snowman.b(this.r.q);
      }
   }

   public void a(int var1, int var2, ans var3) {
      this.B = this.m.v().a(this.B, snowman * 4 - 2, snowman * 4 - 2, 10, 10);
      this.a(snowman * 4, 0, snowman * 4);

      for (int snowman = 0; snowman < 4; snowman++) {
         int snowmanx = snowman * 5;
         int snowmanxx = (snowman + 1) * 5;

         for (int snowmanxxx = 0; snowmanxxx < 4; snowmanxxx++) {
            int snowmanxxxx = (snowmanx + snowmanxxx) * 33;
            int snowmanxxxxx = (snowmanx + snowmanxxx + 1) * 33;
            int snowmanxxxxxx = (snowmanxx + snowmanxxx) * 33;
            int snowmanxxxxxxx = (snowmanxx + snowmanxxx + 1) * 33;

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 32; snowmanxxxxxxxx++) {
               double snowmanxxxxxxxxx = 0.125;
               double snowmanxxxxxxxxxx = this.p[snowmanxxxx + snowmanxxxxxxxx];
               double snowmanxxxxxxxxxxx = this.p[snowmanxxxxx + snowmanxxxxxxxx];
               double snowmanxxxxxxxxxxxx = this.p[snowmanxxxxxx + snowmanxxxxxxxx];
               double snowmanxxxxxxxxxxxxx = this.p[snowmanxxxxxxx + snowmanxxxxxxxx];
               double snowmanxxxxxxxxxxxxxx = (this.p[snowmanxxxx + snowmanxxxxxxxx + 1] - snowmanxxxxxxxxxx) * snowmanxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxx = (this.p[snowmanxxxxx + snowmanxxxxxxxx + 1] - snowmanxxxxxxxxxxx) * snowmanxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxx = (this.p[snowmanxxxxxx + snowmanxxxxxxxx + 1] - snowmanxxxxxxxxxxxx) * snowmanxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxx = (this.p[snowmanxxxxxxx + snowmanxxxxxxxx + 1] - snowmanxxxxxxxxxxxxx) * snowmanxxxxxxxxx;

               for (int snowmanxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxx < 8; snowmanxxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxxx = 0.25;
                  double snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxx - snowmanxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxx;

                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0.25;
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
                     double var45 = snowmanxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        if ((var45 += snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx) > 0.0) {
                           snowman.a(snowman * 4 + snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxx * 8 + snowmanxxxxxxxxxxxxxxxxxx, snowmanxxx * 4 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.b.Q());
                        } else if (snowmanxxxxxxxx * 8 + snowmanxxxxxxxxxxxxxxxxxx < this.r.q) {
                           snowman.a(snowman * 4 + snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxx * 8 + snowmanxxxxxxxxxxxxxxxxxx, snowmanxxx * 4 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, this.s.Q());
                        }
                     }

                     snowmanxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  snowmanxxxxxxxxxx += snowmanxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void a(int var1, int var2, ans var3, ady[] var4) {
      double snowman = 0.03125;
      this.t = this.l.a(this.t, snowman * 16, snowman * 16, 16, 16, snowman * 2.0, snowman * 2.0, 1.0);

      for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            ady snowmanxxx = snowman[snowmanxx + snowmanx * 16];
            snowmanxxx.a(this.m, this.h, snowman, snowman * 16 + snowmanx, snowman * 16 + snowmanxx, this.t[snowmanxx + snowmanx * 16]);
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.h.setSeed(snowman * 341873128712L + snowman * 132897987541L);
      ans snowman = new ans();
      this.a(snowman, snowman, snowman);
      this.B = this.m.v().b(this.B, snowman * 16, snowman * 16, 16, 16);
      this.a(snowman, snowman, snowman, this.B);
      if (this.r.r) {
         this.u.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.z) {
         this.z.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.w && this.n) {
         this.x.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.v && this.n) {
         this.w.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.u && this.n) {
         this.v.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.x && this.n) {
         this.y.a(this, this.m, snowman, snowman, snowman);
      }

      if (this.r.y && this.n) {
         this.A.a(this, this.m, snowman, snowman, snowman);
      }

      amy snowmanx = new amy(this.m, snowman, snowman, snowman);
      byte[] snowmanxx = snowmanx.k();

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx.length; snowmanxxx++) {
         snowmanxx[snowmanxxx] = (byte)this.B[snowmanxxx].az;
      }

      snowmanx.b();
      return snowmanx;
   }

   private void a(int var1, int var2, int var3) {
      this.g = this.b.a(this.g, snowman, snowman, 5, 5, this.r.e, this.r.f, this.r.g);
      float snowman = this.r.a;
      float snowmanx = this.r.b;
      this.d = this.k.a(this.d, snowman, snowman, snowman, 5, 33, 5, snowman / this.r.h, snowmanx / this.r.i, snowman / this.r.j);
      this.e = this.i.a(this.e, snowman, snowman, snowman, 5, 33, 5, snowman, snowmanx, snowman);
      this.f = this.j.a(this.f, snowman, snowman, snowman, 5, 33, 5, snowman, snowmanx, snowman);
      int var37 = false;
      int var36 = false;
      int snowmanxx = 0;
      int snowmanxxx = 0;

      for (int snowmanxxxx = 0; snowmanxxxx < 5; snowmanxxxx++) {
         for (int snowmanxxxxx = 0; snowmanxxxxx < 5; snowmanxxxxx++) {
            float snowmanxxxxxx = 0.0F;
            float snowmanxxxxxxx = 0.0F;
            float snowmanxxxxxxxx = 0.0F;
            int snowmanxxxxxxxxx = 2;
            ady snowmanxxxxxxxxxx = this.B[snowmanxxxx + 2 + (snowmanxxxxx + 2) * 10];

            for (int snowmanxxxxxxxxxxx = -snowmanxxxxxxxxx; snowmanxxxxxxxxxxx <= snowmanxxxxxxxxx; snowmanxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxx = -snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx <= snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx++) {
                  ady snowmanxxxxxxxxxxxxx = this.B[snowmanxxxx + snowmanxxxxxxxxxxx + 2 + (snowmanxxxxx + snowmanxxxxxxxxxxxx + 2) * 10];
                  float snowmanxxxxxxxxxxxxxx = this.r.n + snowmanxxxxxxxxxxxxx.an * this.r.m;
                  float snowmanxxxxxxxxxxxxxxx = this.r.p + snowmanxxxxxxxxxxxxx.ao * this.r.o;
                  if (this.o == adr.e && snowmanxxxxxxxxxxxxxx > 0.0F) {
                     snowmanxxxxxxxxxxxxxx = 1.0F + snowmanxxxxxxxxxxxxxx * 2.0F;
                     snowmanxxxxxxxxxxxxxxx = 1.0F + snowmanxxxxxxxxxxxxxxx * 4.0F;
                  }

                  float snowmanxxxxxxxxxxxxxxxx = this.q[snowmanxxxxxxxxxxx + 2 + (snowmanxxxxxxxxxxxx + 2) * 5] / (snowmanxxxxxxxxxxxxxx + 2.0F);
                  if (snowmanxxxxxxxxxxxxx.an > snowmanxxxxxxxxxx.an) {
                     snowmanxxxxxxxxxxxxxxxx /= 2.0F;
                  }

                  snowmanxxxxxx += snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxx += snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxx += snowmanxxxxxxxxxxxxxxxx;
               }
            }

            snowmanxxxxxx /= snowmanxxxxxxxx;
            snowmanxxxxxxx /= snowmanxxxxxxxx;
            snowmanxxxxxx = snowmanxxxxxx * 0.9F + 0.1F;
            snowmanxxxxxxx = (snowmanxxxxxxx * 4.0F - 1.0F) / 8.0F;
            double snowmanxxxxxxxxxxx = this.g[snowmanxxx] / 8000.0;
            if (snowmanxxxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxxx = -snowmanxxxxxxxxxxx * 0.3;
            }

            snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * 3.0 - 2.0;
            if (snowmanxxxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxxx /= 2.0;
               if (snowmanxxxxxxxxxxx < -1.0) {
                  snowmanxxxxxxxxxxx = -1.0;
               }

               snowmanxxxxxxxxxxx /= 1.4;
               snowmanxxxxxxxxxxx /= 2.0;
            } else {
               if (snowmanxxxxxxxxxxx > 1.0) {
                  snowmanxxxxxxxxxxx = 1.0;
               }

               snowmanxxxxxxxxxxx /= 8.0;
            }

            snowmanxxx++;
            double snowmanxxxxxxxxxxxx = snowmanxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxx;
            snowmanxxxxxxxxxxxx += snowmanxxxxxxxxxxx * 0.2;
            snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * this.r.k / 8.0;
            double snowmanxxxxxxxxxxxxxxxxx = this.r.k + snowmanxxxxxxxxxxxx * 4.0;

            for (int snowmanxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxx < 33; snowmanxxxxxxxxxxxxxxxxxx++) {
               double snowmanxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxx) * this.r.l * 128.0 / 256.0 / snowmanxxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxxxxx < 0.0) {
                  snowmanxxxxxxxxxxxxxxxxxxx *= 4.0;
               }

               double snowmanxxxxxxxxxxxxxxxxxxxx = this.e[snowmanxx] / this.r.d;
               double snowmanxxxxxxxxxxxxxxxxxxxxx = this.f[snowmanxx] / this.r.c;
               double snowmanxxxxxxxxxxxxxxxxxxxxxx = (this.d[snowmanxx] / 10.0 + 1.0) / 2.0;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx) - snowmanxxxxxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxxxx > 29) {
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxx - 29) / 3.0F;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx * (1.0 - snowmanxxxxxxxxxxxxxxxxxxxxxxxx) + -10.0 * snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
               }

               this.p[snowmanxx] = snowmanxxxxxxxxxxxxxxxxxxxxxxx;
               snowmanxx++;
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
      int snowman = snowman * 16;
      int snowmanx = snowman * 16;
      cj snowmanxx = new cj(snowman, 0, snowmanx);
      ady snowmanxxx = this.m.b(snowmanxx.a(16, 0, 16));
      this.h.setSeed(this.m.J());
      long snowmanxxxx = this.h.nextLong() / 2L * 2L + 1L;
      long snowmanxxxxx = this.h.nextLong() / 2L * 2L + 1L;
      this.h.setSeed(snowman * snowmanxxxx + snowman * snowmanxxxxx ^ this.m.J());
      boolean snowmanxxxxxx = false;
      adg snowmanxxxxxxx = new adg(snowman, snowman);
      if (this.r.w && this.n) {
         this.x.a(this.m, this.h, snowmanxxxxxxx);
      }

      if (this.r.v && this.n) {
         snowmanxxxxxx = this.w.a(this.m, this.h, snowmanxxxxxxx);
      }

      if (this.r.u && this.n) {
         this.v.a(this.m, this.h, snowmanxxxxxxx);
      }

      if (this.r.x && this.n) {
         this.y.a(this.m, this.h, snowmanxxxxxxx);
      }

      if (this.r.y && this.n) {
         this.A.a(this.m, this.h, snowmanxxxxxxx);
      }

      if (snowmanxxx != ady.r && snowmanxxx != ady.G && this.r.A && !snowmanxxxxxx && this.h.nextInt(this.r.B) == 0) {
         int snowmanxxxxxxxx = this.h.nextInt(16) + 8;
         int snowmanxxxxxxxxx = this.h.nextInt(256);
         int snowmanxxxxxxxxxx = this.h.nextInt(16) + 8;
         new apc(afi.j).b(this.m, this.h, snowmanxx.a(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx));
      }

      if (!snowmanxxxxxx && this.h.nextInt(this.r.D / 10) == 0 && this.r.C) {
         int snowmanxxxxxxxx = this.h.nextInt(16) + 8;
         int snowmanxxxxxxxxx = this.h.nextInt(this.h.nextInt(248) + 8);
         int snowmanxxxxxxxxxx = this.h.nextInt(16) + 8;
         if (snowmanxxxxxxxxx < this.m.F() || this.h.nextInt(this.r.D / 8) == 0) {
            new apc(afi.l).b(this.m, this.h, snowmanxx.a(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx));
         }
      }

      if (this.r.s) {
         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < this.r.t; snowmanxxxxxxxx++) {
            int snowmanxxxxxxxxx = this.h.nextInt(16) + 8;
            int snowmanxxxxxxxxxx = this.h.nextInt(256);
            int snowmanxxxxxxxxxxx = this.h.nextInt(16) + 8;
            new api().b(this.m, this.h, snowmanxx.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx));
         }
      }

      snowmanxxx.a(this.m, this.h, new cj(snowman, 0, snowmanx));
      adt.a(this.m, snowmanxxx, snowman + 8, snowmanx + 8, 16, 16, this.h);
      snowmanxx = snowmanxx.a(8, 0, 8);

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 16; snowmanxxxxxxxx++) {
         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 16; snowmanxxxxxxxxx++) {
            cj snowmanxxxxxxxxxx = this.m.q(snowmanxx.a(snowmanxxxxxxxx, 0, snowmanxxxxxxxxx));
            cj snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b();
            if (this.m.v(snowmanxxxxxxxxxxx)) {
               this.m.a(snowmanxxxxxxxxxxx, afi.aI.Q(), 2);
            }

            if (this.m.f(snowmanxxxxxxxxxx, true)) {
               this.m.a(snowmanxxxxxxxxxx, afi.aH.Q(), 2);
            }
         }
      }

      agr.N = false;
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      boolean snowman = false;
      if (this.r.y && this.n && snowman.w() < 3600L) {
         snowman |= this.A.a(this.m, this.h, new adg(snowman, snowman));
      }

      return snowman;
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
      ady snowman = this.m.b(snowman);
      if (this.n) {
         if (snowman == pt.a && this.y.a(snowman)) {
            return this.y.b();
         }

         if (snowman == pt.a && this.r.y && this.A.a(this.m, snowman)) {
            return this.A.b();
         }
      }

      return snowman.a(snowman);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return "Stronghold".equals(snowman) && this.v != null ? this.v.b(snowman, snowman) : null;
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void a(amy var1, int var2, int var3) {
      if (this.r.w && this.n) {
         this.x.a(this, this.m, snowman, snowman, null);
      }

      if (this.r.v && this.n) {
         this.w.a(this, this.m, snowman, snowman, null);
      }

      if (this.r.u && this.n) {
         this.v.a(this, this.m, snowman, snowman, null);
      }

      if (this.r.x && this.n) {
         this.y.a(this, this.m, snowman, snowman, null);
      }

      if (this.r.y && this.n) {
         this.A.a(this, this.m, snowman, snowman, null);
      }
   }

   @Override
   public amy a(cj var1) {
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
