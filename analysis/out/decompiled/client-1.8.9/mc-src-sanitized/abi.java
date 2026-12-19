public class abi {
   private String[][] a = new String[][]{{"XXX", "X X"}, {"X X", "XXX", "XXX"}, {"XXX", "X X", "X X"}, {"X X", "X X"}};
   private zw[][] b = new zw[][]{
      {zy.aF, zy.j, zy.i, zy.k}, {zy.Q, zy.Y, zy.ac, zy.ag}, {zy.R, zy.Z, zy.ad, zy.ah}, {zy.S, zy.aa, zy.ae, zy.ai}, {zy.T, zy.ab, zy.af, zy.aj}
   };

   public void a(abt var1) {
      for (int snowman = 0; snowman < this.b[0].length; snowman++) {
         zw snowmanx = this.b[0][snowman];

         for (int snowmanxx = 0; snowmanxx < this.b.length - 1; snowmanxx++) {
            zw snowmanxxx = this.b[snowmanxx + 1][snowman];
            snowman.a(new zx(snowmanxxx), this.a[snowmanxx], 'X', snowmanx);
         }
      }
   }
}
