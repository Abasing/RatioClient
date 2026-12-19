public class bhg extends bhd<alf> {
   private static final jy c = new jy("textures/entity/chest/ender.png");
   private baz d = new baz();

   public void a(alf var1, double var2, double var4, double var6, float var8, int var9) {
      int snowman = 0;
      if (snowman.t()) {
         snowman = snowman.u();
      }

      if (snowman >= 0) {
         this.a(a[snowman]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 4.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         this.a(c);
      }

      bfl.E();
      bfl.B();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.b((float)snowman, (float)snowman + 1.0F, (float)snowman + 1.0F);
      bfl.a(1.0F, -1.0F, -1.0F);
      bfl.b(0.5F, 0.5F, 0.5F);
      int snowmanx = 0;
      if (snowman == 2) {
         snowmanx = 180;
      }

      if (snowman == 3) {
         snowmanx = 0;
      }

      if (snowman == 4) {
         snowmanx = 90;
      }

      if (snowman == 5) {
         snowmanx = -90;
      }

      bfl.b((float)snowmanx, 0.0F, 1.0F, 0.0F);
      bfl.b(-0.5F, -0.5F, -0.5F);
      float snowmanxx = snowman.f + (snowman.a - snowman.f) * snowman;
      snowmanxx = 1.0F - snowmanxx;
      snowmanxx = 1.0F - snowmanxx * snowmanxx * snowmanxx;
      this.d.a.f = -(snowmanxx * (float) Math.PI / 2.0F);
      this.d.a();
      bfl.C();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (snowman >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
