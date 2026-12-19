public class bjm<T extends va> extends biv<T> {
   private static final jy e = new jy("textures/entity/minecart.png");
   protected bbo a = new bbn();

   public bjm(biu var1) {
      super(snowman);
      this.c = 0.5F;
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      this.c(snowman);
      long snowman = snowman.F() * 493286711L;
      snowman = snowman * snowman * 4392167121L + snowman * 98761L;
      float snowmanx = (((float)(snowman >> 16 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float snowmanxx = (((float)(snowman >> 20 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float snowmanxxx = (((float)(snowman >> 24 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      bfl.b(snowmanx, snowmanxx, snowmanxxx);
      double snowmanxxxx = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanxxxxx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxxxxxx = snowman.R + (snowman.u - snowman.R) * snowman;
      double snowmanxxxxxxx = 0.3F;
      aui snowmanxxxxxxxx = snowman.k(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
      float snowmanxxxxxxxxx = snowman.B + (snowman.z - snowman.B) * snowman;
      if (snowmanxxxxxxxx != null) {
         aui snowmanxxxxxxxxxx = snowman.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
         aui snowmanxxxxxxxxxxx = snowman.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, -snowmanxxxxxxx);
         if (snowmanxxxxxxxxxx == null) {
            snowmanxxxxxxxxxx = snowmanxxxxxxxx;
         }

         if (snowmanxxxxxxxxxxx == null) {
            snowmanxxxxxxxxxxx = snowmanxxxxxxxx;
         }

         snowman += snowmanxxxxxxxx.a - snowmanxxxx;
         snowman += (snowmanxxxxxxxxxx.b + snowmanxxxxxxxxxxx.b) / 2.0 - snowmanxxxxx;
         snowman += snowmanxxxxxxxx.c - snowmanxxxxxx;
         aui snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(-snowmanxxxxxxxxxx.a, -snowmanxxxxxxxxxx.b, -snowmanxxxxxxxxxx.c);
         if (snowmanxxxxxxxxxxxx.b() != 0.0) {
            snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.a();
            snowman = (float)(Math.atan2(snowmanxxxxxxxxxxxx.c, snowmanxxxxxxxxxxxx.a) * 180.0 / Math.PI);
            snowmanxxxxxxxxx = (float)(Math.atan(snowmanxxxxxxxxxxxx.b) * 73.0);
         }
      }

      bfl.b((float)snowman, (float)snowman + 0.375F, (float)snowman);
      bfl.b(180.0F - snowman, 0.0F, 1.0F, 0.0F);
      bfl.b(-snowmanxxxxxxxxx, 0.0F, 0.0F, 1.0F);
      float snowmanxxxxxxxxxxxx = snowman.q() - snowman;
      float snowmanxxxxxxxxxxxxx = snowman.p() - snowman;
      if (snowmanxxxxxxxxxxxxx < 0.0F) {
         snowmanxxxxxxxxxxxxx = 0.0F;
      }

      if (snowmanxxxxxxxxxxxx > 0.0F) {
         bfl.b(ns.a(snowmanxxxxxxxxxxxx) * snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx / 10.0F * snowman.r(), 1.0F, 0.0F, 0.0F);
      }

      int snowmanxxxxxxxxxxxxxx = snowman.v();
      alz snowmanxxxxxxxxxxxxxxx = snowman.t();
      if (snowmanxxxxxxxxxxxxxxx.c().b() != -1) {
         bfl.E();
         this.a(bmh.g);
         float snowmanxxxxxxxxxxxxxxxx = 0.75F;
         bfl.a(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
         bfl.b(-0.5F, (snowmanxxxxxxxxxxxxxx - 8) / 16.0F, 0.5F);
         this.a(snowman, snowman, snowmanxxxxxxxxxxxxxxx);
         bfl.F();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.c(snowman);
      }

      bfl.a(-1.0F, -1.0F, 1.0F);
      this.a.a(snowman, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(T var1) {
      return e;
   }

   protected void a(T var1, float var2, alz var3) {
      bfl.E();
      ave.A().ae().a(snowman, snowman.c(snowman));
      bfl.F();
   }
}
