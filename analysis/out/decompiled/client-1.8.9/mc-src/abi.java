public class abi {
   private String[][] a = new String[][]{{"XXX", "X X"}, {"X X", "XXX", "XXX"}, {"XXX", "X X", "X X"}, {"X X", "X X"}};
   private zw[][] b = new zw[][]{
      {zy.aF, zy.j, zy.i, zy.k}, {zy.Q, zy.Y, zy.ac, zy.ag}, {zy.R, zy.Z, zy.ad, zy.ah}, {zy.S, zy.aa, zy.ae, zy.ai}, {zy.T, zy.ab, zy.af, zy.aj}
   };

   public void a(abt var1) {
      for (int ☃ = 0; ☃ < this.b[0].length; ☃++) {
         zw ☃x = this.b[0][☃];

         for (int ☃xx = 0; ☃xx < this.b.length - 1; ☃xx++) {
            zw ☃xxx = this.b[☃xx + 1][☃];
            ☃.a(new zx(☃xxx), this.a[☃xx], 'X', ☃x);
         }
      }
   }
}
