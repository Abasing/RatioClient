public class blf implements blb<wc> {
   private static final jy a = new jy("textures/entity/spider_eyes.png");
   private final bka b;

   public blf(bka var1) {
      this.b = snowman;
   }

   public void a(wc var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.b.a(a);
      bfl.l();
      bfl.c();
      bfl.b(1, 1);
      if (snowman.ax()) {
         bfl.a(false);
      } else {
         bfl.a(true);
      }

      int snowman = 61680;
      int snowmanx = snowman % 65536;
      int snowmanxx = snowman / 65536;
      bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b.b().a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      snowman = snowman.b(snowman);
      snowmanx = snowman % 65536;
      snowmanxx = snowman / 65536;
      bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
      this.b.a(snowman, snowman);
      bfl.k();
      bfl.d();
   }

   @Override
   public boolean b() {
      return false;
   }
}
