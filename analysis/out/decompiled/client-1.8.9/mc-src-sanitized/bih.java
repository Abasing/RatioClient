import org.lwjgl.opengl.GL11;

public class bih extends biv<wq> {
   private static final jy a = new jy("textures/entity/arrow.png");

   public bih(biu var1) {
      super(snowman);
   }

   public void a(wq var1, double var2, double var4, double var6, float var8, float var9) {
      this.c(snowman);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.E();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      bfl.b(snowman.A + (snowman.y - snowman.A) * snowman - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(snowman.B + (snowman.z - snowman.B) * snowman, 0.0F, 0.0F, 1.0F);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      int snowmanxx = 0;
      float snowmanxxx = 0.0F;
      float snowmanxxxx = 0.5F;
      float snowmanxxxxx = (0 + snowmanxx * 10) / 32.0F;
      float snowmanxxxxxx = (5 + snowmanxx * 10) / 32.0F;
      float snowmanxxxxxxx = 0.0F;
      float snowmanxxxxxxxx = 0.15625F;
      float snowmanxxxxxxxxx = (5 + snowmanxx * 10) / 32.0F;
      float snowmanxxxxxxxxxx = (10 + snowmanxx * 10) / 32.0F;
      float snowmanxxxxxxxxxxx = 0.05625F;
      bfl.B();
      float snowmanxxxxxxxxxxxx = snowman.b - snowman;
      if (snowmanxxxxxxxxxxxx > 0.0F) {
         float snowmanxxxxxxxxxxxxx = -ns.a(snowmanxxxxxxxxxxxx * 3.0F) * snowmanxxxxxxxxxxxx;
         bfl.b(snowmanxxxxxxxxxxxxx, 0.0F, 0.0F, 1.0F);
      }

      bfl.b(45.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxx);
      bfl.b(-4.0F, 0.0F, 0.0F);
      GL11.glNormal3f(snowmanxxxxxxxxxxx, 0.0F, 0.0F);
      snowmanx.a(7, bms.g);
      snowmanx.b(-7.0, -2.0, -2.0).a((double)snowmanxxxxxxx, (double)snowmanxxxxxxxxx).d();
      snowmanx.b(-7.0, -2.0, 2.0).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxx).d();
      snowmanx.b(-7.0, 2.0, 2.0).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowmanx.b(-7.0, 2.0, -2.0).a((double)snowmanxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowman.b();
      GL11.glNormal3f(-snowmanxxxxxxxxxxx, 0.0F, 0.0F);
      snowmanx.a(7, bms.g);
      snowmanx.b(-7.0, 2.0, -2.0).a((double)snowmanxxxxxxx, (double)snowmanxxxxxxxxx).d();
      snowmanx.b(-7.0, 2.0, 2.0).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxx).d();
      snowmanx.b(-7.0, -2.0, 2.0).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowmanx.b(-7.0, -2.0, -2.0).a((double)snowmanxxxxxxx, (double)snowmanxxxxxxxxxx).d();
      snowman.b();

      for (int snowmanxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxx++) {
         bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glNormal3f(0.0F, 0.0F, snowmanxxxxxxxxxxx);
         snowmanx.a(7, bms.g);
         snowmanx.b(-8.0, -2.0, 0.0).a((double)snowmanxxx, (double)snowmanxxxxx).d();
         snowmanx.b(8.0, -2.0, 0.0).a((double)snowmanxxxx, (double)snowmanxxxxx).d();
         snowmanx.b(8.0, 2.0, 0.0).a((double)snowmanxxxx, (double)snowmanxxxxxx).d();
         snowmanx.b(-8.0, 2.0, 0.0).a((double)snowmanxxx, (double)snowmanxxxxxx).d();
         snowman.b();
      }

      bfl.C();
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(wq var1) {
      return a;
   }
}
