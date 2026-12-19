import java.util.List;
import java.util.Random;

public class aob implements amv {
   private Random h;
   private arc i;
   private arc j;
   private arc k;
   public arc a;
   public arc b;
   private adm l;
   private double[] m;
   private ady[] n;
   double[] c;
   double[] d;
   double[] e;
   double[] f;
   double[] g;

   public aob(adm var1, long var2) {
      this.l = snowman;
      this.h = new Random(snowman);
      this.i = new arc(this.h, 16);
      this.j = new arc(this.h, 16);
      this.k = new arc(this.h, 8);
      this.a = new arc(this.h, 10);
      this.b = new arc(this.h, 16);
   }

   public void a(int var1, int var2, ans var3) {
      int snowman = 2;
      int snowmanx = snowman + 1;
      int snowmanxx = 33;
      int snowmanxxx = snowman + 1;
      this.m = this.a(this.m, snowman * snowman, 0, snowman * snowman, snowmanx, snowmanxx, snowmanxxx);

      for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
         for (int snowmanxxxxx = 0; snowmanxxxxx < snowman; snowmanxxxxx++) {
            for (int snowmanxxxxxx = 0; snowmanxxxxxx < 32; snowmanxxxxxx++) {
               double snowmanxxxxxxx = 0.25;
               double snowmanxxxxxxxx = this.m[((snowmanxxxx + 0) * snowmanxxx + snowmanxxxxx + 0) * snowmanxx + snowmanxxxxxx + 0];
               double snowmanxxxxxxxxx = this.m[((snowmanxxxx + 0) * snowmanxxx + snowmanxxxxx + 1) * snowmanxx + snowmanxxxxxx + 0];
               double snowmanxxxxxxxxxx = this.m[((snowmanxxxx + 1) * snowmanxxx + snowmanxxxxx + 0) * snowmanxx + snowmanxxxxxx + 0];
               double snowmanxxxxxxxxxxx = this.m[((snowmanxxxx + 1) * snowmanxxx + snowmanxxxxx + 1) * snowmanxx + snowmanxxxxxx + 0];
               double snowmanxxxxxxxxxxxx = (this.m[((snowmanxxxx + 0) * snowmanxxx + snowmanxxxxx + 0) * snowmanxx + snowmanxxxxxx + 1] - snowmanxxxxxxxx) * snowmanxxxxxxx;
               double snowmanxxxxxxxxxxxxx = (this.m[((snowmanxxxx + 0) * snowmanxxx + snowmanxxxxx + 1) * snowmanxx + snowmanxxxxxx + 1] - snowmanxxxxxxxxx) * snowmanxxxxxxx;
               double snowmanxxxxxxxxxxxxxx = (this.m[((snowmanxxxx + 1) * snowmanxxx + snowmanxxxxx + 0) * snowmanxx + snowmanxxxxxx + 1] - snowmanxxxxxxxxxx) * snowmanxxxxxxx;
               double snowmanxxxxxxxxxxxxxxx = (this.m[((snowmanxxxx + 1) * snowmanxxx + snowmanxxxxx + 1) * snowmanxx + snowmanxxxxxx + 1] - snowmanxxxxxxxxxxx) * snowmanxxxxxxx;

               for (int snowmanxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxx = 0.125;
                  double snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxx - snowmanxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx - snowmanxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxx;

                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxx < 8; snowmanxxxxxxxxxxxxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.125;
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx;
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxxxxxx;

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < 8; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx > 0.0) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.bH.Q();
                        }

                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxx * 8;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxx * 4;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxx * 8;
                        snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     snowmanxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxx;
                  }

                  snowmanxxxxxxxx += snowmanxxxxxxxxxxxx;
                  snowmanxxxxxxxxx += snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxx += snowmanxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void a(ans var1) {
      for (int snowman = 0; snowman < 16; snowman++) {
         for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
            int snowmanxx = 1;
            int snowmanxxx = -1;
            alz snowmanxxxx = afi.bH.Q();
            alz snowmanxxxxx = afi.bH.Q();

            for (int snowmanxxxxxx = 127; snowmanxxxxxx >= 0; snowmanxxxxxx--) {
               alz snowmanxxxxxxx = snowman.a(snowman, snowmanxxxxxx, snowmanx);
               if (snowmanxxxxxxx.c().t() == arm.a) {
                  snowmanxxx = -1;
               } else if (snowmanxxxxxxx.c() == afi.b) {
                  if (snowmanxxx == -1) {
                     if (snowmanxx <= 0) {
                        snowmanxxxx = afi.a.Q();
                        snowmanxxxxx = afi.bH.Q();
                     }

                     snowmanxxx = snowmanxx;
                     if (snowmanxxxxxx >= 0) {
                        snowman.a(snowman, snowmanxxxxxx, snowmanx, snowmanxxxx);
                     } else {
                        snowman.a(snowman, snowmanxxxxxx, snowmanx, snowmanxxxxx);
                     }
                  } else if (snowmanxxx > 0) {
                     snowmanxxx--;
                     snowman.a(snowman, snowmanxxxxxx, snowmanx, snowmanxxxxx);
                  }
               }
            }
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.h.setSeed(snowman * 341873128712L + snowman * 132897987541L);
      ans snowman = new ans();
      this.n = this.l.v().b(this.n, snowman * 16, snowman * 16, 16, 16);
      this.a(snowman, snowman, snowman);
      this.a(snowman);
      amy snowmanx = new amy(this.l, snowman, snowman, snowman);
      byte[] snowmanxx = snowmanx.k();

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx.length; snowmanxxx++) {
         snowmanxx[snowmanxxx] = (byte)this.n[snowmanxxx].az;
      }

      snowmanx.b();
      return snowmanx;
   }

   private double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (snowman == null) {
         snowman = new double[snowman * snowman * snowman];
      }

      double snowman = 684.412;
      double snowmanx = 684.412;
      this.f = this.a.a(this.f, snowman, snowman, snowman, snowman, 1.121, 1.121, 0.5);
      this.g = this.b.a(this.g, snowman, snowman, snowman, snowman, 200.0, 200.0, 0.5);
      snowman *= 2.0;
      this.c = this.k.a(this.c, snowman, snowman, snowman, snowman, snowman, snowman, snowman / 80.0, snowmanx / 160.0, snowman / 80.0);
      this.d = this.i.a(this.d, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowmanx, snowman);
      this.e = this.j.a(this.e, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowmanx, snowman);
      int snowmanxx = 0;

      for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
         for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
            float snowmanxxxxx = (snowmanxxx + snowman) / 1.0F;
            float snowmanxxxxxx = (snowmanxxxx + snowman) / 1.0F;
            float snowmanxxxxxxx = 100.0F - ns.c(snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx) * 8.0F;
            if (snowmanxxxxxxx > 80.0F) {
               snowmanxxxxxxx = 80.0F;
            }

            if (snowmanxxxxxxx < -100.0F) {
               snowmanxxxxxxx = -100.0F;
            }

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman; snowmanxxxxxxxx++) {
               double snowmanxxxxxxxxx = 0.0;
               double snowmanxxxxxxxxxx = this.d[snowmanxx] / 512.0;
               double snowmanxxxxxxxxxxx = this.e[snowmanxx] / 512.0;
               double snowmanxxxxxxxxxxxx = (this.c[snowmanxx] / 10.0 + 1.0) / 2.0;
               if (snowmanxxxxxxxxxxxx < 0.0) {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxx;
               } else if (snowmanxxxxxxxxxxxx > 1.0) {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxxx;
               } else {
                  snowmanxxxxxxxxx = snowmanxxxxxxxxxx + (snowmanxxxxxxxxxxx - snowmanxxxxxxxxxx) * snowmanxxxxxxxxxxxx;
               }

               snowmanxxxxxxxxx -= 8.0;
               snowmanxxxxxxxxx += snowmanxxxxxxx;
               int snowmanxxxxxxxxxxxxx = 2;
               if (snowmanxxxxxxxx > snowman / 2 - snowmanxxxxxxxxxxxxx) {
                  double snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxx - (snowman / 2 - snowmanxxxxxxxxxxxxx)) / 64.0F;
                  snowmanxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxx, 0.0, 1.0);
                  snowmanxxxxxxxxx = snowmanxxxxxxxxx * (1.0 - snowmanxxxxxxxxxxxxxx) + -3000.0 * snowmanxxxxxxxxxxxxxx;
               }

               int var34 = 8;
               if (snowmanxxxxxxxx < var34) {
                  double snowmanxxxxxxxxxxxxxx = (var34 - snowmanxxxxxxxx) / (var34 - 1.0F);
                  snowmanxxxxxxxxx = snowmanxxxxxxxxx * (1.0 - snowmanxxxxxxxxxxxxxx) + -30.0 * snowmanxxxxxxxxxxxxxx;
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
      this.l.b(snowman.a(16, 0, 16)).a(this.l, this.l.s, snowman);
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
      return "RandomLevelSource";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      return this.l.b(snowman).a(snowman);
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
   }

   @Override
   public amy a(cj var1) {
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
