public class bkf extends biv<vj> {
   public bkf(biu var1) {
      super(snowman);
      this.c = 0.5F;
   }

   public void a(vj var1, double var2, double var4, double var6, float var8, float var9) {
      bgd snowman = ave.A().ae();
      bfl.E();
      bfl.b((float)snowman, (float)snowman + 0.5F, (float)snowman);
      if (snowman.a - snowman + 1.0F < 10.0F) {
         float snowmanx = 1.0F - (snowman.a - snowman + 1.0F) / 10.0F;
         snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
         snowmanx *= snowmanx;
         snowmanx *= snowmanx;
         float snowmanxx = 1.0F + snowmanx * 0.3F;
         bfl.a(snowmanxx, snowmanxx, snowmanxx);
      }

      float snowmanx = (1.0F - (snowman.a - snowman + 1.0F) / 100.0F) * 0.8F;
      this.c(snowman);
      bfl.b(-0.5F, -0.5F, 0.5F);
      snowman.a(afi.W.Q(), snowman.c(snowman));
      bfl.b(0.0F, 0.0F, 1.0F);
      if (snowman.a / 5 % 2 == 0) {
         bfl.x();
         bfl.f();
         bfl.l();
         bfl.b(770, 772);
         bfl.c(1.0F, 1.0F, 1.0F, snowmanx);
         bfl.a(-3.0F, -3.0F);
         bfl.q();
         snowman.a(afi.W.Q(), 1.0F);
         bfl.a(0.0F, 0.0F);
         bfl.r();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.e();
         bfl.w();
      }

      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(vj var1) {
      return bmh.g;
   }
}
