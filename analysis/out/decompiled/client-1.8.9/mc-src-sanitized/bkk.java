public class bkk extends biv<xd> {
   private static final jy a = new jy("textures/entity/wither/wither_invulnerable.png");
   private static final jy e = new jy("textures/entity/wither/wither.png");
   private final bbz f = new bbz();

   public bkk(biu var1) {
      super(snowman);
   }

   private float a(float var1, float var2, float var3) {
      float snowman = snowman - snowman;

      while (snowman < -180.0F) {
         snowman += 360.0F;
      }

      while (snowman >= 180.0F) {
         snowman -= 360.0F;
      }

      return snowman + snowman * snowman;
   }

   public void a(xd var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.p();
      float snowman = this.a(snowman.A, snowman.y, snowman);
      float snowmanx = snowman.B + (snowman.z - snowman.B) * snowman;
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      float snowmanxx = 0.0625F;
      bfl.B();
      bfl.a(-1.0F, -1.0F, 1.0F);
      bfl.d();
      this.c(snowman);
      this.f.a(snowman, 0.0F, 0.0F, 0.0F, snowman, snowmanx, snowmanxx);
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(xd var1) {
      return snowman.l() ? a : e;
   }
}
