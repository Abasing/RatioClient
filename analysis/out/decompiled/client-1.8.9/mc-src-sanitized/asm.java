public class asm extends ase {
   public asm(long var1, ase var3) {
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
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 0 + (snowmanxxxxxx + 1) * snowmanxx];
            int snowmanxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 2 + (snowmanxxxxxx + 1) * snowmanxx];
            int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 0) * snowmanxx];
            int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 2) * snowmanxx];
            int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            if (snowmanxxxxxxxx == snowmanxxxxxxxxx && snowmanxxxxxxxxxx == snowmanxxxxxxxxxxx) {
               this.a(snowmanxxxxxxx + snowman, snowmanxxxxxx + snowman);
               if (this.a(2) == 0) {
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxx;
               } else {
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx;
               }
            } else {
               if (snowmanxxxxxxxx == snowmanxxxxxxxxx) {
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxx;
               }

               if (snowmanxxxxxxxxxx == snowmanxxxxxxxxxxx) {
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx;
               }
            }

            snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxx;
         }
      }

      return snowmanxxxxx;
   }
}
