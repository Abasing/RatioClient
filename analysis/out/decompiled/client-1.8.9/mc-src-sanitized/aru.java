public class aru extends ase {
   public aru(long var1, ase var3) {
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
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            this.a(snowmanxxxxxxx + snowman, snowmanxxxxxx + snowman);
            if (snowmanxxxxxxxx == 0) {
               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 0;
            } else {
               int snowmanxxxxxxxxx = this.a(6);
               byte var15;
               if (snowmanxxxxxxxxx == 0) {
                  var15 = 4;
               } else if (snowmanxxxxxxxxx <= 1) {
                  var15 = 3;
               } else {
                  var15 = 1;
               }

               snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = var15;
            }
         }
      }

      return snowmanxxxxx;
   }
}
