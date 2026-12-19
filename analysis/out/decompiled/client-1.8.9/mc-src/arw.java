public class arw extends ase {
   private ady[] c = new ady[]{ady.r, ady.r, ady.r, ady.Y, ady.Y, ady.q};
   private ady[] d = new ady[]{ady.t, ady.S, ady.s, ady.q, ady.Q, ady.v};
   private ady[] e = new ady[]{ady.t, ady.s, ady.u, ady.q};
   private ady[] f = new ady[]{ady.B, ady.B, ady.B, ady.T};
   private final ant g;

   public arw(long var1, ase var3, adr var4, String var5) {
      super(☃);
      this.a = ☃;
      if (☃ == adr.h) {
         this.c = new ady[]{ady.r, ady.t, ady.s, ady.v, ady.q, ady.u};
         this.g = null;
      } else if (☃ == adr.f) {
         this.g = ant.a.a(☃).b();
      } else {
         this.g = null;
      }
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] ☃ = this.a.a(☃, ☃, ☃, ☃);
      int[] ☃x = asc.a(☃ * ☃);

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
            this.a(☃xxx + ☃, ☃xx + ☃);
            int ☃xxxx = ☃[☃xxx + ☃xx * ☃];
            int ☃xxxxx = (☃xxxx & 3840) >> 8;
            ☃xxxx &= -3841;
            if (this.g != null && this.g.F >= 0) {
               ☃x[☃xxx + ☃xx * ☃] = this.g.F;
            } else if (b(☃xxxx)) {
               ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
            } else if (☃xxxx == ady.D.az) {
               ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
            } else if (☃xxxx == 1) {
               if (☃xxxxx > 0) {
                  if (this.a(3) == 0) {
                     ☃x[☃xxx + ☃xx * ☃] = ady.ac.az;
                  } else {
                     ☃x[☃xxx + ☃xx * ☃] = ady.ab.az;
                  }
               } else {
                  ☃x[☃xxx + ☃xx * ☃] = this.c[this.a(this.c.length)].az;
               }
            } else if (☃xxxx == 2) {
               if (☃xxxxx > 0) {
                  ☃x[☃xxx + ☃xx * ☃] = ady.K.az;
               } else {
                  ☃x[☃xxx + ☃xx * ☃] = this.d[this.a(this.d.length)].az;
               }
            } else if (☃xxxx == 3) {
               if (☃xxxxx > 0) {
                  ☃x[☃xxx + ☃xx * ☃] = ady.V.az;
               } else {
                  ☃x[☃xxx + ☃xx * ☃] = this.e[this.a(this.e.length)].az;
               }
            } else if (☃xxxx == 4) {
               ☃x[☃xxx + ☃xx * ☃] = this.f[this.a(this.f.length)].az;
            } else {
               ☃x[☃xxx + ☃xx * ☃] = ady.D.az;
            }
         }
      }

      return ☃x;
   }
}
