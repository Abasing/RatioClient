public class asm extends ase {
   public asm(long var1, ase var3) {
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
            int ☃xxxxxxxx = ☃xxxx[☃xxxxxxx + 0 + (☃xxxxxx + 1) * ☃xx];
            int ☃xxxxxxxxx = ☃xxxx[☃xxxxxxx + 2 + (☃xxxxxx + 1) * ☃xx];
            int ☃xxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 0) * ☃xx];
            int ☃xxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 2) * ☃xx];
            int ☃xxxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx];
            if (☃xxxxxxxx == ☃xxxxxxxxx && ☃xxxxxxxxxx == ☃xxxxxxxxxxx) {
               this.a(☃xxxxxxx + ☃, ☃xxxxxx + ☃);
               if (this.a(2) == 0) {
                  ☃xxxxxxxxxxxx = ☃xxxxxxxx;
               } else {
                  ☃xxxxxxxxxxxx = ☃xxxxxxxxxx;
               }
            } else {
               if (☃xxxxxxxx == ☃xxxxxxxxx) {
                  ☃xxxxxxxxxxxx = ☃xxxxxxxx;
               }

               if (☃xxxxxxxxxx == ☃xxxxxxxxxxx) {
                  ☃xxxxxxxxxxxx = ☃xxxxxxxxxx;
               }
            }

            ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ☃xxxxxxxxxxxx;
         }
      }

      return ☃xxxxx;
   }
}
