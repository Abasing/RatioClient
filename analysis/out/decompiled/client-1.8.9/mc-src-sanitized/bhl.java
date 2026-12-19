import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Random;

public class bhl extends bhd<alp> {
   private static final jy d = new jy("textures/environment/end_sky.png");
   private static final jy e = new jy("textures/entity/end_portal.png");
   private static final Random f = new Random(31100L);
   FloatBuffer c = avd.h(16);

   public void a(alp var1, double var2, double var4, double var6, float var8, int var9) {
      float snowman = (float)this.b.j;
      float snowmanx = (float)this.b.k;
      float snowmanxx = (float)this.b.l;
      bfl.f();
      f.setSeed(31100L);
      float snowmanxxx = 0.75F;

      for (int snowmanxxxx = 0; snowmanxxxx < 16; snowmanxxxx++) {
         bfl.E();
         float snowmanxxxxx = 16 - snowmanxxxx;
         float snowmanxxxxxx = 0.0625F;
         float snowmanxxxxxxx = 1.0F / (snowmanxxxxx + 1.0F);
         if (snowmanxxxx == 0) {
            this.a(d);
            snowmanxxxxxxx = 0.1F;
            snowmanxxxxx = 65.0F;
            snowmanxxxxxx = 0.125F;
            bfl.l();
            bfl.b(770, 771);
         }

         if (snowmanxxxx >= 1) {
            this.a(e);
         }

         if (snowmanxxxx == 1) {
            bfl.l();
            bfl.b(1, 1);
            snowmanxxxxxx = 0.5F;
         }

         float snowmanxxxxxxxx = (float)(-(snowman + snowmanxxx));
         float snowmanxxxxxxxxx = snowmanxxxxxxxx + (float)auz.a().b;
         float snowmanxxxxxxxxxx = snowmanxxxxxxxx + snowmanxxxxx + (float)auz.a().b;
         float snowmanxxxxxxxxxxx = snowmanxxxxxxxxx / snowmanxxxxxxxxxx;
         snowmanxxxxxxxxxxx = (float)(snowman + snowmanxxx) + snowmanxxxxxxxxxxx;
         bfl.b(snowman, snowmanxxxxxxxxxxx, snowmanxx);
         bfl.a(bfl.o.a, 9217);
         bfl.a(bfl.o.b, 9217);
         bfl.a(bfl.o.c, 9217);
         bfl.a(bfl.o.d, 9216);
         bfl.a(bfl.o.a, 9473, this.a(1.0F, 0.0F, 0.0F, 0.0F));
         bfl.a(bfl.o.b, 9473, this.a(0.0F, 0.0F, 1.0F, 0.0F));
         bfl.a(bfl.o.c, 9473, this.a(0.0F, 0.0F, 0.0F, 1.0F));
         bfl.a(bfl.o.d, 9474, this.a(0.0F, 1.0F, 0.0F, 0.0F));
         bfl.a(bfl.o.a);
         bfl.a(bfl.o.b);
         bfl.a(bfl.o.c);
         bfl.a(bfl.o.d);
         bfl.F();
         bfl.n(5890);
         bfl.E();
         bfl.D();
         bfl.b(0.0F, (float)(ave.J() % 700000L) / 700000.0F, 0.0F);
         bfl.a(snowmanxxxxxx, snowmanxxxxxx, snowmanxxxxxx);
         bfl.b(0.5F, 0.5F, 0.0F);
         bfl.b((snowmanxxxx * snowmanxxxx * 4321 + snowmanxxxx * 9) * 2.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(-0.5F, -0.5F, 0.0F);
         bfl.b(-snowman, -snowmanxx, -snowmanx);
         snowmanxxxxxxxxx = snowmanxxxxxxxx + (float)auz.a().b;
         bfl.b((float)auz.a().a * snowmanxxxxx / snowmanxxxxxxxxx, (float)auz.a().c * snowmanxxxxx / snowmanxxxxxxxxx, -snowmanx);
         bfx snowmanxxxxxxxxxxxx = bfx.a();
         bfd snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.c();
         snowmanxxxxxxxxxxxxx.a(7, bms.f);
         float snowmanxxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.1F) * snowmanxxxxxxx;
         float snowmanxxxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.4F) * snowmanxxxxxxx;
         float snowmanxxxxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.5F) * snowmanxxxxxxx;
         if (snowmanxxxx == 0) {
            snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx = 1.0F * snowmanxxxxxxx;
         }

         snowmanxxxxxxxxxxxxx.b(snowman, snowman + snowmanxxx, snowman).a(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 1.0F).d();
         snowmanxxxxxxxxxxxxx.b(snowman, snowman + snowmanxxx, snowman + 1.0).a(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 1.0F).d();
         snowmanxxxxxxxxxxxxx.b(snowman + 1.0, snowman + snowmanxxx, snowman + 1.0).a(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 1.0F).d();
         snowmanxxxxxxxxxxxxx.b(snowman + 1.0, snowman + snowmanxxx, snowman).a(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 1.0F).d();
         snowmanxxxxxxxxxxxx.b();
         bfl.F();
         bfl.n(5888);
         this.a(d);
      }

      bfl.k();
      bfl.b(bfl.o.a);
      bfl.b(bfl.o.b);
      bfl.b(bfl.o.c);
      bfl.b(bfl.o.d);
      bfl.e();
   }

   private FloatBuffer a(float var1, float var2, float var3, float var4) {
      ((Buffer)this.c).clear();
      this.c.put(snowman).put(snowman).put(snowman).put(snowman);
      ((Buffer)this.c).flip();
      return this.c;
   }
}
