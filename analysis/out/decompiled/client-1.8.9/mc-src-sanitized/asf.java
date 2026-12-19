public class asf extends ase {
   public asf(long var1, ase var3) {
      super(snowman);
      this.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman - 1, snowman - 1, snowman + 2, snowman + 2);
      int[] snowmanx = asc.a(snowman * snowman);

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            this.a(snowmanxxx + snowman, snowmanxx + snowman);
            int snowmanxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1) * (snowman + 2)];
            if (this.a(57) == 0) {
               if (snowmanxxxx == ady.q.az) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.q.az + 128;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               }
            } else {
               snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
            }
         }
      }

      return snowmanx;
   }
}
