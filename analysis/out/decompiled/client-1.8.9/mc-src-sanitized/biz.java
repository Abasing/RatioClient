public class biz extends biv<ur> {
   private static final jy a = new jy("textures/particle/particles.png");

   public biz(biu var1) {
      super(snowman);
   }

   public void a(ur var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      bfl.B();
      bfl.a(0.5F, 0.5F, 0.5F);
      this.c(snowman);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      int snowmanxx = 1;
      int snowmanxxx = 2;
      float snowmanxxxx = 0.0625F;
      float snowmanxxxxx = 0.125F;
      float snowmanxxxxxx = 0.125F;
      float snowmanxxxxxxx = 0.1875F;
      float snowmanxxxxxxxx = 1.0F;
      float snowmanxxxxxxxxx = 0.5F;
      float snowmanxxxxxxxxxx = 0.5F;
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      snowmanx.a(7, bms.j);
      snowmanx.b(-0.5, -0.5, 0.0).a(0.0625, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(0.5, -0.5, 0.0).a(0.125, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(0.5, 0.5, 0.0).a(0.125, 0.125).c(0.0F, 1.0F, 0.0F).d();
      snowmanx.b(-0.5, 0.5, 0.0).a(0.0625, 0.125).c(0.0F, 1.0F, 0.0F).d();
      snowman.b();
      bfl.C();
      bfl.F();
      if (snowman.b != null) {
         float snowmanxxxxxxxxxxx = snowman.b.l(snowman);
         float snowmanxxxxxxxxxxxx = ns.a(ns.c(snowmanxxxxxxxxxxx) * (float) Math.PI);
         aui snowmanxxxxxxxxxxxxx = new aui(-0.36, 0.03, 0.35);
         snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.a(-(snowman.b.B + (snowman.b.z - snowman.b.B) * snowman) * (float) Math.PI / 180.0F);
         snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b(-(snowman.b.A + (snowman.b.y - snowman.b.A) * snowman) * (float) Math.PI / 180.0F);
         snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxx * 0.5F);
         snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.a(-snowmanxxxxxxxxxxxx * 0.7F);
         double snowmanxxxxxxxxxxxxxx = snowman.b.p + (snowman.b.s - snowman.b.p) * snowman + snowmanxxxxxxxxxxxxx.a;
         double snowmanxxxxxxxxxxxxxxx = snowman.b.q + (snowman.b.t - snowman.b.q) * snowman + snowmanxxxxxxxxxxxxx.b;
         double snowmanxxxxxxxxxxxxxxxx = snowman.b.r + (snowman.b.u - snowman.b.r) * snowman + snowmanxxxxxxxxxxxxx.c;
         double snowmanxxxxxxxxxxxxxxxxx = snowman.b.aS();
         if (this.b.g != null && this.b.g.aB > 0 || snowman.b != ave.A().h) {
            float snowmanxxxxxxxxxxxxxxxxxx = (snowman.b.aJ + (snowman.b.aI - snowman.b.aJ) * snowman) * (float) Math.PI / 180.0F;
            double snowmanxxxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxxxxxxxx = 0.35;
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.8;
            snowmanxxxxxxxxxxxxxx = snowman.b.p + (snowman.b.s - snowman.b.p) * snowman - snowmanxxxxxxxxxxxxxxxxxxxx * 0.35 - snowmanxxxxxxxxxxxxxxxxxxx * 0.8;
            snowmanxxxxxxxxxxxxxxx = snowman.b.q + snowmanxxxxxxxxxxxxxxxxx + (snowman.b.t - snowman.b.q) * snowman - 0.45;
            snowmanxxxxxxxxxxxxxxxx = snowman.b.r + (snowman.b.u - snowman.b.r) * snowman - snowmanxxxxxxxxxxxxxxxxxxx * 0.35 + snowmanxxxxxxxxxxxxxxxxxxxx * 0.8;
            snowmanxxxxxxxxxxxxxxxxx = snowman.b.av() ? -0.1875 : 0.0;
         }

         double snowmanxxxxxxxxxxxxxxxxxx = snowman.p + (snowman.s - snowman.p) * snowman;
         double snowmanxxxxxxxxxxxxxxxxxxx = snowman.q + (snowman.t - snowman.q) * snowman + 0.25;
         double snowmanxxxxxxxxxxxxxxxxxxxx = snowman.r + (snowman.u - snowman.r) * snowman;
         double snowmanxxxxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxx);
         double snowmanxxxxxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx);
         bfl.x();
         bfl.f();
         snowmanx.a(3, bms.f);
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 16;

         for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx <= 16; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx++) {
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx / 16.0F;
            snowmanx.b(
                  snowman + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  snowman + snowmanxxxxxxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5 + 0.25,
                  snowman + snowmanxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .b(0, 0, 0, 255)
               .d();
         }

         snowman.b();
         bfl.e();
         bfl.w();
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   protected jy a(ur var1) {
      return a;
   }
}
