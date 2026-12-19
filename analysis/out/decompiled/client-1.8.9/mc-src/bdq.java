public class bdq {
   public static class a extends beb {
      protected a(adm var1, double var2, double var4, double var6) {
         super(☃, ☃, ☃, ☃);
         this.g = 4;
      }

      @Override
      public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         float ☃ = 0.25F;
         float ☃x = 0.5F;
         float ☃xx = 0.125F;
         float ☃xxx = 0.375F;
         float ☃xxxx = 7.1F * ns.a((this.f + ☃ - 1.0F) * 0.25F * (float) Math.PI);
         this.au = 0.6F - (this.f + ☃ - 1.0F) * 0.25F * 0.5F;
         float ☃xxxxx = (float)(this.p + (this.s - this.p) * ☃ - aw);
         float ☃xxxxxx = (float)(this.q + (this.t - this.q) * ☃ - ax);
         float ☃xxxxxxx = (float)(this.r + (this.u - this.r) * ☃ - ay);
         int ☃xxxxxxxx = this.b(☃);
         int ☃xxxxxxxxx = ☃xxxxxxxx >> 16 & 65535;
         int ☃xxxxxxxxxx = ☃xxxxxxxx & 65535;
         ☃.b((double)(☃xxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx))
            .a(0.5, 0.375)
            .a(this.ar, this.as, this.at, this.au)
            .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
            .d();
         ☃.b((double)(☃xxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx))
            .a(0.5, 0.125)
            .a(this.ar, this.as, this.at, this.au)
            .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
            .d();
         ☃.b((double)(☃xxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx))
            .a(0.25, 0.125)
            .a(this.ar, this.as, this.at, this.au)
            .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
            .d();
         ☃.b((double)(☃xxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx))
            .a(0.25, 0.375)
            .a(this.ar, this.as, this.at, this.au)
            .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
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
         super(☃, ☃, ☃, ☃);
         this.v = ☃;
         this.w = ☃;
         this.x = ☃;
         this.aB = ☃;
         this.h *= 0.75F;
         this.g = 48 + this.V.nextInt(12);
         this.T = false;
      }

      public void a(boolean var1) {
         this.az = ☃;
      }

      public void i(boolean var1) {
         this.aA = ☃;
      }

      public void a(int var1) {
         float ☃ = ((☃ & 0xFF0000) >> 16) / 255.0F;
         float ☃x = ((☃ & 0xFF00) >> 8) / 255.0F;
         float ☃xx = ((☃ & 0xFF) >> 0) / 255.0F;
         float ☃xxx = 1.0F;
         this.b(☃ * ☃xxx, ☃x * ☃xxx, ☃xx * ☃xxx);
      }

      public void b(int var1) {
         this.aC = ((☃ & 0xFF0000) >> 16) / 255.0F;
         this.aD = ((☃ & 0xFF00) >> 8) / 255.0F;
         this.aE = ((☃ & 0xFF) >> 0) / 255.0F;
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
            super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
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
            bdq.b ☃ = new bdq.b(this.o, this.s, this.t, this.u, 0.0, 0.0, 0.0, this.aB);
            ☃.i(0.99F);
            ☃.b(this.ar, this.as, this.at);
            ☃.f = ☃.g / 2;
            if (this.aF) {
               ☃.aF = true;
               ☃.aC = this.aC;
               ☃.aD = this.aD;
               ☃.aE = this.aE;
            }

            ☃.aA = this.aA;
            this.aB.a(☃);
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
         super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
         this.v = ☃;
         this.w = ☃;
         this.x = ☃;
         this.aA = ☃;
         this.g = 8;
         if (☃ != null) {
            this.aB = ☃.c("Explosions", 10);
            if (this.aB.c() == 0) {
               this.aB = null;
            } else {
               this.g = this.aB.c() * 2 - 1;

               for (int ☃ = 0; ☃ < this.aB.c(); ☃++) {
                  dn ☃x = this.aB.b(☃);
                  if (☃x.n("Flicker")) {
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
            boolean ☃ = this.l();
            boolean ☃x = false;
            if (this.aB.c() >= 3) {
               ☃x = true;
            } else {
               for (int ☃xx = 0; ☃xx < this.aB.c(); ☃xx++) {
                  dn ☃xxx = this.aB.b(☃xx);
                  if (☃xxx.d("Type") == 1) {
                     ☃x = true;
                     break;
                  }
               }
            }

            String ☃xxx = "fireworks." + (☃x ? "largeBlast" : "blast") + (☃ ? "_far" : "");
            this.o.a(this.s, this.t, this.u, ☃xxx, 20.0F, 0.95F + this.V.nextFloat() * 0.1F, true);
         }

         if (this.az % 2 == 0 && this.aB != null && this.az / 2 < this.aB.c()) {
            int ☃ = this.az / 2;
            dn ☃x = this.aB.b(☃);
            int ☃xxx = ☃x.d("Type");
            boolean ☃xxxx = ☃x.n("Trail");
            boolean ☃xxxxx = ☃x.n("Flicker");
            int[] ☃xxxxxx = ☃x.l("Colors");
            int[] ☃xxxxxxx = ☃x.l("FadeColors");
            if (☃xxxxxx.length == 0) {
               ☃xxxxxx = new int[]{ze.a[0]};
            }

            if (☃xxx == 1) {
               this.a(0.5, 4, ☃xxxxxx, ☃xxxxxxx, ☃xxxx, ☃xxxxx);
            } else if (☃xxx == 2) {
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
                  ☃xxxxxx,
                  ☃xxxxxxx,
                  ☃xxxx,
                  ☃xxxxx,
                  false
               );
            } else if (☃xxx == 3) {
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
                  ☃xxxxxx,
                  ☃xxxxxxx,
                  ☃xxxx,
                  ☃xxxxx,
                  true
               );
            } else if (☃xxx == 4) {
               this.a(☃xxxxxx, ☃xxxxxxx, ☃xxxx, ☃xxxxx);
            } else {
               this.a(0.25, 2, ☃xxxxxx, ☃xxxxxxx, ☃xxxx, ☃xxxxx);
            }

            int ☃xxxxxxxx = ☃xxxxxx[0];
            float ☃xxxxxxxxx = ((☃xxxxxxxx & 0xFF0000) >> 16) / 255.0F;
            float ☃xxxxxxxxxx = ((☃xxxxxxxx & 0xFF00) >> 8) / 255.0F;
            float ☃xxxxxxxxxxx = ((☃xxxxxxxx & 0xFF) >> 0) / 255.0F;
            bdq.a ☃xxxxxxxxxxxx = new bdq.a(this.o, this.s, this.t, this.u);
            ☃xxxxxxxxxxxx.b(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
            this.aA.a(☃xxxxxxxxxxxx);
         }

         this.az++;
         if (this.az > this.g) {
            if (this.a) {
               boolean ☃xxxxxxxx = this.l();
               String ☃xxxxxxxxx = "fireworks." + (☃xxxxxxxx ? "twinkle_far" : "twinkle");
               this.o.a(this.s, this.t, this.u, ☃xxxxxxxxx, 20.0F, 0.9F + this.V.nextFloat() * 0.15F, true);
            }

            this.J();
         }
      }

      private boolean l() {
         ave ☃ = ave.A();
         return ☃ == null || ☃.ac() == null || !(☃.ac().e(this.s, this.t, this.u) < 256.0);
      }

      private void a(double var1, double var3, double var5, double var7, double var9, double var11, int[] var13, int[] var14, boolean var15, boolean var16) {
         bdq.b ☃ = new bdq.b(this.o, ☃, ☃, ☃, ☃, ☃, ☃, this.aA);
         ☃.i(0.99F);
         ☃.a(☃);
         ☃.i(☃);
         int ☃x = this.V.nextInt(☃.length);
         ☃.a(☃[☃x]);
         if (☃ != null && ☃.length > 0) {
            ☃.b(☃[this.V.nextInt(☃.length)]);
         }

         this.aA.a(☃);
      }

      private void a(double var1, int var3, int[] var4, int[] var5, boolean var6, boolean var7) {
         double ☃ = this.s;
         double ☃x = this.t;
         double ☃xx = this.u;

         for (int ☃xxx = -☃; ☃xxx <= ☃; ☃xxx++) {
            for (int ☃xxxx = -☃; ☃xxxx <= ☃; ☃xxxx++) {
               for (int ☃xxxxx = -☃; ☃xxxxx <= ☃; ☃xxxxx++) {
                  double ☃xxxxxx = ☃xxxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double ☃xxxxxxx = ☃xxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double ☃xxxxxxxx = ☃xxxxx + (this.V.nextDouble() - this.V.nextDouble()) * 0.5;
                  double ☃xxxxxxxxx = ns.a(☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx + ☃xxxxxxxx * ☃xxxxxxxx) / ☃ + this.V.nextGaussian() * 0.05;
                  this.a(☃, ☃x, ☃xx, ☃xxxxxx / ☃xxxxxxxxx, ☃xxxxxxx / ☃xxxxxxxxx, ☃xxxxxxxx / ☃xxxxxxxxx, ☃, ☃, ☃, ☃);
                  if (☃xxx != -☃ && ☃xxx != ☃ && ☃xxxx != -☃ && ☃xxxx != ☃) {
                     ☃xxxxx += ☃ * 2 - 1;
                  }
               }
            }
         }
      }

      private void a(double var1, double[][] var3, int[] var4, int[] var5, boolean var6, boolean var7, boolean var8) {
         double ☃ = ☃[0][0];
         double ☃x = ☃[0][1];
         this.a(this.s, this.t, this.u, ☃ * ☃, ☃x * ☃, 0.0, ☃, ☃, ☃, ☃);
         float ☃xx = this.V.nextFloat() * (float) Math.PI;
         double ☃xxx = ☃ ? 0.034 : 0.34;

         for (int ☃xxxx = 0; ☃xxxx < 3; ☃xxxx++) {
            double ☃xxxxx = ☃xx + ☃xxxx * (float) Math.PI * ☃xxx;
            double ☃xxxxxx = ☃;
            double ☃xxxxxxx = ☃x;

            for (int ☃xxxxxxxx = 1; ☃xxxxxxxx < ☃.length; ☃xxxxxxxx++) {
               double ☃xxxxxxxxx = ☃[☃xxxxxxxx][0];
               double ☃xxxxxxxxxx = ☃[☃xxxxxxxx][1];

               for (double ☃xxxxxxxxxxx = 0.25; ☃xxxxxxxxxxx <= 1.0; ☃xxxxxxxxxxx += 0.25) {
                  double ☃xxxxxxxxxxxx = (☃xxxxxx + (☃xxxxxxxxx - ☃xxxxxx) * ☃xxxxxxxxxxx) * ☃;
                  double ☃xxxxxxxxxxxxx = (☃xxxxxxx + (☃xxxxxxxxxx - ☃xxxxxxx) * ☃xxxxxxxxxxx) * ☃;
                  double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * Math.sin(☃xxxxx);
                  ☃xxxxxxxxxxxx *= Math.cos(☃xxxxx);

                  for (double ☃xxxxxxxxxxxxxxx = -1.0; ☃xxxxxxxxxxxxxxx <= 1.0; ☃xxxxxxxxxxxxxxx += 2.0) {
                     this.a(this.s, this.t, this.u, ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx, ☃, ☃, ☃, ☃);
                  }
               }

               ☃xxxxxx = ☃xxxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxxx;
            }
         }
      }

      private void a(int[] var1, int[] var2, boolean var3, boolean var4) {
         double ☃ = this.V.nextGaussian() * 0.05;
         double ☃x = this.V.nextGaussian() * 0.05;

         for (int ☃xx = 0; ☃xx < 70; ☃xx++) {
            double ☃xxx = this.v * 0.5 + this.V.nextGaussian() * 0.15 + ☃;
            double ☃xxxx = this.x * 0.5 + this.V.nextGaussian() * 0.15 + ☃x;
            double ☃xxxxx = this.w * 0.5 + this.V.nextDouble() * 0.5;
            this.a(this.s, this.t, this.u, ☃xxx, ☃xxxxx, ☃xxxx, ☃, ☃, ☃, ☃);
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
         bdq.b ☃ = new bdq.b(☃, ☃, ☃, ☃, ☃, ☃, ☃, ave.A().j);
         ☃.i(0.99F);
         return ☃;
      }
   }
}
