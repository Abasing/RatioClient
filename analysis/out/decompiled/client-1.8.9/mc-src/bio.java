public class bio extends bjo<vn> {
   private static final jy a = new jy("textures/entity/creeper/creeper.png");

   public bio(biu var1) {
      super(☃, new bbc(), 0.5F);
      this.a(new bkr(this));
   }

   protected void a(vn var1, float var2) {
      float ☃ = ☃.a(☃);
      float ☃x = 1.0F + ns.a(☃ * 100.0F) * ☃ * 0.01F;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      ☃ *= ☃;
      ☃ *= ☃;
      float ☃xx = (1.0F + ☃ * 0.4F) * ☃x;
      float ☃xxx = (1.0F + ☃ * 0.1F) / ☃x;
      bfl.a(☃xx, ☃xxx, ☃xx);
   }

   protected int a(vn var1, float var2, float var3) {
      float ☃ = ☃.a(☃);
      if ((int)(☃ * 10.0F) % 2 == 0) {
         return 0;
      } else {
         int ☃x = (int)(☃ * 0.2F * 255.0F);
         ☃x = ns.a(☃x, 0, 255);
         return ☃x << 24 | 16777215;
      }
   }

   protected jy a(vn var1) {
      return a;
   }
}
