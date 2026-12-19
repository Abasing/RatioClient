public class arq extends ase {
   public arq(long var1, ase var3) {
      super(☃);
      this.a = ☃;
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
            int ☃xxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 - 1) * (☃ + 2)];
            int ☃xxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + 1 + (☃xxxxxx + 1) * (☃ + 2)];
            int ☃xxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 - 1 + (☃xxxxxx + 1) * (☃ + 2)];
            int ☃xxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 + 1) * (☃ + 2)];
            int ☃xxxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx];
            int ☃xxxxxxxxxxxxx = 0;
            if (☃xxxxxxxx == 0) {
               ☃xxxxxxxxxxxxx++;
            }

            if (☃xxxxxxxxx == 0) {
               ☃xxxxxxxxxxxxx++;
            }

            if (☃xxxxxxxxxx == 0) {
               ☃xxxxxxxxxxxxx++;
            }

            if (☃xxxxxxxxxxx == 0) {
               ☃xxxxxxxxxxxxx++;
            }

            if (☃xxxxxxxxxxxx == 0 && ☃xxxxxxxxxxxxx > 3) {
               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ady.N.az;
            } else {
               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ☃xxxxxxxxxxxx;
            }
         }
      }

      return ☃xxxxx;
   }
}
