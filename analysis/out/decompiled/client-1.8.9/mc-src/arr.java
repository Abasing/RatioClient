public class arr extends ase {
   private final arr.a c;

   public arr(long var1, ase var3, arr.a var4) {
      super(☃);
      this.a = ☃;
      this.c = ☃;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      switch (this.c) {
         case a:
         default:
            return this.c(☃, ☃, ☃, ☃);
         case b:
            return this.d(☃, ☃, ☃, ☃);
         case c:
            return this.e(☃, ☃, ☃, ☃);
      }
   }

   private int[] c(int var1, int var2, int var3, int var4) {
      int ☃ = ☃ - 1;
      int ☃x = ☃ - 1;
      int ☃xx = 1 + ☃ + 1;
      int ☃xxx = 1 + ☃ + 1;
      int[] ☃xxxx = this.a.a(☃, ☃x, ☃xx, ☃xxx);
      int[] ☃xxxxx = asc.a(☃ * ☃);

      for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃; ☃xxxxxxx++) {
            this.a(☃xxxxxxx + ☃, ☃xxxxxx + ☃);
            int ☃xxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx];
            if (☃xxxxxxxx == 1) {
               int ☃xxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 - 1) * ☃xx];
               int ☃xxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + 1 + (☃xxxxxx + 1) * ☃xx];
               int ☃xxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 - 1 + (☃xxxxxx + 1) * ☃xx];
               int ☃xxxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 + 1) * ☃xx];
               boolean ☃xxxxxxxxxxxxx = ☃xxxxxxxxx == 3 || ☃xxxxxxxxxx == 3 || ☃xxxxxxxxxxx == 3 || ☃xxxxxxxxxxxx == 3;
               boolean ☃xxxxxxxxxxxxxx = ☃xxxxxxxxx == 4 || ☃xxxxxxxxxx == 4 || ☃xxxxxxxxxxx == 4 || ☃xxxxxxxxxxxx == 4;
               if (☃xxxxxxxxxxxxx || ☃xxxxxxxxxxxxxx) {
                  ☃xxxxxxxx = 2;
               }
            }

            ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ☃xxxxxxxx;
         }
      }

      return ☃xxxxx;
   }

   private int[] d(int var1, int var2, int var3, int var4) {
      int ☃ = ☃ - 1;
      int ☃x = ☃ - 1;
      int ☃xx = 1 + ☃ + 1;
      int ☃xxx = 1 + ☃ + 1;
      int[] ☃xxxx = this.a.a(☃, ☃x, ☃xx, ☃xxx);
      int[] ☃xxxxx = asc.a(☃ * ☃);

      for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃; ☃xxxxxxx++) {
            int ☃xxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx];
            if (☃xxxxxxxx == 4) {
               int ☃xxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 - 1) * ☃xx];
               int ☃xxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + 1 + (☃xxxxxx + 1) * ☃xx];
               int ☃xxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 - 1 + (☃xxxxxx + 1) * ☃xx];
               int ☃xxxxxxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1 + 1) * ☃xx];
               boolean ☃xxxxxxxxxxxxx = ☃xxxxxxxxx == 2 || ☃xxxxxxxxxx == 2 || ☃xxxxxxxxxxx == 2 || ☃xxxxxxxxxxxx == 2;
               boolean ☃xxxxxxxxxxxxxx = ☃xxxxxxxxx == 1 || ☃xxxxxxxxxx == 1 || ☃xxxxxxxxxxx == 1 || ☃xxxxxxxxxxxx == 1;
               if (☃xxxxxxxxxxxxxx || ☃xxxxxxxxxxxxx) {
                  ☃xxxxxxxx = 3;
               }
            }

            ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = ☃xxxxxxxx;
         }
      }

      return ☃xxxxx;
   }

   private int[] e(int var1, int var2, int var3, int var4) {
      int[] ☃ = this.a.a(☃, ☃, ☃, ☃);
      int[] ☃x = asc.a(☃ * ☃);

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
            this.a(☃xxx + ☃, ☃xx + ☃);
            int ☃xxxx = ☃[☃xxx + ☃xx * ☃];
            if (☃xxxx != 0 && this.a(13) == 0) {
               ☃xxxx |= 1 + this.a(15) << 8 & 3840;
            }

            ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
         }
      }

      return ☃x;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
