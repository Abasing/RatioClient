public class bby extends bbo {
   private bct[] a;
   private bct[] b;
   private float[] c = new float[7];
   private static final int[][] d = new int[][]{{3, 2, 2}, {4, 3, 2}, {6, 4, 3}, {3, 3, 3}, {2, 2, 3}, {2, 1, 2}, {1, 1, 2}};
   private static final int[][] e = new int[][]{{0, 0}, {0, 4}, {0, 9}, {0, 16}, {0, 22}, {11, 0}, {13, 4}};

   public bby() {
      this.a = new bct[7];
      float ☃ = -3.5F;

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         this.a[☃x] = new bct(this, e[☃x][0], e[☃x][1]);
         this.a[☃x].a(d[☃x][0] * -0.5F, 0.0F, d[☃x][2] * -0.5F, d[☃x][0], d[☃x][1], d[☃x][2]);
         this.a[☃x].a(0.0F, 24 - d[☃x][1], ☃);
         this.c[☃x] = ☃;
         if (☃x < this.a.length - 1) {
            ☃ += (d[☃x][2] + d[☃x + 1][2]) * 0.5F;
         }
      }

      this.b = new bct[3];
      this.b[0] = new bct(this, 20, 0);
      this.b[0].a(-5.0F, 0.0F, d[2][2] * -0.5F, 10, 8, d[2][2]);
      this.b[0].a(0.0F, 16.0F, this.c[2]);
      this.b[1] = new bct(this, 20, 11);
      this.b[1].a(-3.0F, 0.0F, d[4][2] * -0.5F, 6, 4, d[4][2]);
      this.b[1].a(0.0F, 20.0F, this.c[4]);
      this.b[2] = new bct(this, 20, 18);
      this.b[2].a(-3.0F, 0.0F, d[4][2] * -0.5F, 6, 5, d[1][2]);
      this.b[2].a(0.0F, 19.0F, this.c[1]);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);

      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃].a(☃);
      }

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃].a(☃);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃].g = ns.b(☃ * 0.9F + ☃ * 0.15F * (float) Math.PI) * (float) Math.PI * 0.05F * (1 + Math.abs(☃ - 2));
         this.a[☃].c = ns.a(☃ * 0.9F + ☃ * 0.15F * (float) Math.PI) * (float) Math.PI * 0.2F * Math.abs(☃ - 2);
      }

      this.b[0].g = this.a[2].g;
      this.b[1].g = this.a[4].g;
      this.b[1].c = this.a[4].c;
      this.b[2].g = this.a[1].g;
      this.b[2].c = this.a[1].c;
   }
}
