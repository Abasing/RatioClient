public class bik extends biv<ux> {
   private static final jy e = new jy("textures/entity/boat.png");
   protected bbo a = new bax();

   public bik(biu var1) {
      super(snowman);
      this.c = 0.5F;
   }

   public void a(ux var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)snowman, (float)snowman + 0.25F, (float)snowman);
      bfl.b(180.0F - snowman, 0.0F, 1.0F, 0.0F);
      float snowman = snowman.l() - snowman;
      float snowmanx = snowman.j() - snowman;
      if (snowmanx < 0.0F) {
         snowmanx = 0.0F;
      }

      if (snowman > 0.0F) {
         bfl.b(ns.a(snowman) * snowman * snowmanx / 10.0F * snowman.m(), 1.0F, 0.0F, 0.0F);
      }

      float snowmanxx = 0.75F;
      bfl.a(snowmanxx, snowmanxx, snowmanxx);
      bfl.a(1.0F / snowmanxx, 1.0F / snowmanxx, 1.0F / snowmanxx);
      this.c(snowman);
      bfl.a(-1.0F, -1.0F, 1.0F);
      this.a.a(snowman, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(ux var1) {
      return e;
   }
}
