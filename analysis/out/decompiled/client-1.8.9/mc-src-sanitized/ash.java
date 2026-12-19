public class ash extends ase {
   public ash(long var1, ase var3) {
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
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 - 1) * (snowman + 2)];
            int snowmanxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + 1 + (snowmanxxxxxx + 1) * (snowman + 2)];
            int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 - 1 + (snowmanxxxxxx + 1) * (snowman + 2)];
            int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 + 1) * (snowman + 2)];
            int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxx;
            this.a(snowmanxxxxxxx + snowman, snowmanxxxxxx + snowman);
            if (snowmanxxxxxxxxxxxx == 0 && snowmanxxxxxxxx == 0 && snowmanxxxxxxxxx == 0 && snowmanxxxxxxxxxx == 0 && snowmanxxxxxxxxxxx == 0 && this.a(2) == 0) {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 1;
            }
         }
      }

      return snowmanxxxxx;
   }
}
