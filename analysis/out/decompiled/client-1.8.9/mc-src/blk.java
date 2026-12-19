public class blk implements blb<ua> {
   private static final jy a = new jy("textures/entity/wolf/wolf_collar.png");
   private final bkl b;

   public blk(bkl var1) {
      this.b = ☃;
   }

   public void a(ua var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (☃.cl() && !☃.ax()) {
         this.b.a(a);
         zd ☃ = zd.b(☃.cw().a());
         float[] ☃x = tv.a(☃);
         bfl.c(☃x[0], ☃x[1], ☃x[2]);
         this.b.b().a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
