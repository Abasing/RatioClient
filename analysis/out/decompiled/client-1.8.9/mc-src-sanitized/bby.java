public class bby extends bbo {
   private bct[] a;
   private bct[] b;
   private float[] c = new float[7];
   private static final int[][] d = new int[][]{{3, 2, 2}, {4, 3, 2}, {6, 4, 3}, {3, 3, 3}, {2, 2, 3}, {2, 1, 2}, {1, 1, 2}};
   private static final int[][] e = new int[][]{{0, 0}, {0, 4}, {0, 9}, {0, 16}, {0, 22}, {11, 0}, {13, 4}};

   public bby() {
      this.a = new bct[7];
      float snowman = -3.5F;

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         this.a[snowmanx] = new bct(this, e[snowmanx][0], e[snowmanx][1]);
         this.a[snowmanx].a(d[snowmanx][0] * -0.5F, 0.0F, d[snowmanx][2] * -0.5F, d[snowmanx][0], d[snowmanx][1], d[snowmanx][2]);
         this.a[snowmanx].a(0.0F, 24 - d[snowmanx][1], snowman);
         this.c[snowmanx] = snowman;
         if (snowmanx < this.a.length - 1) {
            snowman += (d[snowmanx][2] + d[snowmanx + 1][2]) * 0.5F;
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
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);

      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman].a(snowman);
      }

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman].a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman].g = ns.b(snowman * 0.9F + snowman * 0.15F * (float) Math.PI) * (float) Math.PI * 0.05F * (1 + Math.abs(snowman - 2));
         this.a[snowman].c = ns.a(snowman * 0.9F + snowman * 0.15F * (float) Math.PI) * (float) Math.PI * 0.2F * Math.abs(snowman - 2);
      }

      this.b[0].g = this.a[2].g;
      this.b[1].g = this.a[4].g;
      this.b[1].c = this.a[4].c;
      this.b[2].g = this.a[1].g;
      this.b[2].c = this.a[1].c;
   }
}
