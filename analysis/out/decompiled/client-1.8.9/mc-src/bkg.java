public class bkg extends bjo<ty> {
   private static final jy a = new jy("textures/entity/iron_golem.png");

   public bkg(biu var1) {
      super(☃, new bch(), 0.5F);
      this.a(new blh(this));
   }

   protected jy a(ty var1) {
      return a;
   }

   protected void a(ty var1, float var2, float var3, float var4) {
      super.a(☃, ☃, ☃, ☃);
      if (!(☃.aB < 0.01)) {
         float ☃ = 13.0F;
         float ☃x = ☃.aC - ☃.aB * (1.0F - ☃) + 6.0F;
         float ☃xx = (Math.abs(☃x % ☃ - ☃ * 0.5F) - ☃ * 0.25F) / (☃ * 0.25F);
         bfl.b(6.5F * ☃xx, 0.0F, 0.0F, 1.0F);
      }
   }
}
