public class aru extends ase {
   public aru(long var1, ase var3) {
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
            int ☃xxxxxxxx = ☃xxxx[☃xxxxxxx + 1 + (☃xxxxxx + 1) * ☃xx];
            this.a(☃xxxxxxx + ☃, ☃xxxxxx + ☃);
            if (☃xxxxxxxx == 0) {
               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = 0;
            } else {
               int ☃xxxxxxxxx = this.a(6);
               byte var15;
               if (☃xxxxxxxxx == 0) {
                  var15 = 4;
               } else if (☃xxxxxxxxx <= 1) {
                  var15 = 3;
               } else {
                  var15 = 1;
               }

               ☃xxxxx[☃xxxxxxx + ☃xxxxxx * ☃] = var15;
            }
         }
      }

      return ☃xxxxx;
   }
}
