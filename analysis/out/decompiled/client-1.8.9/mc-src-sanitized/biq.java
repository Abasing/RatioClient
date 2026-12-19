public class biq extends biv<uf> {
   private static final jy a = new jy("textures/entity/endercrystal/endercrystal.png");
   private bbo e = new bcp(0.0F, true);

   public biq(biu var1) {
      super(snowman);
      this.c = 0.5F;
   }

   public void a(uf var1, double var2, double var4, double var6, float var8, float var9) {
      float snowman = snowman.a + snowman;
      bfl.E();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      this.a(a);
      float snowmanx = ns.a(snowman * 0.2F) / 2.0F + 0.5F;
      snowmanx = snowmanx * snowmanx + snowmanx;
      this.e.a(snowman, 0.0F, snowman * 3.0F, snowmanx * 0.2F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(uf var1) {
      return a;
   }
}
