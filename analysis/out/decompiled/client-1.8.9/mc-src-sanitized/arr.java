public class arr extends ase {
   private final arr.a c;

   public arr(long var1, ase var3, arr.a var4) {
      super(snowman);
      this.a = snowman;
      this.c = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      switch (this.c) {
         case a:
         default:
            return this.c(snowman, snowman, snowman, snowman);
         case b:
            return this.d(snowman, snowman, snowman, snowman);
         case c:
            return this.e(snowman, snowman, snowman, snowman);
      }
   }

   private int[] c(int var1, int var2, int var3, int var4) {
      int snowman = snowman - 1;
      int snowmanx = snowman - 1;
      int snowmanxx = 1 + snowman + 1;
      int snowmanxxx = 1 + snowman + 1;
      int[] snowmanxxxx = this.a.a(snowman, snowmanx, snowmanxx, snowmanxxx);
      int[] snowmanxxxxx = asc.a(snowman * snowman);

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
            this.a(snowmanxxxxxxx + snowman, snowmanxxxxxx + snowman);
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            if (snowmanxxxxxxxx == 1) {
               int snowmanxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 - 1) * snowmanxx];
               int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + 1 + (snowmanxxxxxx + 1) * snowmanxx];
               int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 - 1 + (snowmanxxxxxx + 1) * snowmanxx];
               int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 + 1) * snowmanxx];
               boolean snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx == 3 || snowmanxxxxxxxxxx == 3 || snowmanxxxxxxxxxxx == 3 || snowmanxxxxxxxxxxxx == 3;
               boolean snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxx == 4 || snowmanxxxxxxxxxx == 4 || snowmanxxxxxxxxxxx == 4 || snowmanxxxxxxxxxxxx == 4;
               if (snowmanxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxx) {
                  snowmanxxxxxxxx = 2;
               }
            }

            snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxx;
         }
      }

      return snowmanxxxxx;
   }

   private int[] d(int var1, int var2, int var3, int var4) {
      int snowman = snowman - 1;
      int snowmanx = snowman - 1;
      int snowmanxx = 1 + snowman + 1;
      int snowmanxxx = 1 + snowman + 1;
      int[] snowmanxxxx = this.a.a(snowman, snowmanx, snowmanxx, snowmanxxx);
      int[] snowmanxxxxx = asc.a(snowman * snowman);

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
            int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1) * snowmanxx];
            if (snowmanxxxxxxxx == 4) {
               int snowmanxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 - 1) * snowmanxx];
               int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + 1 + (snowmanxxxxxx + 1) * snowmanxx];
               int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 - 1 + (snowmanxxxxxx + 1) * snowmanxx];
               int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxx + 1 + (snowmanxxxxxx + 1 + 1) * snowmanxx];
               boolean snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx == 2 || snowmanxxxxxxxxxx == 2 || snowmanxxxxxxxxxxx == 2 || snowmanxxxxxxxxxxxx == 2;
               boolean snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxx == 1 || snowmanxxxxxxxxxx == 1 || snowmanxxxxxxxxxxx == 1 || snowmanxxxxxxxxxxxx == 1;
               if (snowmanxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxx) {
                  snowmanxxxxxxxx = 3;
               }
            }

            snowmanxxxxx[snowmanxxxxxxx + snowmanxxxxxx * snowman] = snowmanxxxxxxxx;
         }
      }

      return snowmanxxxxx;
   }

   private int[] e(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman, snowman, snowman, snowman);
      int[] snowmanx = asc.a(snowman * snowman);

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            this.a(snowmanxxx + snowman, snowmanxx + snowman);
            int snowmanxxxx = snowman[snowmanxxx + snowmanxx * snowman];
            if (snowmanxxxx != 0 && this.a(13) == 0) {
               snowmanxxxx |= 1 + this.a(15) << 8 & 3840;
            }

            snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
         }
      }

      return snowmanx;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
