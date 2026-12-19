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
      for (int snowman = 0; snowman < this.b[0].length; snowman++) {
         Object snowmanx = this.b[0][snowman];

         for (int snowmanxx = 0; snowmanxx < this.b.length - 1; snowmanxx++) {
            zw snowmanxxx = (zw)this.b[snowmanxx + 1][snowman];
            snowman.a(new zx(snowmanxxx), this.a[snowmanxx], '#', zy.y, 'X', snowmanx);
         }
      }

      snowman.a(new zx(zy.be), " #", "# ", '#', zy.j);
   }
}
