public class asq extends ase {
   public asq(long var1, ase var3) {
      super(snowman);
      super.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      snowman -= 2;
      snowman -= 2;
      int snowman = snowman >> 2;
      int snowmanx = snowman >> 2;
      int snowmanxx = (snowman >> 2) + 2;
      int snowmanxxx = (snowman >> 2) + 2;
      int[] snowmanxxxx = this.a.a(snowman, snowmanx, snowmanxx, snowmanxxx);
      int snowmanxxxxx = snowmanxx - 1 << 2;
      int snowmanxxxxxx = snowmanxxx - 1 << 2;
      int[] snowmanxxxxxxx = asc.a(snowmanxxxxx * snowmanxxxxxx);

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxx - 1; snowmanxxxxxxxx++) {
         int snowmanxxxxxxxxx = 0;
         int snowmanxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxx + 0 + (snowmanxxxxxxxx + 0) * snowmanxx];

         for (int snowmanxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxx + 0 + (snowmanxxxxxxxx + 1) * snowmanxx]; snowmanxxxxxxxxx < snowmanxx - 1; snowmanxxxxxxxxx++) {
            double snowmanxxxxxxxxxxxx = 3.6;
            this.a(snowmanxxxxxxxxx + snowman << 2, snowmanxxxxxxxx + snowmanx << 2);
            double snowmanxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6;
            double snowmanxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6;
            this.a(snowmanxxxxxxxxx + snowman + 1 << 2, snowmanxxxxxxxx + snowmanx << 2);
            double snowmanxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
            double snowmanxxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6;
            this.a(snowmanxxxxxxxxx + snowman << 2, snowmanxxxxxxxx + snowmanx + 1 << 2);
            double snowmanxxxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6;
            double snowmanxxxxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
            this.a(snowmanxxxxxxxxx + snowman + 1 << 2, snowmanxxxxxxxx + snowmanx + 1 << 2);
            double snowmanxxxxxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
            double snowmanxxxxxxxxxxxxxxxxxxxx = (this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
            int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxx + 1 + (snowmanxxxxxxxx + 0) * snowmanxx] & 0xFF;
            int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxx[snowmanxxxxxxxxx + 1 + (snowmanxxxxxxxx + 1) * snowmanxx] & 0xFF;

            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = ((snowmanxxxxxxxx << 2) + snowmanxxxxxxxxxxxxxxxxxxxxxxx) * snowmanxxxxx + (snowmanxxxxxxxxx << 2);

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx)
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxx);
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxx)
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxx);
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxx)
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxx);
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx)
                        * (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx)
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx) * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxx[snowmanxxxxxxxxxxxxxxxxxxxxxxxx++] = snowmanxxxxxxxxxx;
                  } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxx[snowmanxxxxxxxxxxxxxxxxxxxxxxxx++] = snowmanxxxxxxxxxxxxxxxxxxxxx;
                  } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx
                     && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxx[snowmanxxxxxxxxxxxxxxxxxxxxxxxx++] = snowmanxxxxxxxxxxx;
                  } else {
                     snowmanxxxxxxx[snowmanxxxxxxxxxxxxxxxxxxxxxxxx++] = snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  }
               }
            }

            snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx;
            snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx;
         }
      }

      int[] snowmanxxxxxxxx = asc.a(snowman * snowman);

      for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowman; snowmanxxxxxxxxx++) {
         System.arraycopy(snowmanxxxxxxx, (snowmanxxxxxxxxx + (snowman & 3)) * snowmanxxxxx + (snowman & 3), snowmanxxxxxxxx, snowmanxxxxxxxxx * snowman, snowman);
      }

      return snowmanxxxxxxxx;
   }
}
