public class asr extends ase {
   public asr(long var1, ase var3) {
      super(snowman);
      super.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int snowman = snowman >> 1;
      int snowmanx = snowman >> 1;
      int snowmanxx = (snowman >> 1) + 2;
      int snowmanxxx = (snowman >> 1) + 2;
      int[] snowmanxxxx = this.a.a(snowman, snowmanx, snowmanxx, snowmanxxx);
      int snowmanxxxxx = snowmanxx - 1 << 1;
      int snowmanxxxxxx = snowmanxxx - 1 << 1;
      int[] snowmanxxxxxxx = asc.a(snowmanxxxxx * snowmanxxxxxx);

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxx - 1; snowmanxxxxxxxx++) {
         int snowmanxxxxxxxxx = (snowmanxxxxxxxx << 1) * snowmanxxxxx;
         int snowmanxxxxxxxxxx = 0;
         int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxxx + 0 + (snowmanxxxxxxxx + 0) * snowmanxx];

         for (int snowmanxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxxx + 0 + (snowmanxxxxxxxx + 1) * snowmanxx]; snowmanxxxxxxxxxx < snowmanxx - 1; snowmanxxxxxxxxxx++) {
            this.a(snowmanxxxxxxxxxx + snowman << 1, snowmanxxxxxxxx + snowmanx << 1);
            int snowmanxxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxxx + 1 + (snowmanxxxxxxxx + 0) * snowmanxx];
            int snowmanxxxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxxx + 1 + (snowmanxxxxxxxx + 1) * snowmanxx];
            snowmanxxxxxxx[snowmanxxxxxxxxx] = snowmanxxxxxxxxxxx;
            snowmanxxxxxxx[snowmanxxxxxxxxx++ + snowmanxxxxx] = this.a(new int[]{snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx});
            snowmanxxxxxxx[snowmanxxxxxxxxx] = this.a(new int[]{snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx});
            snowmanxxxxxxx[snowmanxxxxxxxxx++ + snowmanxxxxx] = this.b(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
            snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxx;
            snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx;
         }
      }

      int[] snowmanxxxxxxxx = asc.a(snowman * snowman);

      for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowman; snowmanxxxxxxxxx++) {
         System.arraycopy(snowmanxxxxxxx, (snowmanxxxxxxxxx + (snowman & 1)) * snowmanxxxxx + (snowman & 1), snowmanxxxxxxxx, snowmanxxxxxxxxx * snowman, snowman);
      }

      return snowmanxxxxxxxx;
   }

   public static ase b(long var0, ase var2, int var3) {
      ase snowman = snowman;

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         snowman = new asr(snowman + snowmanx, snowman);
      }

      return snowman;
   }
}
