public class bkv implements blb<ug> {
   private static final jy a = new jy("textures/entity/enderdragon/dragon_eyes.png");
   private final bir b;

   public bkv(bir var1) {
      this.b = ☃;
   }

   public void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.b.a(a);
      bfl.l();
      bfl.c();
      bfl.b(1, 1);
      bfl.f();
      bfl.c(514);
      int ☃ = 61680;
      int ☃x = ☃ % 65536;
      int ☃xx = ☃ / 65536;
      bqs.a(bqs.r, ☃x / 1.0F, ☃xx / 1.0F);
      bfl.e();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b.b().a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.b.a(☃, ☃);
      bfl.k();
      bfl.d();
      bfl.c(515);
   }

   @Override
   public boolean b() {
      return false;
   }
}
