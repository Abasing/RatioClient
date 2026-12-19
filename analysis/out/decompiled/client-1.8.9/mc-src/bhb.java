import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhb extends bhd<akv> {
   private static final jy c = new jy("textures/entity/beacon_beam.png");

   public void a(akv var1, double var2, double var4, double var6, float var8, int var9) {
      float ☃ = ☃.o();
      bfl.a(516, 0.1F);
      if (☃ > 0.0F) {
         bfx ☃x = bfx.a();
         bfd ☃xx = ☃x.c();
         bfl.n();
         List<akv.a> ☃xxx = ☃.n();
         int ☃xxxx = 0;

         for (int ☃xxxxx = 0; ☃xxxxx < ☃xxx.size(); ☃xxxxx++) {
            akv.a ☃xxxxxx = ☃xxx.get(☃xxxxx);
            int ☃xxxxxxx = ☃xxxx + ☃xxxxxx.c();
            this.a(c);
            GL11.glTexParameterf(3553, 10242, 10497.0F);
            GL11.glTexParameterf(3553, 10243, 10497.0F);
            bfl.f();
            bfl.p();
            bfl.k();
            bfl.a(true);
            bfl.a(770, 1, 1, 0);
            double ☃xxxxxxxx = (double)☃.z().K() + ☃;
            double ☃xxxxxxxxx = ns.h(-☃xxxxxxxx * 0.2 - ns.c(-☃xxxxxxxx * 0.1));
            float ☃xxxxxxxxxx = ☃xxxxxx.b()[0];
            float ☃xxxxxxxxxxx = ☃xxxxxx.b()[1];
            float ☃xxxxxxxxxxxx = ☃xxxxxx.b()[2];
            double ☃xxxxxxxxxxxxx = ☃xxxxxxxx * 0.025 * -1.5;
            double ☃xxxxxxxxxxxxxx = 0.2;
            double ☃xxxxxxxxxxxxxxx = 0.5 + Math.cos(☃xxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxx = 0.5 + Math.sin(☃xxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxx = 0.5 + Math.cos(☃xxxxxxxxxxxxx + (Math.PI / 4)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(☃xxxxxxxxxxxxx + (Math.PI / 4)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxxx = 0.5 + Math.cos(☃xxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(☃xxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxxxxx = 0.5 + Math.cos(☃xxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(☃xxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * 0.2;
            double ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxx = 1.0;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = -1.0 + ☃xxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxx.c() * ☃ * 2.5 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
            ☃xx.a(7, bms.i);
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxxxxxx)
               .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxx, ☃ + ☃xxxx, ☃ + ☃xxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(☃ + ☃xxxxxxxxxxxxxxx, ☃ + ☃xxxxxxx, ☃ + ☃xxxxxxxxxxxxxxxx)
               .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 1.0F)
               .d();
            ☃x.b();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.a(false);
            ☃xxxxxxxxxxxxx = 0.2;
            ☃xxxxxxxxxxxxxx = 0.2;
            ☃xxxxxxxxxxxxxxx = 0.8;
            ☃xxxxxxxxxxxxxxxx = 0.2;
            ☃xxxxxxxxxxxxxxxxx = 0.2;
            ☃xxxxxxxxxxxxxxxxxx = 0.8;
            ☃xxxxxxxxxxxxxxxxxxx = 0.8;
            ☃xxxxxxxxxxxxxxxxxxxx = 0.8;
            ☃xxxxxxxxxxxxxxxxxxxxx = 0.0;
            ☃xxxxxxxxxxxxxxxxxxxxxx = 1.0;
            ☃xxxxxxxxxxxxxxxxxxxxxxx = -1.0 + ☃xxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxx.c() * ☃ + ☃xxxxxxxxxxxxxxxxxxxxxxx;
            ☃xx.a(7, bms.i);
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxxxxx, ☃ + 0.2).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxx, ☃ + 0.2).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxx, ☃ + 0.2).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxxxxx, ☃ + 0.2).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxxxxx, ☃ + 0.8).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxx, ☃ + 0.8).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxx, ☃ + 0.8).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxxxxx, ☃ + 0.8).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxxxxx, ☃ + 0.2).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxx, ☃ + 0.2).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxx, ☃ + 0.8).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.8, ☃ + ☃xxxxxxx, ☃ + 0.8).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxxxxx, ☃ + 0.8).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxx, ☃ + 0.8).a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxx, ☃ + 0.2).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃xx.b(☃ + 0.2, ☃ + ☃xxxxxxx, ☃ + 0.2).a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx).a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, 0.125F).d();
            ☃x.b();
            bfl.e();
            bfl.w();
            bfl.a(true);
            ☃xxxx = ☃xxxxxxx;
         }

         bfl.m();
      }
   }

   @Override
   public boolean a() {
      return true;
   }
}
