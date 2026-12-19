public class blk implements blb<ua> {
   private static final jy a = new jy("textures/entity/wolf/wolf_collar.png");
   private final bkl b;

   public blk(bkl var1) {
      this.b = snowman;
   }

   public void a(ua var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (snowman.cl() && !snowman.ax()) {
         this.b.a(a);
         zd snowman = zd.b(snowman.cw().a());
         float[] snowmanx = tv.a(snowman);
         bfl.c(snowmanx[0], snowmanx[1], snowmanx[2]);
         this.b.b().a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
