import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class bj extends i {
   @Override
   public String c() {
      return "spreadplayers";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.spreadplayers.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 6) {
         throw new cf("commands.spreadplayers.usage");
      } else {
         int snowman = 0;
         cj snowmanx = snowman.c();
         double snowmanxx = b(snowmanx.n(), snowman[snowman++], true);
         double snowmanxxx = b(snowmanx.p(), snowman[snowman++], true);
         double snowmanxxxx = a(snowman[snowman++], 0.0);
         double snowmanxxxxx = a(snowman[snowman++], snowmanxxxx + 1.0);
         boolean snowmanxxxxxx = d(snowman[snowman++]);
         List<pk> snowmanxxxxxxx = Lists.newArrayList();

         while (snowman < snowman.length) {
            String snowmanxxxxxxxx = snowman[snowman++];
            if (o.b(snowmanxxxxxxxx)) {
               List<pk> snowmanxxxxxxxxx = o.b(snowman, snowmanxxxxxxxx, pk.class);
               if (snowmanxxxxxxxxx.size() == 0) {
                  throw new ca();
               }

               snowmanxxxxxxx.addAll(snowmanxxxxxxxxx);
            } else {
               wn snowmanxxxxxxxxx = MinecraftServer.N().ap().a(snowmanxxxxxxxx);
               if (snowmanxxxxxxxxx == null) {
                  throw new cd();
               }

               snowmanxxxxxxx.add(snowmanxxxxxxxxx);
            }
         }

         snowman.a(n.a.c, snowmanxxxxxxx.size());
         if (snowmanxxxxxxx.isEmpty()) {
            throw new ca();
         } else {
            snowman.a(new fb("commands.spreadplayers.spreading." + (snowmanxxxxxx ? "teams" : "players"), snowmanxxxxxxx.size(), snowmanxxxxx, snowmanxx, snowmanxxx, snowmanxxxx));
            this.a(snowman, snowmanxxxxxxx, new bj.a(snowmanxx, snowmanxxx), snowmanxxxx, snowmanxxxxx, snowmanxxxxxxx.get(0).o, snowmanxxxxxx);
         }
      }
   }

   private void a(m var1, List<pk> var2, bj.a var3, double var4, double var6, adm var8, boolean var9) throws bz {
      Random snowman = new Random();
      double snowmanx = snowman.a - snowman;
      double snowmanxx = snowman.b - snowman;
      double snowmanxxx = snowman.a + snowman;
      double snowmanxxxx = snowman.b + snowman;
      bj.a[] snowmanxxxxx = this.a(snowman, snowman ? this.b(snowman) : snowman.size(), snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
      int snowmanxxxxxx = this.a(snowman, snowman, snowman, snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowman);
      double snowmanxxxxxxx = this.a(snowman, snowman, snowmanxxxxx, snowman);
      a(snowman, this, "commands.spreadplayers.success." + (snowman ? "teams" : "players"), new Object[]{snowmanxxxxx.length, snowman.a, snowman.b});
      if (snowmanxxxxx.length > 1) {
         snowman.a(new fb("commands.spreadplayers.info." + (snowman ? "teams" : "players"), String.format("%.2f", snowmanxxxxxxx), snowmanxxxxxx));
      }
   }

   private int b(List<pk> var1) {
      Set<auq> snowman = Sets.newHashSet();

      for (pk snowmanx : snowman) {
         if (snowmanx instanceof wn) {
            snowman.add(((wn)snowmanx).bO());
         } else {
            snowman.add(null);
         }
      }

      return snowman.size();
   }

   private int a(bj.a var1, double var2, adm var4, Random var5, double var6, double var8, double var10, double var12, bj.a[] var14, boolean var15) throws bz {
      boolean snowman = true;
      double snowmanx = Float.MAX_VALUE;

      int snowmanxx;
      for (snowmanxx = 0; snowmanxx < 10000 && snowman; snowmanxx++) {
         snowman = false;
         snowmanx = Float.MAX_VALUE;

         for (int snowmanxxx = 0; snowmanxxx < snowman.length; snowmanxxx++) {
            bj.a snowmanxxxx = snowman[snowmanxxx];
            int snowmanxxxxx = 0;
            bj.a snowmanxxxxxx = new bj.a();

            for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman.length; snowmanxxxxxxx++) {
               if (snowmanxxx != snowmanxxxxxxx) {
                  bj.a snowmanxxxxxxxx = snowman[snowmanxxxxxxx];
                  double snowmanxxxxxxxxx = snowmanxxxx.a(snowmanxxxxxxxx);
                  snowmanx = Math.min(snowmanxxxxxxxxx, snowmanx);
                  if (snowmanxxxxxxxxx < snowman) {
                     snowmanxxxxx++;
                     snowmanxxxxxx.a = snowmanxxxxxx.a + (snowmanxxxxxxxx.a - snowmanxxxx.a);
                     snowmanxxxxxx.b = snowmanxxxxxx.b + (snowmanxxxxxxxx.b - snowmanxxxx.b);
                  }
               }
            }

            if (snowmanxxxxx > 0) {
               snowmanxxxxxx.a /= snowmanxxxxx;
               snowmanxxxxxx.b /= snowmanxxxxx;
               double snowmanxxxxxxxx = snowmanxxxxxx.b();
               if (snowmanxxxxxxxx > 0.0) {
                  snowmanxxxxxx.a();
                  snowmanxxxx.b(snowmanxxxxxx);
               } else {
                  snowmanxxxx.a(snowman, snowman, snowman, snowman, snowman);
               }

               snowman = true;
            }

            if (snowmanxxxx.a(snowman, snowman, snowman, snowman)) {
               snowman = true;
            }
         }

         if (!snowman) {
            for (bj.a snowmanxxx : snowman) {
               if (!snowmanxxx.b(snowman)) {
                  snowmanxxx.a(snowman, snowman, snowman, snowman, snowman);
                  snowman = true;
               }
            }
         }
      }

      if (snowmanxx >= 10000) {
         throw new bz("commands.spreadplayers.failure." + (snowman ? "teams" : "players"), snowman.length, snowman.a, snowman.b, String.format("%.2f", snowmanx));
      } else {
         return snowmanxx;
      }
   }

   private double a(List<pk> var1, adm var2, bj.a[] var3, boolean var4) {
      double snowman = 0.0;
      int snowmanx = 0;
      Map<auq, bj.a> snowmanxx = Maps.newHashMap();

      for (int snowmanxxx = 0; snowmanxxx < snowman.size(); snowmanxxx++) {
         pk snowmanxxxx = snowman.get(snowmanxxx);
         bj.a snowmanxxxxx;
         if (snowman) {
            auq snowmanxxxxxx = snowmanxxxx instanceof wn ? ((wn)snowmanxxxx).bO() : null;
            if (!snowmanxx.containsKey(snowmanxxxxxx)) {
               snowmanxx.put(snowmanxxxxxx, snowman[snowmanx++]);
            }

            snowmanxxxxx = snowmanxx.get(snowmanxxxxxx);
         } else {
            snowmanxxxxx = snowman[snowmanx++];
         }

         snowmanxxxx.a((double)(ns.c(snowmanxxxxx.a) + 0.5F), (double)snowmanxxxxx.a(snowman), ns.c(snowmanxxxxx.b) + 0.5);
         double snowmanxxxxxx = Double.MAX_VALUE;

         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman.length; snowmanxxxxxxx++) {
            if (snowmanxxxxx != snowman[snowmanxxxxxxx]) {
               double snowmanxxxxxxxx = snowmanxxxxx.a(snowman[snowmanxxxxxxx]);
               snowmanxxxxxx = Math.min(snowmanxxxxxxxx, snowmanxxxxxx);
            }
         }

         snowman += snowmanxxxxxx;
      }

      return snowman / snowman.size();
   }

   private bj.a[] a(Random var1, int var2, double var3, double var5, double var7, double var9) {
      bj.a[] snowman = new bj.a[snowman];

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         bj.a snowmanxx = new bj.a();
         snowmanxx.a(snowman, snowman, snowman, snowman, snowman);
         snowman[snowmanx] = snowmanxx;
      }

      return snowman;
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length >= 1 && snowman.length <= 2 ? b(snowman, 0, snowman) : null;
   }

   static class a {
      double a;
      double b;

      a() {
      }

      a(double var1, double var3) {
         this.a = snowman;
         this.b = snowman;
      }

      double a(bj.a var1) {
         double snowman = this.a - snowman.a;
         double snowmanx = this.b - snowman.b;
         return Math.sqrt(snowman * snowman + snowmanx * snowmanx);
      }

      void a() {
         double snowman = this.b();
         this.a /= snowman;
         this.b /= snowman;
      }

      float b() {
         return ns.a(this.a * this.a + this.b * this.b);
      }

      public void b(bj.a var1) {
         this.a = this.a - snowman.a;
         this.b = this.b - snowman.b;
      }

      public boolean a(double var1, double var3, double var5, double var7) {
         boolean snowman = false;
         if (this.a < snowman) {
            this.a = snowman;
            snowman = true;
         } else if (this.a > snowman) {
            this.a = snowman;
            snowman = true;
         }

         if (this.b < snowman) {
            this.b = snowman;
            snowman = true;
         } else if (this.b > snowman) {
            this.b = snowman;
            snowman = true;
         }

         return snowman;
      }

      public int a(adm var1) {
         cj snowman = new cj(this.a, 256.0, this.b);

         while (snowman.o() > 0) {
            snowman = snowman.b();
            if (snowman.p(snowman).c().t() != arm.a) {
               return snowman.o() + 1;
            }
         }

         return 257;
      }

      public boolean b(adm var1) {
         cj snowman = new cj(this.a, 256.0, this.b);

         while (snowman.o() > 0) {
            snowman = snowman.b();
            arm snowmanx = snowman.p(snowman).c().t();
            if (snowmanx != arm.a) {
               return !snowmanx.d() && snowmanx != arm.o;
            }
         }

         return false;
      }

      public void a(Random var1, double var2, double var4, double var6, double var8) {
         this.a = ns.a(snowman, snowman, snowman);
         this.b = ns.a(snowman, snowman, snowman);
      }
   }
}
