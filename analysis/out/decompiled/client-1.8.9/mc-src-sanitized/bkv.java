public class bkv implements blb<ug> {
   private static final jy a = new jy("textures/entity/enderdragon/dragon_eyes.png");
   private final bir b;

   public bkv(bir var1) {
      this.b = snowman;
   }

   public void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.b.a(a);
      bfl.l();
      bfl.c();
      bfl.b(1, 1);
      bfl.f();
      bfl.c(514);
      int snowman = 61680;
      int snowmanx = snowman % 65536;
      int snowmanxx = snowman / 65536;
      bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
      bfl.e();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b.b().a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.b.a(snowman, snowman);
      bfl.k();
      bfl.d();
      bfl.c(515);
   }

   @Override
   public boolean b() {
      return false;
   }
}
