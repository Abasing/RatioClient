public class asi extends ase {
   public asi(long var1, ase var3) {
      super(snowman);
      this.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman, snowman, snowman, snowman);
      int[] snowmanx = asc.a(snowman * snowman);

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            this.a(snowmanxxx + snowman, snowmanxx + snowman);
            snowmanx[snowmanxxx + snowmanxx * snowman] = snowman[snowmanxxx + snowmanxx * snowman] > 0 ? this.a(299999) + 2 : 0;
         }
      }

      return snowmanx;
   }
}
