import com.google.common.collect.Maps;
import java.util.Map;

public class avq {
   private static final jy a = new jy("textures/map/map_icons.png");
   private final bmj b;
   private final Map<String, avq.a> c = Maps.newHashMap();

   public avq(bmj var1) {
      this.b = ☃;
   }

   public void a(atg var1) {
      this.b(☃).a();
   }

   public void a(atg var1, boolean var2) {
      this.b(☃).a(☃);
   }

   private avq.a b(atg var1) {
      avq.a ☃ = this.c.get(☃.a);
      if (☃ == null) {
         ☃ = new avq.a(☃);
         this.c.put(☃.a, ☃);
      }

      return ☃;
   }

   public void a() {
      for (avq.a ☃ : this.c.values()) {
         this.b.c(☃.d);
      }

      this.c.clear();
   }

   class a {
      private final atg b;
      private final blz c;
      private final jy d;
      private final int[] e;

      private a(atg var2) {
         this.b = ☃;
         this.c = new blz(128, 128);
         this.e = this.c.e();
         this.d = avq.this.b.a("map/" + ☃.a, this.c);

         for (int ☃ = 0; ☃ < this.e.length; ☃++) {
            this.e[☃] = 0;
         }
      }

      private void a() {
         for (int ☃ = 0; ☃ < 16384; ☃++) {
            int ☃x = this.b.f[☃] & 255;
            if (☃x / 4 == 0) {
               this.e[☃] = (☃ + ☃ / 128 & 1) * 8 + 16 << 24;
            } else {
               this.e[☃] = arn.a[☃x / 4].a(☃x & 3);
            }
         }

         this.c.d();
      }

      private void a(boolean var1) {
         int ☃ = 0;
         int ☃x = 0;
         bfx ☃xx = bfx.a();
         bfd ☃xxx = ☃xx.c();
         float ☃xxxx = 0.0F;
         avq.this.b.a(this.d);
         bfl.l();
         bfl.a(1, 771, 0, 1);
         bfl.c();
         ☃xxx.a(7, bms.g);
         ☃xxx.b((double)(☃ + 0 + ☃xxxx), (double)(☃x + 128 - ☃xxxx), -0.01F).a(0.0, 1.0).d();
         ☃xxx.b((double)(☃ + 128 - ☃xxxx), (double)(☃x + 128 - ☃xxxx), -0.01F).a(1.0, 1.0).d();
         ☃xxx.b((double)(☃ + 128 - ☃xxxx), (double)(☃x + 0 + ☃xxxx), -0.01F).a(1.0, 0.0).d();
         ☃xxx.b((double)(☃ + 0 + ☃xxxx), (double)(☃x + 0 + ☃xxxx), -0.01F).a(0.0, 0.0).d();
         ☃xx.b();
         bfl.d();
         bfl.k();
         avq.this.b.a(avq.a);
         int ☃xxxxx = 0;

         for (atf ☃xxxxxx : this.b.h.values()) {
            if (!☃ || ☃xxxxxx.a() == 1) {
               bfl.E();
               bfl.b(☃ + ☃xxxxxx.b() / 2.0F + 64.0F, ☃x + ☃xxxxxx.c() / 2.0F + 64.0F, -0.02F);
               bfl.b(☃xxxxxx.d() * 360 / 16.0F, 0.0F, 0.0F, 1.0F);
               bfl.a(4.0F, 4.0F, 3.0F);
               bfl.b(-0.125F, 0.125F, 0.0F);
               byte ☃xxxxxxx = ☃xxxxxx.a();
               float ☃xxxxxxxx = (☃xxxxxxx % 4 + 0) / 4.0F;
               float ☃xxxxxxxxx = (☃xxxxxxx / 4 + 0) / 4.0F;
               float ☃xxxxxxxxxx = (☃xxxxxxx % 4 + 1) / 4.0F;
               float ☃xxxxxxxxxxx = (☃xxxxxxx / 4 + 1) / 4.0F;
               ☃xxx.a(7, bms.g);
               float ☃xxxxxxxxxxxx = -0.001F;
               ☃xxx.b(-1.0, 1.0, (double)(☃xxxxx * -0.001F)).a((double)☃xxxxxxxx, (double)☃xxxxxxxxx).d();
               ☃xxx.b(1.0, 1.0, (double)(☃xxxxx * -0.001F)).a((double)☃xxxxxxxxxx, (double)☃xxxxxxxxx).d();
               ☃xxx.b(1.0, -1.0, (double)(☃xxxxx * -0.001F)).a((double)☃xxxxxxxxxx, (double)☃xxxxxxxxxxx).d();
               ☃xxx.b(-1.0, -1.0, (double)(☃xxxxx * -0.001F)).a((double)☃xxxxxxxx, (double)☃xxxxxxxxxxx).d();
               ☃xx.b();
               bfl.F();
               ☃xxxxx++;
            }
         }

         bfl.E();
         bfl.b(0.0F, 0.0F, -0.04F);
         bfl.a(1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }
}
