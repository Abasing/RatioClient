public class asr extends ase {
   public asr(long var1, ase var3) {
      super(☃);
      super.a = ☃;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int ☃ = ☃ >> 1;
      int ☃x = ☃ >> 1;
      int ☃xx = (☃ >> 1) + 2;
      int ☃xxx = (☃ >> 1) + 2;
      int[] ☃xxxx = this.a.a(☃, ☃x, ☃xx, ☃xxx);
      int ☃xxxxx = ☃xx - 1 << 1;
      int ☃xxxxxx = ☃xxx - 1 << 1;
      int[] ☃xxxxxxx = asc.a(☃xxxxx * ☃xxxxxx);

      for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xxx - 1; ☃xxxxxxxx++) {
         int ☃xxxxxxxxx = (☃xxxxxxxx << 1) * ☃xxxxx;
         int ☃xxxxxxxxxx = 0;
         int ☃xxxxxxxxxxx = ☃xxxx[☃xxxxxxxxxx + 0 + (☃xxxxxxxx + 0) * ☃xx];

         for (int ☃xxxxxxxxxxxx = ☃xxxx[☃xxxxxxxxxx + 0 + (☃xxxxxxxx + 1) * ☃xx]; ☃xxxxxxxxxx < ☃xx - 1; ☃xxxxxxxxxx++) {
            this.a(☃xxxxxxxxxx + ☃ << 1, ☃xxxxxxxx + ☃x << 1);
            int ☃xxxxxxxxxxxxx = ☃xxxx[☃xxxxxxxxxx + 1 + (☃xxxxxxxx + 0) * ☃xx];
            int ☃xxxxxxxxxxxxxx = ☃xxxx[☃xxxxxxxxxx + 1 + (☃xxxxxxxx + 1) * ☃xx];
            ☃xxxxxxx[☃xxxxxxxxx] = ☃xxxxxxxxxxx;
            ☃xxxxxxx[☃xxxxxxxxx++ + ☃xxxxx] = this.a(new int[]{☃xxxxxxxxxxx, ☃xxxxxxxxxxxx});
            ☃xxxxxxx[☃xxxxxxxxx] = this.a(new int[]{☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx});
            ☃xxxxxxx[☃xxxxxxxxx++ + ☃xxxxx] = this.b(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
            ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxx;
            ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxxxx;
         }
      }

      int[] ☃xxxxxxxx = asc.a(☃ * ☃);

      for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃; ☃xxxxxxxxx++) {
         System.arraycopy(☃xxxxxxx, (☃xxxxxxxxx + (☃ & 1)) * ☃xxxxx + (☃ & 1), ☃xxxxxxxx, ☃xxxxxxxxx * ☃, ☃);
      }

      return ☃xxxxxxxx;
   }

   public static ase b(long var0, ase var2, int var3) {
      ase ☃ = ☃;

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         ☃ = new asr(☃ + ☃x, ☃);
      }

      return ☃;
   }
}
