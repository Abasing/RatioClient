public class asj extends ase {
   public asj(long var1, ase var3) {
      super(snowman);
      super.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int snowman = snowman - 1;
      int snowmanx = snowman - 1;
      int snowmanxx = snowman + 2;
      int snowmanxxx = snowman + 2;
      int[] snowmanxxxx = this.a.a(snowman, snowmanx, snowmanxx, snowmanxxx);
      int[] snowmanxxxxx = asc.a(snowman * snowman);

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
            int snowmanxxxxxxxx = this.c(snowmanxxxx[snowmanxxxxxxx + 0 + (snowmanxxxxxx + 1) * snowmanxx]);
            int snowmanxxxxxxxxx = this.c(snowmanxxxx[snowmanxxxxxxx + 2 + (snowmanxxxxxx + 1) * snowmanxx]);
            int snowmanxxxxxxxxxx = this.c(snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 0) * snowmanxx]);
            int snowmanxxxxxxxxxxx = this.c(snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 2) * snowmanxx]);
            int snowmanxxxxxxxxxxxx = this.c(snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx]);
            if (snowmanxxxxxxxxxxxx == snowmanxxxxxxxx && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxx && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxx && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxxx) {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = -1;
            } else {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = ady.w.az;
            }
         }
      }

      return snowmanxxxxx;
   }

   private int c(int var1) {
      return snowman >= 2 ? 2 + (snowman & 1) : snowman;
   }
}
