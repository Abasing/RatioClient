public class bbe extends bbo {
   private static final int[][] a = new int[][]{{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
   private static final int[][] b = new int[][]{{0, 0}, {0, 5}, {0, 14}, {0, 18}};
   private static final int c = a.length;
   private final bct[] d = new bct[c];

   public bbe() {
      float ☃ = -3.5F;

      for (int ☃x = 0; ☃x < this.d.length; ☃x++) {
         this.d[☃x] = new bct(this, b[☃x][0], b[☃x][1]);
         this.d[☃x].a(a[☃x][0] * -0.5F, 0.0F, a[☃x][2] * -0.5F, a[☃x][0], a[☃x][1], a[☃x][2]);
         this.d[☃x].a(0.0F, 24 - a[☃x][1], ☃);
         if (☃x < this.d.length - 1) {
            ☃ += (a[☃x][2] + a[☃x + 1][2]) * 0.5F;
         }
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);

      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         this.d[☃].a(☃);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         this.d[☃].g = ns.b(☃ * 0.9F + ☃ * 0.15F * (float) Math.PI) * (float) Math.PI * 0.01F * (1 + Math.abs(☃ - 2));
         this.d[☃].c = ns.a(☃ * 0.9F + ☃ * 0.15F * (float) Math.PI) * (float) Math.PI * 0.1F * Math.abs(☃ - 2);
      }
   }
}
