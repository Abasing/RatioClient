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
      this.l = ☃;
      this.h = new Random(☃);
      this.i = new arc(this.h, 16);
      this.j = new arc(this.h, 16);
      this.k = new arc(this.h, 8);
      this.a = new arc(this.h, 10);
      this.b = new arc(this.h, 16);
   }

   public void a(int var1, int var2, ans var3) {
      int ☃ = 2;
      int ☃x = ☃ + 1;
      int ☃xx = 33;
      int ☃xxx = ☃ + 1;
      this.m = this.a(this.m, ☃ * ☃, 0, ☃ * ☃, ☃x, ☃xx, ☃xxx);

      for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
         for (int ☃xxxxx = 0; ☃xxxxx < ☃; ☃xxxxx++) {
            for (int ☃xxxxxx = 0; ☃xxxxxx < 32; ☃xxxxxx++) {
               double ☃xxxxxxx = 0.25;
               double ☃xxxxxxxx = this.m[((☃xxxx + 0) * ☃xxx + ☃xxxxx + 0) * ☃xx + ☃xxxxxx + 0];
               double ☃xxxxxxxxx = this.m[((☃xxxx + 0) * ☃xxx + ☃xxxxx + 1) * ☃xx + ☃xxxxxx + 0];
               double ☃xxxxxxxxxx = this.m[((☃xxxx + 1) * ☃xxx + ☃xxxxx + 0) * ☃xx + ☃xxxxxx + 0];
               double ☃xxxxxxxxxxx = this.m[((☃xxxx + 1) * ☃xxx + ☃xxxxx + 1) * ☃xx + ☃xxxxxx + 0];
               double ☃xxxxxxxxxxxx = (this.m[((☃xxxx + 0) * ☃xxx + ☃xxxxx + 0) * ☃xx + ☃xxxxxx + 1] - ☃xxxxxxxx) * ☃xxxxxxx;
               double ☃xxxxxxxxxxxxx = (this.m[((☃xxxx + 0) * ☃xxx + ☃xxxxx + 1) * ☃xx + ☃xxxxxx + 1] - ☃xxxxxxxxx) * ☃xxxxxxx;
               double ☃xxxxxxxxxxxxxx = (this.m[((☃xxxx + 1) * ☃xxx + ☃xxxxx + 0) * ☃xx + ☃xxxxxx + 1] - ☃xxxxxxxxxx) * ☃xxxxxxx;
               double ☃xxxxxxxxxxxxxxx = (this.m[((☃xxxx + 1) * ☃xxx + ☃xxxxx + 1) * ☃xx + ☃xxxxxx + 1] - ☃xxxxxxxxxxx) * ☃xxxxxxx;

               for (int ☃xxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxx++) {
                  double ☃xxxxxxxxxxxxxxxxx = 0.125;
                  double ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxx - ☃xxxxxxxx) * ☃xxxxxxxxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxx - ☃xxxxxxxxx) * ☃xxxxxxxxxxxxxxxxx;

                  for (int ☃xxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxx < 8; ☃xxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.125;
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxx < 8; ☃xxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                        alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = null;
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxx > 0.0) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.bH.Q();
                        }

                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxx * 8;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + ☃xxxxxx * 4;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxx * 8;
                        ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
                        ☃xxxxxxxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
                     }

                     ☃xxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxx;
                  }

                  ☃xxxxxxxx += ☃xxxxxxxxxxxx;
                  ☃xxxxxxxxx += ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxx += ☃xxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx += ☃xxxxxxxxxxxxxxx;
               }
            }
         }
      }
   }

   public void a(ans var1) {
      for (int ☃ = 0; ☃ < 16; ☃++) {
         for (int ☃x = 0; ☃x < 16; ☃x++) {
            int ☃xx = 1;
            int ☃xxx = -1;
            alz ☃xxxx = afi.bH.Q();
            alz ☃xxxxx = afi.bH.Q();

            for (int ☃xxxxxx = 127; ☃xxxxxx >= 0; ☃xxxxxx--) {
               alz ☃xxxxxxx = ☃.a(☃, ☃xxxxxx, ☃x);
               if (☃xxxxxxx.c().t() == arm.a) {
                  ☃xxx = -1;
               } else if (☃xxxxxxx.c() == afi.b) {
                  if (☃xxx == -1) {
                     if (☃xx <= 0) {
                        ☃xxxx = afi.a.Q();
                        ☃xxxxx = afi.bH.Q();
                     }

                     ☃xxx = ☃xx;
                     if (☃xxxxxx >= 0) {
                        ☃.a(☃, ☃xxxxxx, ☃x, ☃xxxx);
                     } else {
                        ☃.a(☃, ☃xxxxxx, ☃x, ☃xxxxx);
                     }
                  } else if (☃xxx > 0) {
                     ☃xxx--;
                     ☃.a(☃, ☃xxxxxx, ☃x, ☃xxxxx);
                  }
               }
            }
         }
      }
   }

   @Override
   public amy d(int var1, int var2) {
      this.h.setSeed(☃ * 341873128712L + ☃ * 132897987541L);
      ans ☃ = new ans();
      this.n = this.l.v().b(this.n, ☃ * 16, ☃ * 16, 16, 16);
      this.a(☃, ☃, ☃);
      this.a(☃);
      amy ☃x = new amy(this.l, ☃, ☃, ☃);
      byte[] ☃xx = ☃x.k();

      for (int ☃xxx = 0; ☃xxx < ☃xx.length; ☃xxx++) {
         ☃xx[☃xxx] = (byte)this.n[☃xxx].az;
      }

      ☃x.b();
      return ☃x;
   }

   private double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (☃ == null) {
         ☃ = new double[☃ * ☃ * ☃];
      }

      double ☃ = 684.412;
      double ☃x = 684.412;
      this.f = this.a.a(this.f, ☃, ☃, ☃, ☃, 1.121, 1.121, 0.5);
      this.g = this.b.a(this.g, ☃, ☃, ☃, ☃, 200.0, 200.0, 0.5);
      ☃ *= 2.0;
      this.c = this.k.a(this.c, ☃, ☃, ☃, ☃, ☃, ☃, ☃ / 80.0, ☃x / 160.0, ☃ / 80.0);
      this.d = this.i.a(this.d, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃x, ☃);
      this.e = this.j.a(this.e, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃x, ☃);
      int ☃xx = 0;

      for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
         for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
            float ☃xxxxx = (☃xxx + ☃) / 1.0F;
            float ☃xxxxxx = (☃xxxx + ☃) / 1.0F;
            float ☃xxxxxxx = 100.0F - ns.c(☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx) * 8.0F;
            if (☃xxxxxxx > 80.0F) {
               ☃xxxxxxx = 80.0F;
            }

            if (☃xxxxxxx < -100.0F) {
               ☃xxxxxxx = -100.0F;
            }

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃; ☃xxxxxxxx++) {
               double ☃xxxxxxxxx = 0.0;
               double ☃xxxxxxxxxx = this.d[☃xx] / 512.0;
               double ☃xxxxxxxxxxx = this.e[☃xx] / 512.0;
               double ☃xxxxxxxxxxxx = (this.c[☃xx] / 10.0 + 1.0) / 2.0;
               if (☃xxxxxxxxxxxx < 0.0) {
                  ☃xxxxxxxxx = ☃xxxxxxxxxx;
               } else if (☃xxxxxxxxxxxx > 1.0) {
                  ☃xxxxxxxxx = ☃xxxxxxxxxxx;
               } else {
                  ☃xxxxxxxxx = ☃xxxxxxxxxx + (☃xxxxxxxxxxx - ☃xxxxxxxxxx) * ☃xxxxxxxxxxxx;
               }

               ☃xxxxxxxxx -= 8.0;
               ☃xxxxxxxxx += ☃xxxxxxx;
               int ☃xxxxxxxxxxxxx = 2;
               if (☃xxxxxxxx > ☃ / 2 - ☃xxxxxxxxxxxxx) {
                  double ☃xxxxxxxxxxxxxx = (☃xxxxxxxx - (☃ / 2 - ☃xxxxxxxxxxxxx)) / 64.0F;
                  ☃xxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxx, 0.0, 1.0);
                  ☃xxxxxxxxx = ☃xxxxxxxxx * (1.0 - ☃xxxxxxxxxxxxxx) + -3000.0 * ☃xxxxxxxxxxxxxx;
               }

               int var34 = 8;
               if (☃xxxxxxxx < var34) {
                  double ☃xxxxxxxxxxxxxx = (var34 - ☃xxxxxxxx) / (var34 - 1.0F);
                  ☃xxxxxxxxx = ☃xxxxxxxxx * (1.0 - ☃xxxxxxxxxxxxxx) + -30.0 * ☃xxxxxxxxxxxxxx;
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
      this.l.b(☃.a(16, 0, 16)).a(this.l, this.l.s, ☃);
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
      return this.l.b(☃).a(☃);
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
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }
}
