public class bkp implements blb<bet> {
   private final bln a;

   public bkp(bln var1) {
      this.a = snowman;
   }

   public void a(bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (snowman.a() && !snowman.ax() && snowman.a(wo.a) && snowman.k() != null) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.a(snowman.k());
         bfl.E();
         bfl.b(0.0F, 0.0F, 0.125F);
         double snowman = snowman.bq + (snowman.bt - snowman.bq) * snowman - (snowman.p + (snowman.s - snowman.p) * snowman);
         double snowmanx = snowman.br + (snowman.bu - snowman.br) * snowman - (snowman.q + (snowman.t - snowman.q) * snowman);
         double snowmanxx = snowman.bs + (snowman.bv - snowman.bs) * snowman - (snowman.r + (snowman.u - snowman.r) * snowman);
         float snowmanxxx = snowman.aJ + (snowman.aI - snowman.aJ) * snowman;
         double snowmanxxxx = ns.a(snowmanxxx * (float) Math.PI / 180.0F);
         double snowmanxxxxx = -ns.b(snowmanxxx * (float) Math.PI / 180.0F);
         float snowmanxxxxxx = (float)snowmanx * 10.0F;
         snowmanxxxxxx = ns.a(snowmanxxxxxx, -6.0F, 32.0F);
         float snowmanxxxxxxx = (float)(snowman * snowmanxxxx + snowmanxx * snowmanxxxxx) * 100.0F;
         float snowmanxxxxxxxx = (float)(snowman * snowmanxxxxx - snowmanxx * snowmanxxxx) * 100.0F;
         if (snowmanxxxxxxx < 0.0F) {
            snowmanxxxxxxx = 0.0F;
         }

         float snowmanxxxxxxxxx = snowman.bn + (snowman.bo - snowman.bn) * snowman;
         snowmanxxxxxx += ns.a((snowman.L + (snowman.M - snowman.L) * snowman) * 6.0F) * 32.0F * snowmanxxxxxxxxx;
         if (snowman.av()) {
            snowmanxxxxxx += 25.0F;
         }

         bfl.b(6.0F + snowmanxxxxxxx / 2.0F + snowmanxxxxxx, 1.0F, 0.0F, 0.0F);
         bfl.b(snowmanxxxxxxxx / 2.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(-snowmanxxxxxxxx / 2.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
         this.a.g().c(0.0625F);
         bfl.F();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
