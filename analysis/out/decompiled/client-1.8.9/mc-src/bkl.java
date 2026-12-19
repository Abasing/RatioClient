public class bkl extends bjo<ua> {
   private static final jy a = new jy("textures/entity/wolf/wolf.png");
   private static final jy e = new jy("textures/entity/wolf/wolf_tame.png");
   private static final jy j = new jy("textures/entity/wolf/wolf_angry.png");

   public bkl(biu var1, bbo var2, float var3) {
      super(☃, ☃, ☃);
      this.a(new blk(this));
   }

   protected float a(ua var1, float var2) {
      return ☃.cu();
   }

   public void a(ua var1, double var2, double var4, double var6, float var8, float var9) {
      if (☃.ct()) {
         float ☃ = ☃.c(☃) * ☃.p(☃);
         bfl.c(☃, ☃, ☃);
      }

      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(ua var1) {
      if (☃.cl()) {
         return e;
      } else {
         return ☃.cv() ? j : a;
      }
   }
}
