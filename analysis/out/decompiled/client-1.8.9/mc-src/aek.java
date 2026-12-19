import java.util.Arrays;
import java.util.Random;

public class aek extends ady {
   private alz[] aD;
   private long aE;
   private ard aF;
   private ard aG;
   private ard aH;
   private boolean aI;
   private boolean aJ;

   public aek(int var1, boolean var2, boolean var3) {
      super(☃);
      this.aI = ☃;
      this.aJ = ☃;
      this.b();
      this.a(2.0F, 0.0F);
      this.au.clear();
      this.ak = afi.m.Q().a(ajh.a, ajh.a.b);
      this.al = afi.cu.Q();
      this.as.A = -999;
      this.as.D = 20;
      this.as.F = 3;
      this.as.G = 5;
      this.as.B = 0;
      this.au.clear();
      if (☃) {
         this.as.A = 5;
      }
   }

   @Override
   public aoh a(Random var1) {
      return this.aA;
   }

   @Override
   public int c(cj var1) {
      return 10387789;
   }

   @Override
   public int b(cj var1) {
      return 9470285;
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      if (this.aD == null || this.aE != ☃.J()) {
         this.a(☃.J());
      }

      if (this.aF == null || this.aG == null || this.aE != ☃.J()) {
         Random ☃ = new Random(this.aE);
         this.aF = new ard(☃, 4);
         this.aG = new ard(☃, 1);
      }

      this.aE = ☃.J();
      double ☃ = 0.0;
      if (this.aI) {
         int ☃x = (☃ & -16) + (☃ & 15);
         int ☃xx = (☃ & -16) + (☃ & 15);
         double ☃xxx = Math.min(Math.abs(☃), this.aF.a(☃x * 0.25, ☃xx * 0.25));
         if (☃xxx > 0.0) {
            double ☃xxxx = 0.001953125;
            double ☃xxxxx = Math.abs(this.aG.a(☃x * ☃xxxx, ☃xx * ☃xxxx));
            ☃ = ☃xxx * ☃xxx * 2.5;
            double ☃xxxxxx = Math.ceil(☃xxxxx * 50.0) + 14.0;
            if (☃ > ☃xxxxxx) {
               ☃ = ☃xxxxxx;
            }

            ☃ += 64.0;
         }
      }

      int ☃x = ☃ & 15;
      int ☃xx = ☃ & 15;
      int ☃xxx = ☃.F();
      alz ☃xxxx = afi.cu.Q();
      alz ☃xxxxx = this.al;
      int ☃xxxxxx = (int)(☃ / 3.0 + 3.0 + ☃.nextDouble() * 0.25);
      boolean ☃xxxxxxx = Math.cos(☃ / 3.0 * Math.PI) > 0.0;
      int ☃xxxxxxxx = -1;
      boolean ☃xxxxxxxxx = false;

      for (int ☃xxxxxxxxxx = 255; ☃xxxxxxxxxx >= 0; ☃xxxxxxxxxx--) {
         if (☃.a(☃xx, ☃xxxxxxxxxx, ☃x).c().t() == arm.a && ☃xxxxxxxxxx < (int)☃) {
            ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, afi.b.Q());
         }

         if (☃xxxxxxxxxx <= ☃.nextInt(5)) {
            ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, afi.h.Q());
         } else {
            alz ☃xxxxxxxxxxx = ☃.a(☃xx, ☃xxxxxxxxxx, ☃x);
            if (☃xxxxxxxxxxx.c().t() == arm.a) {
               ☃xxxxxxxx = -1;
            } else if (☃xxxxxxxxxxx.c() == afi.b) {
               if (☃xxxxxxxx == -1) {
                  ☃xxxxxxxxx = false;
                  if (☃xxxxxx <= 0) {
                     ☃xxxx = null;
                     ☃xxxxx = afi.b.Q();
                  } else if (☃xxxxxxxxxx >= ☃xxx - 4 && ☃xxxxxxxxxx <= ☃xxx + 1) {
                     ☃xxxx = afi.cu.Q();
                     ☃xxxxx = this.al;
                  }

                  if (☃xxxxxxxxxx < ☃xxx && (☃xxxx == null || ☃xxxx.c().t() == arm.a)) {
                     ☃xxxx = afi.j.Q();
                  }

                  ☃xxxxxxxx = ☃xxxxxx + Math.max(0, ☃xxxxxxxxxx - ☃xxx);
                  if (☃xxxxxxxxxx >= ☃xxx - 1) {
                     if (!this.aJ || ☃xxxxxxxxxx <= 86 + ☃xxxxxx * 2) {
                        if (☃xxxxxxxxxx > ☃xxx + 3 + ☃xxxxxx) {
                           alz ☃xxxxxxxxxxxx;
                           if (☃xxxxxxxxxx < 64 || ☃xxxxxxxxxx > 127) {
                              ☃xxxxxxxxxxxx = afi.cu.Q().a(afv.a, zd.b);
                           } else if (☃xxxxxxx) {
                              ☃xxxxxxxxxxxx = afi.cz.Q();
                           } else {
                              ☃xxxxxxxxxxxx = this.a(☃, ☃xxxxxxxxxx, ☃);
                           }

                           ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, ☃xxxxxxxxxxxx);
                        } else {
                           ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, this.ak);
                           ☃xxxxxxxxx = true;
                        }
                     } else if (☃xxxxxxx) {
                        ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, afi.d.Q().a(agf.a, agf.a.b));
                     } else {
                        ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, afi.c.Q());
                     }
                  } else {
                     ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, ☃xxxxx);
                     if (☃xxxxx.c() == afi.cu) {
                        ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, ☃xxxxx.c().Q().a(afv.a, zd.b));
                     }
                  }
               } else if (☃xxxxxxxx > 0) {
                  ☃xxxxxxxx--;
                  if (☃xxxxxxxxx) {
                     ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, afi.cu.Q().a(afv.a, zd.b));
                  } else {
                     alz ☃xxxxxxxxxxxx = this.a(☃, ☃xxxxxxxxxx, ☃);
                     ☃.a(☃xx, ☃xxxxxxxxxx, ☃x, ☃xxxxxxxxxxxx);
                  }
               }
            }
         }
      }
   }

   private void a(long var1) {
      this.aD = new alz[64];
      Arrays.fill(this.aD, afi.cz.Q());
      Random ☃ = new Random(☃);
      this.aH = new ard(☃, 1);

      for (int ☃x = 0; ☃x < 64; ☃x++) {
         ☃x += ☃.nextInt(5) + 1;
         if (☃x < 64) {
            this.aD[☃x] = afi.cu.Q().a(afv.a, zd.b);
         }
      }

      int ☃xx = ☃.nextInt(4) + 2;

      for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
         int ☃xxxx = ☃.nextInt(3) + 1;
         int ☃xxxxx = ☃.nextInt(64);

         for (int ☃xxxxxx = 0; ☃xxxxx + ☃xxxxxx < 64 && ☃xxxxxx < ☃xxxx; ☃xxxxxx++) {
            this.aD[☃xxxxx + ☃xxxxxx] = afi.cu.Q().a(afv.a, zd.e);
         }
      }

      int ☃xxx = ☃.nextInt(4) + 2;

      for (int ☃xxxx = 0; ☃xxxx < ☃xxx; ☃xxxx++) {
         int ☃xxxxx = ☃.nextInt(3) + 2;
         int ☃xxxxxx = ☃.nextInt(64);

         for (int ☃xxxxxxx = 0; ☃xxxxxx + ☃xxxxxxx < 64 && ☃xxxxxxx < ☃xxxxx; ☃xxxxxxx++) {
            this.aD[☃xxxxxx + ☃xxxxxxx] = afi.cu.Q().a(afv.a, zd.m);
         }
      }

      int ☃xxxx = ☃.nextInt(4) + 2;

      for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx; ☃xxxxx++) {
         int ☃xxxxxx = ☃.nextInt(3) + 1;
         int ☃xxxxxxx = ☃.nextInt(64);

         for (int ☃xxxxxxxx = 0; ☃xxxxxxx + ☃xxxxxxxx < 64 && ☃xxxxxxxx < ☃xxxxxx; ☃xxxxxxxx++) {
            this.aD[☃xxxxxxx + ☃xxxxxxxx] = afi.cu.Q().a(afv.a, zd.o);
         }
      }

      int ☃xxxxx = ☃.nextInt(3) + 3;
      int ☃xxxxxx = 0;

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxxx; ☃xxxxxxx++) {
         int ☃xxxxxxxx = 1;
         ☃xxxxxx += ☃.nextInt(16) + 4;

         for (int ☃xxxxxxxxx = 0; ☃xxxxxx + ☃xxxxxxxxx < 64 && ☃xxxxxxxxx < ☃xxxxxxxx; ☃xxxxxxxxx++) {
            this.aD[☃xxxxxx + ☃xxxxxxxxx] = afi.cu.Q().a(afv.a, zd.a);
            if (☃xxxxxx + ☃xxxxxxxxx > 1 && ☃.nextBoolean()) {
               this.aD[☃xxxxxx + ☃xxxxxxxxx - 1] = afi.cu.Q().a(afv.a, zd.i);
            }

            if (☃xxxxxx + ☃xxxxxxxxx < 63 && ☃.nextBoolean()) {
               this.aD[☃xxxxxx + ☃xxxxxxxxx + 1] = afi.cu.Q().a(afv.a, zd.i);
            }
         }
      }
   }

   private alz a(int var1, int var2, int var3) {
      int ☃ = (int)Math.round(this.aH.a(☃ * 1.0 / 512.0, ☃ * 1.0 / 512.0) * 2.0);
      return this.aD[(☃ + ☃ + 64) % 64];
   }

   @Override
   protected ady d(int var1) {
      boolean ☃ = this.az == ady.aa.az;
      aek ☃x = new aek(☃, ☃, this.aJ);
      if (!☃) {
         ☃x.a(g);
         ☃x.a(this.ah + " M");
      } else {
         ☃x.a(this.ah + " (Bryce)");
      }

      ☃x.a(this.ai, true);
      return ☃x;
   }
}
