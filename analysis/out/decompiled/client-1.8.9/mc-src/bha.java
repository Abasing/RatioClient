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
      boolean ☃ = ☃.z() != null;
      boolean ☃x = !☃ || ☃.w() == afi.cK;
      int ☃xx = ☃ ? ☃.u() : 0;
      long ☃xxx = ☃ ? ☃.z().K() : 0L;
      bfl.E();
      float ☃xxxx = 0.6666667F;
      if (☃x) {
         bfl.b((float)☃ + 0.5F, (float)☃ + 0.75F * ☃xxxx, (float)☃ + 0.5F);
         float ☃xxxxx = ☃xx * 360 / 16.0F;
         bfl.b(-☃xxxxx, 0.0F, 1.0F, 0.0F);
         this.e.b.j = true;
      } else {
         float ☃xxxxx = 0.0F;
         if (☃xx == 2) {
            ☃xxxxx = 180.0F;
         }

         if (☃xx == 4) {
            ☃xxxxx = 90.0F;
         }

         if (☃xx == 5) {
            ☃xxxxx = -90.0F;
         }

         bfl.b((float)☃ + 0.5F, (float)☃ - 0.25F * ☃xxxx, (float)☃ + 0.5F);
         bfl.b(-☃xxxxx, 0.0F, 1.0F, 0.0F);
         bfl.b(0.0F, -0.3125F, -0.4375F);
         this.e.b.j = false;
      }

      cj ☃xxxxxx = ☃.v();
      float ☃xxxxxxx = ☃xxxxxx.n() * 7 + ☃xxxxxx.o() * 9 + ☃xxxxxx.p() * 13 + (float)☃xxx + ☃;
      this.e.a.f = (-0.0125F + 0.01F * ns.b(☃xxxxxxx * (float) Math.PI * 0.02F)) * (float) Math.PI;
      bfl.B();
      jy ☃xxxxxxxx = this.a(☃);
      if (☃xxxxxxxx != null) {
         this.a(☃xxxxxxxx);
         bfl.E();
         bfl.a(☃xxxx, -☃xxxx, -☃xxxx);
         this.e.a();
         bfl.F();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
   }

   private jy a(aku var1) {
      String ☃ = ☃.g();
      if (☃.isEmpty()) {
         return null;
      } else {
         bha.a ☃x = c.get(☃);
         if (☃x == null) {
            if (c.size() >= 256) {
               long ☃xx = System.currentTimeMillis();
               Iterator<String> ☃xxx = c.keySet().iterator();

               while (☃xxx.hasNext()) {
                  String ☃xxxx = ☃xxx.next();
                  bha.a ☃xxxxx = c.get(☃xxxx);
                  if (☃xx - ☃xxxxx.a > 60000L) {
                     ave.A().P().c(☃xxxxx.b);
                     ☃xxx.remove();
                  }
               }

               if (c.size() >= 256) {
                  return null;
               }
            }

            List<aku.a> ☃xx = ☃.c();
            List<zd> ☃xxx = ☃.e();
            List<String> ☃xxxx = Lists.newArrayList();

            for (aku.a ☃xxxxx : ☃xx) {
               ☃xxxx.add("textures/entity/banner/" + ☃xxxxx.a() + ".png");
            }

            ☃x = new bha.a();
            ☃x.b = new jy(☃);
            ave.A().P().a(☃x.b, new bmc(d, ☃xxxx, ☃xxx));
            c.put(☃, ☃x);
         }

         ☃x.a = System.currentTimeMillis();
         return ☃x.b;
      }
   }

   static class a {
      public long a;
      public jy b;

      private a() {
      }
   }
}
