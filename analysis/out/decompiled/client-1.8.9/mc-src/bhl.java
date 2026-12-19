import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Random;

public class bhl extends bhd<alp> {
   private static final jy d = new jy("textures/environment/end_sky.png");
   private static final jy e = new jy("textures/entity/end_portal.png");
   private static final Random f = new Random(31100L);
   FloatBuffer c = avd.h(16);

   public void a(alp var1, double var2, double var4, double var6, float var8, int var9) {
      float ☃ = (float)this.b.j;
      float ☃x = (float)this.b.k;
      float ☃xx = (float)this.b.l;
      bfl.f();
      f.setSeed(31100L);
      float ☃xxx = 0.75F;

      for (int ☃xxxx = 0; ☃xxxx < 16; ☃xxxx++) {
         bfl.E();
         float ☃xxxxx = 16 - ☃xxxx;
         float ☃xxxxxx = 0.0625F;
         float ☃xxxxxxx = 1.0F / (☃xxxxx + 1.0F);
         if (☃xxxx == 0) {
            this.a(d);
            ☃xxxxxxx = 0.1F;
            ☃xxxxx = 65.0F;
            ☃xxxxxx = 0.125F;
            bfl.l();
            bfl.b(770, 771);
         }

         if (☃xxxx >= 1) {
            this.a(e);
         }

         if (☃xxxx == 1) {
            bfl.l();
            bfl.b(1, 1);
            ☃xxxxxx = 0.5F;
         }

         float ☃xxxxxxxx = (float)(-(☃ + ☃xxx));
         float ☃xxxxxxxxx = ☃xxxxxxxx + (float)auz.a().b;
         float ☃xxxxxxxxxx = ☃xxxxxxxx + ☃xxxxx + (float)auz.a().b;
         float ☃xxxxxxxxxxx = ☃xxxxxxxxx / ☃xxxxxxxxxx;
         ☃xxxxxxxxxxx = (float)(☃ + ☃xxx) + ☃xxxxxxxxxxx;
         bfl.b(☃, ☃xxxxxxxxxxx, ☃xx);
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
         bfl.a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx);
         bfl.b(0.5F, 0.5F, 0.0F);
         bfl.b((☃xxxx * ☃xxxx * 4321 + ☃xxxx * 9) * 2.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(-0.5F, -0.5F, 0.0F);
         bfl.b(-☃, -☃xx, -☃x);
         ☃xxxxxxxxx = ☃xxxxxxxx + (float)auz.a().b;
         bfl.b((float)auz.a().a * ☃xxxxx / ☃xxxxxxxxx, (float)auz.a().c * ☃xxxxx / ☃xxxxxxxxx, -☃x);
         bfx ☃xxxxxxxxxxxx = bfx.a();
         bfd ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.c();
         ☃xxxxxxxxxxxxx.a(7, bms.f);
         float ☃xxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.1F) * ☃xxxxxxx;
         float ☃xxxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.4F) * ☃xxxxxxx;
         float ☃xxxxxxxxxxxxxxxx = (f.nextFloat() * 0.5F + 0.5F) * ☃xxxxxxx;
         if (☃xxxx == 0) {
            ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx = 1.0F * ☃xxxxxxx;
         }

         ☃xxxxxxxxxxxxx.b(☃, ☃ + ☃xxx, ☃).a(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 1.0F).d();
         ☃xxxxxxxxxxxxx.b(☃, ☃ + ☃xxx, ☃ + 1.0).a(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 1.0F).d();
         ☃xxxxxxxxxxxxx.b(☃ + 1.0, ☃ + ☃xxx, ☃ + 1.0).a(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 1.0F).d();
         ☃xxxxxxxxxxxxx.b(☃ + 1.0, ☃ + ☃xxx, ☃).a(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 1.0F).d();
         ☃xxxxxxxxxxxx.b();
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
      this.c.put(☃).put(☃).put(☃).put(☃);
      ((Buffer)this.c).flip();
      return this.c;
   }
}
