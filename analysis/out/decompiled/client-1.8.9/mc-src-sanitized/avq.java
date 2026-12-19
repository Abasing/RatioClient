import com.google.common.collect.Maps;
import java.util.Map;

public class avq {
   private static final jy a = new jy("textures/map/map_icons.png");
   private final bmj b;
   private final Map<String, avq.a> c = Maps.newHashMap();

   public avq(bmj var1) {
      this.b = snowman;
   }

   public void a(atg var1) {
      this.b(snowman).a();
   }

   public void a(atg var1, boolean var2) {
      this.b(snowman).a(snowman);
   }

   private avq.a b(atg var1) {
      avq.a snowman = this.c.get(snowman.a);
      if (snowman == null) {
         snowman = new avq.a(snowman);
         this.c.put(snowman.a, snowman);
      }

      return snowman;
   }

   public void a() {
      for (avq.a snowman : this.c.values()) {
         this.b.c(snowman.d);
      }

      this.c.clear();
   }

   class a {
      private final atg b;
      private final blz c;
      private final jy d;
      private final int[] e;

      private a(atg var2) {
         this.b = snowman;
         this.c = new blz(128, 128);
         this.e = this.c.e();
         this.d = avq.this.b.a("map/" + snowman.a, this.c);

         for (int snowman = 0; snowman < this.e.length; snowman++) {
            this.e[snowman] = 0;
         }
      }

      private void a() {
         for (int snowman = 0; snowman < 16384; snowman++) {
            int snowmanx = this.b.f[snowman] & 255;
            if (snowmanx / 4 == 0) {
               this.e[snowman] = (snowman + snowman / 128 & 1) * 8 + 16 << 24;
            } else {
               this.e[snowman] = arn.a[snowmanx / 4].a(snowmanx & 3);
            }
         }

         this.c.d();
      }

      private void a(boolean var1) {
         int snowman = 0;
         int snowmanx = 0;
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         float snowmanxxxx = 0.0F;
         avq.this.b.a(this.d);
         bfl.l();
         bfl.a(1, 771, 0, 1);
         bfl.c();
         snowmanxxx.a(7, bms.g);
         snowmanxxx.b((double)(snowman + 0 + snowmanxxxx), (double)(snowmanx + 128 - snowmanxxxx), -0.01F).a(0.0, 1.0).d();
         snowmanxxx.b((double)(snowman + 128 - snowmanxxxx), (double)(snowmanx + 128 - snowmanxxxx), -0.01F).a(1.0, 1.0).d();
         snowmanxxx.b((double)(snowman + 128 - snowmanxxxx), (double)(snowmanx + 0 + snowmanxxxx), -0.01F).a(1.0, 0.0).d();
         snowmanxxx.b((double)(snowman + 0 + snowmanxxxx), (double)(snowmanx + 0 + snowmanxxxx), -0.01F).a(0.0, 0.0).d();
         snowmanxx.b();
         bfl.d();
         bfl.k();
         avq.this.b.a(avq.a);
         int snowmanxxxxx = 0;

         for (atf snowmanxxxxxx : this.b.h.values()) {
            if (!snowman || snowmanxxxxxx.a() == 1) {
               bfl.E();
               bfl.b(snowman + snowmanxxxxxx.b() / 2.0F + 64.0F, snowmanx + snowmanxxxxxx.c() / 2.0F + 64.0F, -0.02F);
               bfl.b(snowmanxxxxxx.d() * 360 / 16.0F, 0.0F, 0.0F, 1.0F);
               bfl.a(4.0F, 4.0F, 3.0F);
               bfl.b(-0.125F, 0.125F, 0.0F);
               byte snowmanxxxxxxx = snowmanxxxxxx.a();
               float snowmanxxxxxxxx = (snowmanxxxxxxx % 4 + 0) / 4.0F;
               float snowmanxxxxxxxxx = (snowmanxxxxxxx / 4 + 0) / 4.0F;
               float snowmanxxxxxxxxxx = (snowmanxxxxxxx % 4 + 1) / 4.0F;
               float snowmanxxxxxxxxxxx = (snowmanxxxxxxx / 4 + 1) / 4.0F;
               snowmanxxx.a(7, bms.g);
               float snowmanxxxxxxxxxxxx = -0.001F;
               snowmanxxx.b(-1.0, 1.0, (double)(snowmanxxxxx * -0.001F)).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxx).d();
               snowmanxxx.b(1.0, 1.0, (double)(snowmanxxxxx * -0.001F)).a((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxx).d();
               snowmanxxx.b(1.0, -1.0, (double)(snowmanxxxxx * -0.001F)).a((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxxxx).d();
               snowmanxxx.b(-1.0, -1.0, (double)(snowmanxxxxx * -0.001F)).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxxxx).d();
               snowmanxx.b();
               bfl.F();
               snowmanxxxxx++;
            }
         }

         bfl.E();
         bfl.b(0.0F, 0.0F, -0.04F);
         bfl.a(1.0F, 1.0F, 1.0F);
         bfl.F();
      }
   }
}
