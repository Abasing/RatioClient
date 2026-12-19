public class blf implements blb<wc> {
   private static final jy a = new jy("textures/entity/spider_eyes.png");
   private final bka b;

   public blf(bka var1) {
      this.b = ☃;
   }

   public void a(wc var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.b.a(a);
      bfl.l();
      bfl.c();
      bfl.b(1, 1);
      if (☃.ax()) {
         bfl.a(false);
      } else {
         bfl.a(true);
      }

      int ☃ = 61680;
      int ☃x = ☃ % 65536;
      int ☃xx = ☃ / 65536;
      bqs.a(bqs.r, ☃x / 1.0F, ☃xx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.b.b().a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      ☃ = ☃.b(☃);
      ☃x = ☃ % 65536;
      ☃xx = ☃ / 65536;
      bqs.a(bqs.r, ☃x / 1.0F, ☃xx / 1.0F);
      this.b.a(☃, ☃);
      bfl.k();
      bfl.d();
   }

   @Override
   public boolean b() {
      return false;
   }
}
