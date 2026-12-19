public class bdq {
   public static class a extends beb {
      protected a(adm var1, double var2, double var4, double var6) {
         super(snowman, snowman, snowman, snowman);
         this.g = 4;
      }

      @Override
      public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         float snowman = 0.25F;
         float snowmanx = 0.5F;
         float snowmanxx = 0.125F;
         float snowmanxxx = 0.375F;
         float snowmanxxxx = 7.1F * ns.a((this.f + snowman - 1.0F) * 0.25F * (float) Math.PI);
         this.au = 0.6F - (this.f + snowman - 1.0F) * 0.25F * 0.5F;
         float snowmanxxxxx = (float)(this.p + (this.s - this.p) * snowman - aw);
         float snowmanxxxxxx = (float)(this.q + (this.t - this.q) * snowman - ax);
         float snowmanxxxxxxx = (float)(this.r + (this.u - this.r) * snowman - ay);
         int snowmanxxxxxxxx = this.b(snowman);
         int snowmanxxxxxxxxx = snowmanxxxxxxxx >> 16 & 65535;
         int snowmanxxxxxxxxxx = snowmanxxxxxxxx & 65535;
         snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx))
            .a(0.5, 0.375)
            .a(this.ar, this.as, this.at, this.au)
            .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
            .d();
         snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx))
            .a(0.5, 0.125)
            .a(this.ar, this.as, this.at, this.au)
            .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
            .d();
         snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx))
            .a(0.25, 0.125)
            .a(this.ar, this.as, this.at, this.au)
            .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
            .d();
         snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx))
            .a(0.25, 0.375)
            .a(this.ar, this.as, this.at, this.au)
            .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
            .d();
      }
   }

   public static class b extends beb {
      private int a = 160;
      private boolean az;
      private boolean aA;
      private final bec aB;
      private float aC;
      private float aD;
      private float aE;
      private boolean aF;

      public b(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, bec var14) {
         super(snowman, snowman, snowman, snowman);
         this.v = snowman;
         this.w = snowman;
         this.x = snowman;
         this.aB = snowman;
         this.h *= 0.75F;
         this.g = 48 + this.V.nextInt(12);
         this.T = false;
      }

      public void a(boolean var1) {
         this.az = snowman;
      }

      public void i(boolean var1) {
         this.aA = snowman;
      }

      public void a(int var1) {
         float snowman = ((snowman & 0xFF0000) >> 16) / 255.0F;
         float snowmanx = ((snowman & 0xFF00) >> 8) / 255.0F;
         float snowmanxx = ((snowman & 0xFF) >> 0) / 255.0F;
         float snowmanxxx = 1.0F;
         this.b(snowman * snowmanxxx, snowmanx * snowmanxxx, snowmanxx * snowmanxxx);
      }

      public void b(int var1) {
         this.aC = ((snowman & 0xFF0000) >> 16) / 255.0F;
         this.aD = ((snowman & 0xFF00) >> 8) / 255.0F;
         this.aE = ((snowman & 0xFF) >> 0) / 255.0F;
         this.aF = true;
      }

      @Override
      public aug S() {
         return null;
      }

      @Override
      public boolean ae() {
         return false;
      }

      @Override
      public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         if (!this.aA || this.f < this.g / 3 || (this.f + this.g) / 3 % 2 == 0) {
            super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         }
      }

      @Override
      public void t_() {
         this.p = this.s;
         this.q = this.t;
         this.r = this.u;
         if (this.f++ >= this.g) {
            this.J();
         }

         if (this.f > this.g / 2) {
            this.i(1.0F - ((float)this.f - this.g / 2) / this.g);
            if (this.aF) {
               this.ar = this.ar + (this.aC - this.ar) * 0.2F;
               this.as = this.as + (this.aD - this.as) * 0.2F;
               this.at = this.at + (this.aE - this.at) * 0.2F;
            }
         }

         this.k(this.a + (7 - this.f * 8 / this.g));
         this.w -= 0.004;
         this.d(this.v, this.w, this.x);
         this.v *= 0.91F;
         this.w *= 0.91F;
         this.x *= 0.91F;
         if (this.C) {
            this.v *= 0.7F;
            this.x *= 0.7F;
         }

         if (this.az && this.f < this.g / 2 && (this.f + this.g) % 2 == 0) {
            bdq.b snowman = new bdq.b(this.o, this.s, this.t, this.u, 0.0, 0.0, 0.0, this.aB);
            snowman.i(0.99F);
            snowman.b(this.ar, this.as, this.at);
            snowman.f = snowman.g / 2;
            if (this.aF) {
               snowman.aF = true;
               snowman.aC = this.aC;
               snowman.aD = this.aD;
               snowman.aE = this.aE;
            }

            snowman.aA = this.aA;
            this.aB.a(snowman);
         }
      }

      @Override
      public int b(float var1) {
         return 15728880;
      }

      @Override
      public float c(float var1) {
         return 1.0F;
      }
   }

   public static class c extends beb {
      private int az;
      private final bec aA;
      private du aB;
      boolean a;

      public c(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, bec var14, dn var15) {
         super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
         this.v = snowman;
         this.w = snowman;
         this.x = snowman;
         this.aA = snowman;
         this.g = 8;
         if (snowman != null) {
            this.aB = snowman.c("Explosions", 10);
            if (this.aB.c() == 0) {
               this.aB = null;
            } else {
               this.g = this.aB.c() * 2 - 1;

               for (int snowman = 0; snowman < this.aB.c(); snowman++) {
                  dn snowmanx = this.aB.b(snowman);
                  if (snowmanx.n("Flicker")) {
                     this.a = true;
                     this.g += 15;
                     break;
                  }
               }
            }
         }
      }

      @Override
      public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      }

      @Override
      public void t_() {
         if (this.az == 0 && this.aB != null) {
            boolean snowman = this.l();
            boolean snowmanx = false;
            if (this.aB.c() >= 3) {
               snowmanx = true;
            } else {
               for (int snowmanxx = 0; snowmanxx < this.aB.c(); snowmanxx++) {
                  dn snowmanxxx = this.aB.b(snowmanxx);
                  if (snowmanxxx.d("Type") == 1) {
                     snowmanx = true;
                     break;
                  }
               }
            }

            String snowmanxxx = "fireworks." + (snowmanx ? "largeBlast" : "blast") + (snowman ? "_far" : "");
            this.o.a(this.s, this.t, this.u, snowmanxxx, 20.0F, 0.95F + this.V.nextFloat() * 0.1F, true);
         }

         if (this.az % 2 == 0 && this.aB != null && this.az / 2 < this.aB.c()) {
            int snowman = this.az / 2;
            dn snowmanx = this.aB.b(snowman);
            int snowmanxxx = snowmanx.d("Type");
            boolean snowmanxxxx = snowmanx.n("Trail");
            boolean snowmanxxxxx = snowmanx.n("Flicker");
            int[] snowmanxxxxxx = snowmanx.l("Colors");
            int[] snowmanxxxxxxx = snowmanx.l("FadeColors");
            if (snowmanxxxxxx.length == 0) {
               snowmanxxxxxx = new int[]{ze.a[0]};
            }

            if (snowmanxxx == 1) {
               this.a(0.5, 4, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxx, snowmanxxxxx);
            } else if (snowmanxxx == 2) {
               this.a(
                  0.5,
                  new double[][]{
                     {0.0, 1.0},
                     {0.3455, 0.309},
                     {0.9511, 0.309},
                     {0.3795918367346939, -0.12653061224489795},
                     {0.6122448979591837, -0.8040816326530612},
                     {0.0, -0.35918367346938773}
                  },
                  snowmanxxxxxx,
                  snowmanxxxxxxx,
                  snowmanxxxx,
                  snowmanxxxxx,
                  false
               );
            } else if (snowmanxxx == 3) {
               this.a(
                  0.5,
                  new double[][]{
                     {0.0, 0.2},
                     {0.2, 0.2},
                     {0.2, 0.6},
                     {0.6, 0.6},
                     {0.6, 0.2},
                     {0.2, 0.2},
                     {0.2, 0.0},
                     {0.4, 0.0},
                     {0.4, -0.6},
                     {0.2, -0.6},
                     {0.2, -0.4},
                     {0.0, -0.4}
                  },
                  snowmanxxxxxx,
                  snowmanxxxxxxx,
                  snowmanxxxx,
                  snowmanxxxxx,
                  true
               );
            } else if (snowmanxxx == 4) {
               this.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxx, snowmanxxxxx);
            } else {
               this.a(0.25, 2, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxx, snowmanxxxxx);
            }

            int snowmanxxxxxxxx = snowmanxxxxxx[0];
            float snowmanxxxxxxxxx = ((snowmanxxxxxxxx & 0xFF0000) >> 16) / 255.0F;
            float snowmanxxxxxxxxxx = ((snowmanxxxxxxxx & 0xFF00) >> 8) / 255.0F;
            float snowmanxxxxxxxxxxx = ((snowmanxxxxxxxx & 0xFF) >> 0) / 255.0F;
            bdq.a snowmanxxxxxxxxxxxx = new bdq.a(this.o, this.s, this.t, this.u);
            snowmanxxxxxxxxxxxx.b(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
            this.aA.a(snowmanxxxxxxxxxxxx);
         }

         this.az++;
         if (this.az > this.g) {
            if (this.a) {
               boolean snowmanxxxxxxxx = this.l();
               String snowmanxxxxxxxxx = "fireworks." + (snowmanxxxxxxxx ? "twinkle_far" : "twinkle");
               this.o.a(this.s, this.t, this.u, snowmanxxxxxxxxx, 20.0F, 0.9F + this.V.nextFloat() * 0.15F, true);
            }

            this.J();
         }
      }

      private boolean l() {
         ave snowman = ave.A();
         return snowman == null || snowman.ac() == null || !(snowman.ac().e(this.s, this.t, this.u) < 256.0);
      }

      private void a(double var1, double var3, double var5, double var7, double var9, double var11, int[] var13, int[] var14, boolean var15, boolean var16) {
         bdq.b snowman = new bdq.b(this.o, snowman, snowman, snowman, snowman, snowman, snowman, this.aA);
         snowman.i(0.99F);
         snowman.a(snowman);
         snowman.i(snowman);
         int snowmanx = this.V.nextInt(snowman.length);
         snowman.a(snowman[snowmanx]);
         if (snowman != null && snowman.length > 0) {
            snowman.b(snowman[this.V.nextInt(snowman.length)]);
         }

         this.aA.a(snowman);
      }

      private void a(double var1, int var3, int[] var4, int[] var5, boolean var6, boolean var7) {
         double snowman = this.s;
         double snowmanx = this.t;
         double snowmanxx = this.u;

         for (int snowmanxxx = -snowman; snowmanxxx <= snowman; snowmanxxx++) {
            for (int snowmanxxxx = -snowman; snowmanxxxx <= snowman; snowmanxxxx++) {
               for (int snowmanxxxxx = -snowman; snowmanxxxxx <= snowman; snowmanxxxxx++) {
                  double snowmanxxxxxx = snowmanxxxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double snowmanxxxxxxx = snowmanxxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double snowmanxxxxxxxx = snowmanxxxxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double snowmanxxxxxxxxx = ns.a(snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx) / snowman + this.V.nextGaussian() * 0.05;
                  this.a(snowman, snowmanx, snowmanxx, snowmanxxxxxx / snowmanxxxxxxxxx, snowmanxxxxxxx / snowmanxxxxxxxxx, snowmanxxxxxxxx / snowmanxxxxxxxxx, snowman, snowman, snowman, snowman);
                  if (snowmanxxx != -snowman && snowmanxxx != snowman && snowmanxxxx != -snowman && snowmanxxxx != snowman) {
                     snowmanxxxxx += snowman * 2 - 1;
                  }
               }
            }
         }
      }

      private void a(double var1, double[][] var3, int[] var4, int[] var5, boolean var6, boolean var7, boolean var8) {
         double snowman = snowman[0][0];
         double snowmanx = snowman[0][1];
         this.a(this.s, this.t, this.u, snowman * snowman, snowmanx * snowman, 0.0, snowman, snowman, snowman, snowman);
         float snowmanxx = this.V.nextFloat() * (float) Math.PI;
         double snowmanxxx = snowman ? 0.034 : 0.34;

         for (int snowmanxxxx = 0; snowmanxxxx < 3; snowmanxxxx++) {
            double snowmanxxxxx = snowmanxx + snowmanxxxx * (float) Math.PI * snowmanxxx;
            double snowmanxxxxxx = snowman;
            double snowmanxxxxxxx = snowmanx;

            for (int snowmanxxxxxxxx = 1; snowmanxxxxxxxx < snowman.length; snowmanxxxxxxxx++) {
               double snowmanxxxxxxxxx = snowman[snowmanxxxxxxxx][0];
               double snowmanxxxxxxxxxx = snowman[snowmanxxxxxxxx][1];

               for (double snowmanxxxxxxxxxxx = 0.25; snowmanxxxxxxxxxxx <= 1.0; snowmanxxxxxxxxxxx += 0.25) {
                  double snowmanxxxxxxxxxxxx = (snowmanxxxxxx + (snowmanxxxxxxxxx - snowmanxxxxxx) * snowmanxxxxxxxxxxx) * snowman;
                  double snowmanxxxxxxxxxxxxx = (snowmanxxxxxxx + (snowmanxxxxxxxxxx - snowmanxxxxxxx) * snowmanxxxxxxxxxxx) * snowman;
                  double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * Math.sin(snowmanxxxxx);
                  snowmanxxxxxxxxxxxx *= Math.cos(snowmanxxxxx);

                  for (double snowmanxxxxxxxxxxxxxxx = -1.0; snowmanxxxxxxxxxxxxxxx <= 1.0; snowmanxxxxxxxxxxxxxxx += 2.0) {
                     this.a(this.s, this.t, this.u, snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx, snowman, snowman, snowman, snowman);
                  }
               }

               snowmanxxxxxx = snowmanxxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxxx;
            }
         }
      }

      private void a(int[] var1, int[] var2, boolean var3, boolean var4) {
         double snowman = this.V.nextGaussian() * 0.05;
         double snowmanx = this.V.nextGaussian() * 0.05;

         for (int snowmanxx = 0; snowmanxx < 70; snowmanxx++) {
            double snowmanxxx = this.v * 0.5 + this.V.nextGaussian() * 0.15 + snowman;
            double snowmanxxxx = this.x * 0.5 + this.V.nextGaussian() * 0.15 + snowmanx;
            double snowmanxxxxx = this.w * 0.5 + this.V.nextDouble() * 0.5;
            this.a(this.s, this.t, this.u, snowmanxxx, snowmanxxxxx, snowmanxxxx, snowman, snowman, snowman, snowman);
         }
      }

      @Override
      public int a() {
         return 0;
      }
   }

   public static class d implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         bdq.b snowman = new bdq.b(snowman, snowman, snowman, snowman, snowman, snowman, snowman, ave.A().j);
         snowman.i(0.99F);
         return snowman;
      }
   }
}
