public class asj extends ase {
   public asj(long var1, ase var3) {
      super(☃);
      super.a = ☃;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int ☃ = ☃ - 1;
      int ☃x = ☃ - 1;
      int ☃xx = ☃ + 2;
      int ☃xxx = ☃ + 2;
      int[] ☃xxxx = this.a.a(☃, ☃x, ☃xx, ☃xxx);
      int[] ☃xxxxx = asc.a(☃ * ☃);

      for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃; ☃xxxxxxx++) {
            int ☃xxxxxxxx = this.c(☃xxxx[☃xxxxxxx + 0 + (☃xxxxxx + 1) * ☃xx]);
            int ☃xxxxxxxxx = this.c(☃xxxx[☃xxxxxxx + 2 + (☃xxxxxx + 1) * ☃xx]);
            int ☃xxxxxxxxxx = this.c(☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 0) * ☃xx]);
            int ☃xxxxxxxxxxx = this.c(☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 2) * ☃xx]);
            int ☃xxxxxxxxxxxx = this.c(☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx]);
            if (☃xxxxxxxxxxxx == ☃xxxxxxxx && ☃xxxxxxxxxxxx == ☃xxxxxxxxxx && ☃xxxxxxxxxxxx == ☃xxxxxxxxx && ☃xxxxxxxxxxxx == ☃xxxxxxxxxxx) {
               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = -1;
            } else {
               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ady.w.az;
            }
         }
      }

      return ☃xxxxx;
   }

   private int c(int var1) {
      return ☃ >= 2 ? 2 + (☃ & 1) : ☃;
   }
}
