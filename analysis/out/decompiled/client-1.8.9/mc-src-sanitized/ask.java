public class ask extends ase {
   private ase c;
   private ase d;

   public ask(long var1, ase var3, ase var4) {
      super(snowman);
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   public void a(long var1) {
      this.c.a(snowman);
      this.d.a(snowman);
      super.a(snowman);
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.c.a(snowman, snowman, snowman, snowman);
      int[] snowmanx = this.d.a(snowman, snowman, snowman, snowman);
      int[] snowmanxx = asc.a(snowman * snowman);

      for (int snowmanxxx = 0; snowmanxxx < snowman * snowman; snowmanxxx++) {
         if (snowman[snowmanxxx] == ady.p.az || snowman[snowmanxxx] == ady.N.az) {
            snowmanxx[snowmanxxx] = snowman[snowmanxxx];
         } else if (snowmanx[snowmanxxx] == ady.w.az) {
            if (snowman[snowmanxxx] == ady.B.az) {
               snowmanxx[snowmanxxx] = ady.A.az;
            } else if (snowman[snowmanxxx] != ady.D.az && snowman[snowmanxxx] != ady.E.az) {
               snowmanxx[snowmanxxx] = snowmanx[snowmanxxx] & 0xFF;
            } else {
               snowmanxx[snowmanxxx] = ady.E.az;
            }
         } else {
            snowmanxx[snowmanxxx] = snowman[snowmanxxx];
         }
      }

      return snowmanxx;
   }
}
