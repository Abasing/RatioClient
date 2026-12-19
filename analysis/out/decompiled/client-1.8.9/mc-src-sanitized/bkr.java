public class bkr implements blb<vn> {
   private static final jy a = new jy("textures/entity/creeper/creeper_armor.png");
   private final bio b;
   private final bbc c = new bbc(2.0F);

   public bkr(bio var1) {
      this.b = snowman;
   }

   public void a(vn var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (snowman.n()) {
         boolean snowman = snowman.ax();
         bfl.a(!snowman);
         this.b.a(a);
         bfl.n(5890);
         bfl.D();
         float snowmanx = snowman.W + snowman;
         bfl.b(snowmanx * 0.01F, snowmanx * 0.01F, 0.0F);
         bfl.n(5888);
         bfl.l();
         float snowmanxx = 0.5F;
         bfl.c(snowmanxx, snowmanxx, snowmanxx, 1.0F);
         bfl.f();
         bfl.b(1, 1);
         this.c.a(this.b.b());
         this.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.k();
         bfl.a(snowman);
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
