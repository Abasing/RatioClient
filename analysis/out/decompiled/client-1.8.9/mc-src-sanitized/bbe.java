public class bbe extends bbo {
   private static final int[][] a = new int[][]{{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
   private static final int[][] b = new int[][]{{0, 0}, {0, 5}, {0, 14}, {0, 18}};
   private static final int c = a.length;
   private final bct[] d = new bct[c];

   public bbe() {
      float snowman = -3.5F;

      for (int snowmanx = 0; snowmanx < this.d.length; snowmanx++) {
         this.d[snowmanx] = new bct(this, b[snowmanx][0], b[snowmanx][1]);
         this.d[snowmanx].a(a[snowmanx][0] * -0.5F, 0.0F, a[snowmanx][2] * -0.5F, a[snowmanx][0], a[snowmanx][1], a[snowmanx][2]);
         this.d[snowmanx].a(0.0F, 24 - a[snowmanx][1], snowman);
         if (snowmanx < this.d.length - 1) {
            snowman += (a[snowmanx][2] + a[snowmanx + 1][2]) * 0.5F;
         }
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);

      for (int snowman = 0; snowman < this.d.length; snowman++) {
         this.d[snowman].a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int snowman = 0; snowman < this.d.length; snowman++) {
         this.d[snowman].g = ns.b(snowman * 0.9F + snowman * 0.15F * (float) Math.PI) * (float) Math.PI * 0.01F * (1 + Math.abs(snowman - 2));
         this.d[snowman].c = ns.a(snowman * 0.9F + snowman * 0.15F * (float) Math.PI) * (float) Math.PI * 0.1F * Math.abs(snowman - 2);
      }
   }
}
