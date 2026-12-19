public class ars extends ase {
   public ars(long var1, ase var3) {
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
            if (snowmanxxxxxxxxxxxx != 0 || snowmanxxxxxxxx == 0 && snowmanxxxxxxxxx == 0 && snowmanxxxxxxxxxx == 0 && snowmanxxxxxxxxxxx == 0) {
               if (snowmanxxxxxxxxxxxx > 0 && (snowmanxxxxxxxx == 0 || snowmanxxxxxxxxx == 0 || snowmanxxxxxxxxxx == 0 || snowmanxxxxxxxxxxx == 0)) {
                  if (this.a(5) == 0) {
                     if (snowmanxxxxxxxxxxxx == 4) {
                        snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 4;
                     } else {
                        snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 0;
                     }
                  } else {
                     snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxx;
                  }
               } else {
                  snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxx;
               }
            } else {
               int snowmanxxxxxxxxxxxxx = 1;
               int snowmanxxxxxxxxxxxxxx = 1;
               if (snowmanxxxxxxxx != 0 && this.a(snowmanxxxxxxxxxxxxx++) == 0) {
                  snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxx;
               }

               if (snowmanxxxxxxxxx != 0 && this.a(snowmanxxxxxxxxxxxxx++) == 0) {
                  snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxx;
               }

               if (snowmanxxxxxxxxxx != 0 && this.a(snowmanxxxxxxxxxxxxx++) == 0) {
                  snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
               }

               if (snowmanxxxxxxxxxxx != 0 && this.a(snowmanxxxxxxxxxxxxx++) == 0) {
                  snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
               }

               if (this.a(3) == 0) {
                  snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxxxxxxxx;
               } else if (snowmanxxxxxxxxxxxxxx == 4) {
                  snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 4;
               } else {
                  snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = 0;
               }
            }
         }
      }

      return snowmanxxxxx;
   }
}
