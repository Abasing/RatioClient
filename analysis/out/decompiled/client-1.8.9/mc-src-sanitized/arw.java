public class arw extends ase {
   private ady[] c = new ady[]{ady.r, ady.r, ady.r, ady.Y, ady.Y, ady.q};
   private ady[] d = new ady[]{ady.t, ady.S, ady.s, ady.q, ady.Q, ady.v};
   private ady[] e = new ady[]{ady.t, ady.s, ady.u, ady.q};
   private ady[] f = new ady[]{ady.B, ady.B, ady.B, ady.T};
   private final ant g;

   public arw(long var1, ase var3, adr var4, String var5) {
      super(snowman);
      this.a = snowman;
      if (snowman == adr.h) {
         this.c = new ady[]{ady.r, ady.t, ady.s, ady.v, ady.q, ady.u};
         this.g = null;
      } else if (snowman == adr.f) {
         this.g = ant.a.a(snowman).b();
      } else {
         this.g = null;
      }
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman, snowman, snowman, snowman);
      int[] snowmanx = asc.a(snowman * snowman);

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            this.a(snowmanxxx + snowman, snowmanxx + snowman);
            int snowmanxxxx = snowman[snowmanxxx + snowmanxx * snowman];
            int snowmanxxxxx = (snowmanxxxx & 3840) >> 8;
            snowmanxxxx &= -3841;
            if (this.g != null && this.g.F >= 0) {
               snowmanx[snowmanxxx + snowmanxx * snowman] = this.g.F;
            } else if (b(snowmanxxxx)) {
               snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
            } else if (snowmanxxxx == ady.D.az) {
               snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
            } else if (snowmanxxxx == 1) {
               if (snowmanxxxxx > 0) {
                  if (this.a(3) == 0) {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = ady.ac.az;
                  } else {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = ady.ab.az;
                  }
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = this.c[this.a(this.c.length)].az;
               }
            } else if (snowmanxxxx == 2) {
               if (snowmanxxxxx > 0) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.K.az;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = this.d[this.a(this.d.length)].az;
               }
            } else if (snowmanxxxx == 3) {
               if (snowmanxxxxx > 0) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.V.az;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = this.e[this.a(this.e.length)].az;
               }
            } else if (snowmanxxxx == 4) {
               snowmanx[snowmanxxx + snowmanxx * snowman] = this.f[this.a(this.f.length)].az;
            } else {
               snowmanx[snowmanxxx + snowmanxx * snowman] = ady.D.az;
            }
         }
      }

      return snowmanx;
   }
}
