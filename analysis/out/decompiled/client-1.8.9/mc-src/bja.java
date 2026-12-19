public class bja extends bjo<vr> {
   private static final jy a = new jy("textures/entity/ghast/ghast.png");
   private static final jy e = new jy("textures/entity/ghast/ghast_shooting.png");

   public bja(biu var1) {
      super(☃, new bbf(), 0.5F);
   }

   protected jy a(vr var1) {
      return ☃.n() ? e : a;
   }

   protected void a(vr var1, float var2) {
      float ☃ = 1.0F;
      float ☃x = (8.0F + ☃) / 2.0F;
      float ☃xx = (8.0F + 1.0F / ☃) / 2.0F;
      bfl.a(☃xx, ☃x, ☃xx);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
