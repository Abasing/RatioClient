public class bjj extends biv<up> {
   private static final jy a = new jy("textures/entity/lead_knot.png");
   private bbm e = new bbm();

   public bjj(biu var1) {
      super(snowman);
   }

   public void a(up var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.p();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      float snowman = 0.0625F;
      bfl.B();
      bfl.a(-1.0F, -1.0F, 1.0F);
      bfl.d();
      this.c(snowman);
      this.e.a(snowman, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, snowman);
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(up var1) {
      return a;
   }
}
