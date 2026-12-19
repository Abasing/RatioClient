public class aby {
   private String[][] a = new String[][]{{"XXX", " # ", " # "}, {"X", "#", "#"}, {"XX", "X#", " #"}, {"XX", " #", " #"}};
   private Object[][] b = new Object[][]{
      {afi.f, afi.e, zy.j, zy.i, zy.k},
      {zy.o, zy.s, zy.b, zy.w, zy.D},
      {zy.n, zy.r, zy.a, zy.v, zy.C},
      {zy.p, zy.t, zy.c, zy.x, zy.E},
      {zy.I, zy.J, zy.K, zy.L, zy.M}
   };

   public void a(abt var1) {
      for (int ☃ = 0; ☃ < this.b[0].length; ☃++) {
         Object ☃x = this.b[0][☃];

         for (int ☃xx = 0; ☃xx < this.b.length - 1; ☃xx++) {
            zw ☃xxx = (zw)this.b[☃xx + 1][☃];
            ☃.a(new zx(☃xxx), this.a[☃xx], '#', zy.y, 'X', ☃x);
         }
      }

      ☃.a(new zx(zy.be), " #", "# ", '#', zy.j);
   }
}
