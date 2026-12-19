import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhb extends bhd<akv> {
   private static final jy c = new jy("textures/entity/beacon_beam.png");

   public void a(akv var1, double var2, double var4, double var6, float var8, int var9) {
      float snowman = snowman.o();
      bfl.a(516, 0.1F);
      if (snowman > 0.0F) {
         bfx snowmanx = bfx.a();
         bfd snowmanxx = snowmanx.c();
         bfl.n();
         List<akv.a> snowmanxxx = snowman.n();
         int snowmanxxxx = 0;

         for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxx.size(); snowmanxxxxx++) {
            akv.a snowmanxxxxxx = snowmanxxx.get(snowmanxxxxx);
            int snowmanxxxxxxx = snowmanxxxx + snowmanxxxxxx.c();
            this.a(c);
            GL11.glTexParameterf(3553, 10242, 10497.0F);
            GL11.glTexParameterf(3553, 10243, 10497.0F);
            bfl.f();
            bfl.p();
            bfl.k();
            bfl.a(true);
            bfl.a(770, 1, 1, 0);
            double snowmanxxxxxxxx = (double)snowman.z().K() + snowman;
            double snowmanxxxxxxxxx = ns.h(-snowmanxxxxxxxx * 0.2 - ns.c(-snowmanxxxxxxxx * 0.1));
            float snowmanxxxxxxxxxx = snowmanxxxxxx.b()[0];
            float snowmanxxxxxxxxxxx = snowmanxxxxxx.b()[1];
            float snowmanxxxxxxxxxxxx = snowmanxxxxxx.b()[2];
            double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx * 0.025 * -1.5;
            double snowmanxxxxxxxxxxxxxx = 0.2;
            double snowmanxxxxxxxxxxxxxxx = 0.5 + Math.cos(snowmanxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxx = 0.5 + Math.sin(snowmanxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxx = 0.5 + Math.cos(snowmanxxxxxxxxxxxxx + (Math.PI / 4)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(snowmanxxxxxxxxxxxxx + (Math.PI / 4)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxxx = 0.5 + Math.cos(snowmanxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(snowmanxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxxxxx = 0.5 + Math.cos(snowmanxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.5 + Math.sin(snowmanxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * 0.2;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 1.0;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = -1.0 + snowmanxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxx.c() * snowman * 2.5 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
            snowmanxx.a(7, bms.i);
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxxxxxx)
               .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxx, snowman + snowmanxxxx, snowman + snowmanxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(snowman + snowmanxxxxxxxxxxxxxxx, snowman + snowmanxxxxxxx, snowman + snowmanxxxxxxxxxxxxxxxx)
               .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanx.b();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.a(false);
            snowmanxxxxxxxxxxxxx = 0.2;
            snowmanxxxxxxxxxxxxxx = 0.2;
            snowmanxxxxxxxxxxxxxxx = 0.8;
            snowmanxxxxxxxxxxxxxxxx = 0.2;
            snowmanxxxxxxxxxxxxxxxxx = 0.2;
            snowmanxxxxxxxxxxxxxxxxxx = 0.8;
            snowmanxxxxxxxxxxxxxxxxxxx = 0.8;
            snowmanxxxxxxxxxxxxxxxxxxxx = 0.8;
            snowmanxxxxxxxxxxxxxxxxxxxxx = 0.0;
            snowmanxxxxxxxxxxxxxxxxxxxxxx = 1.0;
            snowmanxxxxxxxxxxxxxxxxxxxxxxx = -1.0 + snowmanxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxx.c() * snowman + snowmanxxxxxxxxxxxxxxxxxxxxxxx;
            snowmanxx.a(7, bms.i);
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxxxxx, snowman + 0.2).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxx, snowman + 0.2).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxx, snowman + 0.2).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxxxxx, snowman + 0.2).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxxxxx, snowman + 0.8).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxx, snowman + 0.8).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxx, snowman + 0.8).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxxxxx, snowman + 0.8).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxxxxx, snowman + 0.2).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxx, snowman + 0.2).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxx, snowman + 0.8).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.8, snowman + snowmanxxxxxxx, snowman + 0.8).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxxxxx, snowman + 0.8).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxx, snowman + 0.8).a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxx, snowman + 0.2).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanxx.b(snowman + 0.2, snowman + snowmanxxxxxxx, snowman + 0.2).a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx).a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, 0.125F).d();
            snowmanx.b();
            bfl.e();
            bfl.w();
            bfl.a(true);
            snowmanxxxx = snowmanxxxxxxx;
         }

         bfl.m();
      }
   }

   @Override
   public boolean a() {
      return true;
   }
}
