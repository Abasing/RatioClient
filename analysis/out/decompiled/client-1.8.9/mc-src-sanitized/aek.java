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
      super(snowman);
      this.aI = snowman;
      this.aJ = snowman;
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
      if (snowman) {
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
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      if (this.aD == null || this.aE != snowman.J()) {
         this.a(snowman.J());
      }

      if (this.aF == null || this.aG == null || this.aE != snowman.J()) {
         Random snowman = new Random(this.aE);
         this.aF = new ard(snowman, 4);
         this.aG = new ard(snowman, 1);
      }

      this.aE = snowman.J();
      double snowman = 0.0;
      if (this.aI) {
         int snowmanx = (snowman & -16) + (snowman & 15);
         int snowmanxx = (snowman & -16) + (snowman & 15);
         double snowmanxxx = Math.min(Math.abs(snowman), this.aF.a(snowmanx * 0.25, snowmanxx * 0.25));
         if (snowmanxxx > 0.0) {
            double snowmanxxxx = 0.001953125;
            double snowmanxxxxx = Math.abs(this.aG.a(snowmanx * snowmanxxxx, snowmanxx * snowmanxxxx));
            snowman = snowmanxxx * snowmanxxx * 2.5;
            double snowmanxxxxxx = Math.ceil(snowmanxxxxx * 50.0) + 14.0;
            if (snowman > snowmanxxxxxx) {
               snowman = snowmanxxxxxx;
            }

            snowman += 64.0;
         }
      }

      int snowmanx = snowman & 15;
      int snowmanxx = snowman & 15;
      int snowmanxxx = snowman.F();
      alz snowmanxxxx = afi.cu.Q();
      alz snowmanxxxxx = this.al;
      int snowmanxxxxxx = (int)(snowman / 3.0 + 3.0 + snowman.nextDouble() * 0.25);
      boolean snowmanxxxxxxx = Math.cos(snowman / 3.0 * Math.PI) > 0.0;
      int snowmanxxxxxxxx = -1;
      boolean snowmanxxxxxxxxx = false;

      for (int snowmanxxxxxxxxxx = 255; snowmanxxxxxxxxxx >= 0; snowmanxxxxxxxxxx--) {
         if (snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx).c().t() == arm.a && snowmanxxxxxxxxxx < (int)snowman) {
            snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, afi.b.Q());
         }

         if (snowmanxxxxxxxxxx <= snowman.nextInt(5)) {
            snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, afi.h.Q());
         } else {
            alz snowmanxxxxxxxxxxx = snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx);
            if (snowmanxxxxxxxxxxx.c().t() == arm.a) {
               snowmanxxxxxxxx = -1;
            } else if (snowmanxxxxxxxxxxx.c() == afi.b) {
               if (snowmanxxxxxxxx == -1) {
                  snowmanxxxxxxxxx = false;
                  if (snowmanxxxxxx <= 0) {
                     snowmanxxxx = null;
                     snowmanxxxxx = afi.b.Q();
                  } else if (snowmanxxxxxxxxxx >= snowmanxxx - 4 && snowmanxxxxxxxxxx <= snowmanxxx + 1) {
                     snowmanxxxx = afi.cu.Q();
                     snowmanxxxxx = this.al;
                  }

                  if (snowmanxxxxxxxxxx < snowmanxxx && (snowmanxxxx == null || snowmanxxxx.c().t() == arm.a)) {
                     snowmanxxxx = afi.j.Q();
                  }

                  snowmanxxxxxxxx = snowmanxxxxxx + Math.max(0, snowmanxxxxxxxxxx - snowmanxxx);
                  if (snowmanxxxxxxxxxx >= snowmanxxx - 1) {
                     if (!this.aJ || snowmanxxxxxxxxxx <= 86 + snowmanxxxxxx * 2) {
                        if (snowmanxxxxxxxxxx > snowmanxxx + 3 + snowmanxxxxxx) {
                           alz snowmanxxxxxxxxxxxx;
                           if (snowmanxxxxxxxxxx < 64 || snowmanxxxxxxxxxx > 127) {
                              snowmanxxxxxxxxxxxx = afi.cu.Q().a(afv.a, zd.b);
                           } else if (snowmanxxxxxxx) {
                              snowmanxxxxxxxxxxxx = afi.cz.Q();
                           } else {
                              snowmanxxxxxxxxxxxx = this.a(snowman, snowmanxxxxxxxxxx, snowman);
                           }

                           snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, snowmanxxxxxxxxxxxx);
                        } else {
                           snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, this.ak);
                           snowmanxxxxxxxxx = true;
                        }
                     } else if (snowmanxxxxxxx) {
                        snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, afi.d.Q().a(agf.a, agf.a.b));
                     } else {
                        snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, afi.c.Q());
                     }
                  } else {
                     snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, snowmanxxxxx);
                     if (snowmanxxxxx.c() == afi.cu) {
                        snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, snowmanxxxxx.c().Q().a(afv.a, zd.b));
                     }
                  }
               } else if (snowmanxxxxxxxx > 0) {
                  snowmanxxxxxxxx--;
                  if (snowmanxxxxxxxxx) {
                     snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, afi.cu.Q().a(afv.a, zd.b));
                  } else {
                     alz snowmanxxxxxxxxxxxx = this.a(snowman, snowmanxxxxxxxxxx, snowman);
                     snowman.a(snowmanxx, snowmanxxxxxxxxxx, snowmanx, snowmanxxxxxxxxxxxx);
                  }
               }
            }
         }
      }
   }

   private void a(long var1) {
      this.aD = new alz[64];
      Arrays.fill(this.aD, afi.cz.Q());
      Random snowman = new Random(snowman);
      this.aH = new ard(snowman, 1);

      for (int snowmanx = 0; snowmanx < 64; snowmanx++) {
         snowmanx += snowman.nextInt(5) + 1;
         if (snowmanx < 64) {
            this.aD[snowmanx] = afi.cu.Q().a(afv.a, zd.b);
         }
      }

      int snowmanxx = snowman.nextInt(4) + 2;

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
         int snowmanxxxx = snowman.nextInt(3) + 1;
         int snowmanxxxxx = snowman.nextInt(64);

         for (int snowmanxxxxxx = 0; snowmanxxxxx + snowmanxxxxxx < 64 && snowmanxxxxxx < snowmanxxxx; snowmanxxxxxx++) {
            this.aD[snowmanxxxxx + snowmanxxxxxx] = afi.cu.Q().a(afv.a, zd.e);
         }
      }

      int snowmanxxx = snowman.nextInt(4) + 2;

      for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx; snowmanxxxx++) {
         int snowmanxxxxx = snowman.nextInt(3) + 2;
         int snowmanxxxxxx = snowman.nextInt(64);

         for (int snowmanxxxxxxx = 0; snowmanxxxxxx + snowmanxxxxxxx < 64 && snowmanxxxxxxx < snowmanxxxxx; snowmanxxxxxxx++) {
            this.aD[snowmanxxxxxx + snowmanxxxxxxx] = afi.cu.Q().a(afv.a, zd.m);
         }
      }

      int snowmanxxxx = snowman.nextInt(4) + 2;

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx; snowmanxxxxx++) {
         int snowmanxxxxxx = snowman.nextInt(3) + 1;
         int snowmanxxxxxxx = snowman.nextInt(64);

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxx + snowmanxxxxxxxx < 64 && snowmanxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxx++) {
            this.aD[snowmanxxxxxxx + snowmanxxxxxxxx] = afi.cu.Q().a(afv.a, zd.o);
         }
      }

      int snowmanxxxxx = snowman.nextInt(3) + 3;
      int snowmanxxxxxx = 0;

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxxx; snowmanxxxxxxx++) {
         int snowmanxxxxxxxx = 1;
         snowmanxxxxxx += snowman.nextInt(16) + 4;

         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxx + snowmanxxxxxxxxx < 64 && snowmanxxxxxxxxx < snowmanxxxxxxxx; snowmanxxxxxxxxx++) {
            this.aD[snowmanxxxxxx + snowmanxxxxxxxxx] = afi.cu.Q().a(afv.a, zd.a);
            if (snowmanxxxxxx + snowmanxxxxxxxxx > 1 && snowman.nextBoolean()) {
               this.aD[snowmanxxxxxx + snowmanxxxxxxxxx - 1] = afi.cu.Q().a(afv.a, zd.i);
            }

            if (snowmanxxxxxx + snowmanxxxxxxxxx < 63 && snowman.nextBoolean()) {
               this.aD[snowmanxxxxxx + snowmanxxxxxxxxx + 1] = afi.cu.Q().a(afv.a, zd.i);
            }
         }
      }
   }

   private alz a(int var1, int var2, int var3) {
      int snowman = (int)Math.round(this.aH.a(snowman * 1.0 / 512.0, snowman * 1.0 / 512.0) * 2.0);
      return this.aD[(snowman + snowman + 64) % 64];
   }

   @Override
   protected ady d(int var1) {
      boolean snowman = this.az == ady.aa.az;
      aek snowmanx = new aek(snowman, snowman, this.aJ);
      if (!snowman) {
         snowmanx.a(g);
         snowmanx.a(this.ah + " M");
      } else {
         snowmanx.a(this.ah + " (Bryce)");
      }

      snowmanx.a(this.ai, true);
      return snowmanx;
   }
}
