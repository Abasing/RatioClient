import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class bha extends bhd<aku> {
   private static final Map<String, bha.a> c = Maps.newHashMap();
   private static final jy d = new jy("textures/entity/banner_base.png");
   private bau e = new bau();

   public void a(aku var1, double var2, double var4, double var6, float var8, int var9) {
      boolean snowman = snowman.z() != null;
      boolean snowmanx = !snowman || snowman.w() == afi.cK;
      int snowmanxx = snowman ? snowman.u() : 0;
      long snowmanxxx = snowman ? snowman.z().K() : 0L;
      bfl.E();
      float snowmanxxxx = 0.6666667F;
      if (snowmanx) {
         bfl.b((float)snowman + 0.5F, (float)snowman + 0.75F * snowmanxxxx, (float)snowman + 0.5F);
         float snowmanxxxxx = snowmanxx * 360 / 16.0F;
         bfl.b(-snowmanxxxxx, 0.0F, 1.0F, 0.0F);
         this.e.b.j = true;
      } else {
         float snowmanxxxxx = 0.0F;
         if (snowmanxx == 2) {
            snowmanxxxxx = 180.0F;
         }

         if (snowmanxx == 4) {
            snowmanxxxxx = 90.0F;
         }

         if (snowmanxx == 5) {
            snowmanxxxxx = -90.0F;
         }

         bfl.b((float)snowman + 0.5F, (float)snowman - 0.25F * snowmanxxxx, (float)snowman + 0.5F);
         bfl.b(-snowmanxxxxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -0.3125F, -0.4375F);
         this.e.b.j = false;
      }

      cj snowmanxxxxxx = snowman.v();
      float snowmanxxxxxxx = snowmanxxxxxx.n() * 7 + snowmanxxxxxx.o() * 9 + snowmanxxxxxx.p() * 13 + (float)snowmanxxx + snowman;
      this.e.a.f = (-0.0125F + 0.01F * ns.b(snowmanxxxxxxx * (float) Math.PI * 0.02F)) * (float) Math.PI;
      bfl.B();
      jy snowmanxxxxxxxx = this.a(snowman);
      if (snowmanxxxxxxxx != null) {
         this.a(snowmanxxxxxxxx);
         bfl.E();
         bfl.a(snowmanxxxx, -snowmanxxxx, -snowmanxxxx);
         this.e.a();
         bfl.F();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
   }

   private jy a(aku var1) {
      String snowman = snowman.g();
      if (snowman.isEmpty()) {
         return null;
      } else {
         bha.a snowmanx = c.get(snowman);
         if (snowmanx == null) {
            if (c.size() >= 256) {
               long snowmanxx = System.currentTimeMillis();
               Iterator<String> snowmanxxx = c.keySet().iterator();

               while (snowmanxxx.hasNext()) {
                  String snowmanxxxx = snowmanxxx.next();
                  bha.a snowmanxxxxx = c.get(snowmanxxxx);
                  if (snowmanxx - snowmanxxxxx.a > 60000L) {
                     ave.A().P().c(snowmanxxxxx.b);
                     snowmanxxx.remove();
                  }
               }

               if (c.size() >= 256) {
                  return null;
               }
            }

            List<aku.a> snowmanxx = snowman.c();
            List<zd> snowmanxxx = snowman.e();
            List<String> snowmanxxxx = Lists.newArrayList();

            for (aku.a snowmanxxxxx : snowmanxx) {
               snowmanxxxx.add("textures/entity/banner/" + snowmanxxxxx.a() + ".png");
            }

            snowmanx = new bha.a();
            snowmanx.b = new jy(snowman);
            ave.A().P().a(snowmanx.b, new bmc(d, snowmanxxxx, snowmanxxx));
            c.put(snowman, snowmanx);
         }

         snowmanx.a = System.currentTimeMillis();
         return snowmanx.b;
      }
   }

   static class a {
      public long a;
      public jy b;

      private a() {
      }
   }
}
