public class bke extends bjm<vi> {
   public bke(biu var1) {
      super(snowman);
   }

   protected void a(vi var1, float var2, alz var3) {
      int snowman = snowman.l();
      if (snowman > -1 && snowman - snowman + 1.0F < 10.0F) {
         float snowmanx = 1.0F - (snowman - snowman + 1.0F) / 10.0F;
         snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
         snowmanx *= snowmanx;
         snowmanx *= snowmanx;
         float snowmanxx = 1.0F + snowmanx * 0.3F;
         bfl.a(snowmanxx, snowmanxx, snowmanxx);
      }

      super.a(snowman, snowman, snowman);
      if (snowman > -1 && snowman / 5 % 2 == 0) {
         bgd snowmanx = ave.A().ae();
         bfl.x();
         bfl.f();
         bfl.l();
         bfl.b(770, 772);
         bfl.c(1.0F, 1.0F, 1.0F, (1.0F - (snowman - snowman + 1.0F) / 100.0F) * 0.8F);
         bfl.E();
         snowmanx.a(afi.W.Q(), 1.0F);
         bfl.F();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.e();
         bfl.w();
      }
   }
}
