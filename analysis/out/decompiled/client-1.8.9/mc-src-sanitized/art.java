public class art extends ase {
   public art(long var1, ase var3) {
      super(snowman);
      this.a = snowman;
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
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 0 + (snowmanxxxxxx + 0) * snowmanxx];
            int snowmanxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 2 + (snowmanxxxxxx + 0) * snowmanxx];
            int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 0 + (snowmanxxxxxx + 2) * snowmanxx];
            int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 2 + (snowmanxxxxxx + 2) * snowmanxx];
            int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            this.a(snowmanxxxxxxx + snowman, snowmanxxxxxx + snowman);
            if (snowmanxxxxxxxxxxxx == 0 && snowmanxxxxxxxx == 0 && snowmanxxxxxxxxx == 0 && snowmanxxxxxxxxxx == 0 && snowmanxxxxxxxxxxx == 0 && this.a(100) == 0) {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = ady.D.az;
            } else {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxx;
            }
         }
      }

      return snowmanxxxxx;
   }
}
