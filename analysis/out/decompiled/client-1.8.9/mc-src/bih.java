import org.lwjgl.opengl.GL11;

public class bih extends biv<wq> {
   private static final jy a = new jy("textures/entity/arrow.png");

   public bih(biu var1) {
      super(☃);
   }

   public void a(wq var1, double var2, double var4, double var6, float var8, float var9) {
      this.c(☃);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.E();
      bfl.b((float)☃, (float)☃, (float)☃);
      bfl.b(☃.A + (☃.y - ☃.A) * ☃ - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(☃.B + (☃.z - ☃.B) * ☃, 0.0F, 0.0F, 1.0F);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      int ☃xx = 0;
      float ☃xxx = 0.0F;
      float ☃xxxx = 0.5F;
      float ☃xxxxx = (0 + ☃xx * 10) / 32.0F;
      float ☃xxxxxx = (5 + ☃xx * 10) / 32.0F;
      float ☃xxxxxxx = 0.0F;
      float ☃xxxxxxxx = 0.15625F;
      float ☃xxxxxxxxx = (5 + ☃xx * 10) / 32.0F;
      float ☃xxxxxxxxxx = (10 + ☃xx * 10) / 32.0F;
      float ☃xxxxxxxxxxx = 0.05625F;
      bfl.B();
      float ☃xxxxxxxxxxxx = ☃.b - ☃;
      if (☃xxxxxxxxxxxx > 0.0F) {
         float ☃xxxxxxxxxxxxx = -ns.a(☃xxxxxxxxxxxx * 3.0F) * ☃xxxxxxxxxxxx;
         bfl.b(☃xxxxxxxxxxxxx, 0.0F, 0.0F, 1.0F);
      }

      bfl.b(45.0F, 1.0F, 0.0F, 0.0F);
      bfl.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxx);
      bfl.b(-4.0F, 0.0F, 0.0F);
      GL11.glNormal3f(☃xxxxxxxxxxx, 0.0F, 0.0F);
      ☃x.a(7, bms.g);
      ☃x.b(-7.0, -2.0, -2.0).a((double)☃xxxxxxx, (double)☃xxxxxxxxx).d();
      ☃x.b(-7.0, -2.0, 2.0).a((double)☃xxxxxxxx, (double)☃xxxxxxxxx).d();
      ☃x.b(-7.0, 2.0, 2.0).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃x.b(-7.0, 2.0, -2.0).a((double)☃xxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃.b();
      GL11.glNormal3f(-☃xxxxxxxxxxx, 0.0F, 0.0F);
      ☃x.a(7, bms.g);
      ☃x.b(-7.0, 2.0, -2.0).a((double)☃xxxxxxx, (double)☃xxxxxxxxx).d();
      ☃x.b(-7.0, 2.0, 2.0).a((double)☃xxxxxxxx, (double)☃xxxxxxxxx).d();
      ☃x.b(-7.0, -2.0, 2.0).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃x.b(-7.0, -2.0, -2.0).a((double)☃xxxxxxx, (double)☃xxxxxxxxxx).d();
      ☃.b();

      for (int ☃xxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxx++) {
         bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glNormal3f(0.0F, 0.0F, ☃xxxxxxxxxxx);
         ☃x.a(7, bms.g);
         ☃x.b(-8.0, -2.0, 0.0).a((double)☃xxx, (double)☃xxxxx).d();
         ☃x.b(8.0, -2.0, 0.0).a((double)☃xxxx, (double)☃xxxxx).d();
         ☃x.b(8.0, 2.0, 0.0).a((double)☃xxxx, (double)☃xxxxxx).d();
         ☃x.b(-8.0, 2.0, 0.0).a((double)☃xxx, (double)☃xxxxxx).d();
         ☃.b();
      }

      bfl.C();
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(wq var1) {
      return a;
   }
}
