public class bkw implements blb<vo> {
   private static final jy a = new jy("textures/entity/enderman/enderman_eyes.png");
   private final bis b;

   public bkw(bis var1) {
      this.b = snowman;
   }

   public void a(vo var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.b.a(a);
      bfl.l();
      bfl.c();
      bfl.b(1, 1);
      bfl.f();
      bfl.a(!snowman.ax());
      int snowman = 61680;
      int snowmanx = snowman % 65536;
      int snowmanxx = snowman / 65536;
      bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
      bfl.e();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b.b().a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.b.a(snowman, snowman);
      bfl.a(true);
      bfl.k();
      bfl.d();
   }

   @Override
   public boolean b() {
      return false;
   }
}
