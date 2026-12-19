public class blj implements blb<uk> {
   private static final jy a = new jy("textures/entity/wither/wither_armor.png");
   private final bkj b;
   private final bcl c = new bcl(0.5F);

   public blj(bkj var1) {
      this.b = snowman;
   }

   public void a(uk var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (snowman.cm()) {
         bfl.a(!snowman.ax());
         this.b.a(a);
         bfl.n(5890);
         bfl.D();
         float snowman = snowman.W + snowman;
         float snowmanx = ns.b(snowman * 0.02F) * 3.0F;
         float snowmanxx = snowman * 0.01F;
         bfl.b(snowmanx, snowmanxx, 0.0F);
         bfl.n(5888);
         bfl.l();
         float snowmanxxx = 0.5F;
         bfl.c(snowmanxxx, snowmanxxx, snowmanxxx, 1.0F);
         bfl.f();
         bfl.b(1, 1);
         this.c.a(snowman, snowman, snowman, snowman);
         this.c.a(this.b.b());
         this.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.k();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
