public class abr {
   private Object[][] a = new Object[][]{
      {afi.R, new zx(zy.k, 9)},
      {afi.S, new zx(zy.j, 9)},
      {afi.ah, new zx(zy.i, 9)},
      {afi.bT, new zx(zy.bO, 9)},
      {afi.y, new zx(zy.aW, 9, zd.l.b())},
      {afi.cn, new zx(zy.aC, 9)},
      {afi.cA, new zx(zy.h, 9, 0)},
      {afi.cx, new zx(zy.O, 9)},
      {afi.cE, new zx(zy.aM, 9)}
   };

   public void a(abt var1) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         afh snowmanx = (afh)this.a[snowman][0];
         zx snowmanxx = (zx)this.a[snowman][1];
         snowman.a(new zx(snowmanx), "###", "###", "###", '#', snowmanxx);
         snowman.a(snowmanxx, "#", '#', snowmanx);
      }

      snowman.a(new zx(zy.k), "###", "###", "###", '#', zy.bx);
      snowman.a(new zx(zy.bx, 9), "#", '#', zy.k);
   }
}
