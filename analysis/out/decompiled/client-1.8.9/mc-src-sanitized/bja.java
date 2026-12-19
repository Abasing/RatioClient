public class bja extends bjo<vr> {
   private static final jy a = new jy("textures/entity/ghast/ghast.png");
   private static final jy e = new jy("textures/entity/ghast/ghast_shooting.png");

   public bja(biu var1) {
      super(snowman, new bbf(), 0.5F);
   }

   protected jy a(vr var1) {
      return snowman.n() ? e : a;
   }

   protected void a(vr var1, float var2) {
      float snowman = 1.0F;
      float snowmanx = (8.0F + snowman) / 2.0F;
      float snowmanxx = (8.0F + 1.0F / snowman) / 2.0F;
      bfl.a(snowmanxx, snowmanx, snowmanxx);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
