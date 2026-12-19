public class ask extends ase {
   private ase c;
   private ase d;

   public ask(long var1, ase var3, ase var4) {
      super(☃);
      this.c = ☃;
      this.d = ☃;
   }

   @Override
   public void a(long var1) {
      this.c.a(☃);
      this.d.a(☃);
      super.a(☃);
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] ☃ = this.c.a(☃, ☃, ☃, ☃);
      int[] ☃x = this.d.a(☃, ☃, ☃, ☃);
      int[] ☃xx = asc.a(☃ * ☃);

      for (int ☃xxx = 0; ☃xxx < ☃ * ☃; ☃xxx++) {
         if (☃[☃xxx] == ady.p.az || ☃[☃xxx] == ady.N.az) {
            ☃xx[☃xxx] = ☃[☃xxx];
         } else if (☃x[☃xxx] == ady.w.az) {
            if (☃[☃xxx] == ady.B.az) {
               ☃xx[☃xxx] = ady.A.az;
            } else if (☃[☃xxx] != ady.D.az && ☃[☃xxx] != ady.E.az) {
               ☃xx[☃xxx] = ☃x[☃xxx] & 0xFF;
            } else {
               ☃xx[☃xxx] = ady.E.az;
            }
         } else {
            ☃xx[☃xxx] = ☃[☃xxx];
         }
      }

      return ☃xx;
   }
}
