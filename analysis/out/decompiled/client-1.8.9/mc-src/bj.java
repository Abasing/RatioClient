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
      if (☃.length < 6) {
         throw new cf("commands.spreadplayers.usage");
      } else {
         int ☃ = 0;
         cj ☃x = ☃.c();
         double ☃xx = b(☃x.n(), ☃[☃++], true);
         double ☃xxx = b(☃x.p(), ☃[☃++], true);
         double ☃xxxx = a(☃[☃++], 0.0);
         double ☃xxxxx = a(☃[☃++], ☃xxxx + 1.0);
         boolean ☃xxxxxx = d(☃[☃++]);
         List<pk> ☃xxxxxxx = Lists.newArrayList();

         while (☃ < ☃.length) {
            String ☃xxxxxxxx = ☃[☃++];
            if (o.b(☃xxxxxxxx)) {
               List<pk> ☃xxxxxxxxx = o.b(☃, ☃xxxxxxxx, pk.class);
               if (☃xxxxxxxxx.size() == 0) {
                  throw new ca();
               }

               ☃xxxxxxx.addAll(☃xxxxxxxxx);
            } else {
               wn ☃xxxxxxxxx = MinecraftServer.N().ap().a(☃xxxxxxxx);
               if (☃xxxxxxxxx == null) {
                  throw new cd();
               }

               ☃xxxxxxx.add(☃xxxxxxxxx);
            }
         }

         ☃.a(n.a.c, ☃xxxxxxx.size());
         if (☃xxxxxxx.isEmpty()) {
            throw new ca();
         } else {
            ☃.a(new fb("commands.spreadplayers.spreading." + (☃xxxxxx ? "teams" : "players"), ☃xxxxxxx.size(), ☃xxxxx, ☃xx, ☃xxx, ☃xxxx));
            this.a(☃, ☃xxxxxxx, new bj.a(☃xx, ☃xxx), ☃xxxx, ☃xxxxx, ☃xxxxxxx.get(0).o, ☃xxxxxx);
         }
      }
   }

   private void a(m var1, List<pk> var2, bj.a var3, double var4, double var6, adm var8, boolean var9) throws bz {
      Random ☃ = new Random();
      double ☃x = ☃.a - ☃;
      double ☃xx = ☃.b - ☃;
      double ☃xxx = ☃.a + ☃;
      double ☃xxxx = ☃.b + ☃;
      bj.a[] ☃xxxxx = this.a(☃, ☃ ? this.b(☃) : ☃.size(), ☃x, ☃xx, ☃xxx, ☃xxxx);
      int ☃xxxxxx = this.a(☃, ☃, ☃, ☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃);
      double ☃xxxxxxx = this.a(☃, ☃, ☃xxxxx, ☃);
      a(☃, this, "commands.spreadplayers.success." + (☃ ? "teams" : "players"), new Object[]{☃xxxxx.length, ☃.a, ☃.b});
      if (☃xxxxx.length > 1) {
         ☃.a(new fb("commands.spreadplayers.info." + (☃ ? "teams" : "players"), String.format("%.2f", ☃xxxxxxx), ☃xxxxxx));
      }
   }

   private int b(List<pk> var1) {
      Set<auq> ☃ = Sets.newHashSet();

      for (pk ☃x : ☃) {
         if (☃x instanceof wn) {
            ☃.add(((wn)☃x).bO());
         } else {
            ☃.add(null);
         }
      }

      return ☃.size();
   }

   private int a(bj.a var1, double var2, adm var4, Random var5, double var6, double var8, double var10, double var12, bj.a[] var14, boolean var15) throws bz {
      boolean ☃ = true;
      double ☃x = Float.MAX_VALUE;

      int ☃xx;
      for (☃xx = 0; ☃xx < 10000 && ☃; ☃xx++) {
         ☃ = false;
         ☃x = Float.MAX_VALUE;

         for (int ☃xxx = 0; ☃xxx < ☃.length; ☃xxx++) {
            bj.a ☃xxxx = ☃[☃xxx];
            int ☃xxxxx = 0;
            bj.a ☃xxxxxx = new bj.a();

            for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃.length; ☃xxxxxxx++) {
               if (☃xxx != ☃xxxxxxx) {
                  bj.a ☃xxxxxxxx = ☃[☃xxxxxxx];
                  double ☃xxxxxxxxx = ☃xxxx.a(☃xxxxxxxx);
                  ☃x = Math.min(☃xxxxxxxxx, ☃x);
                  if (☃xxxxxxxxx < ☃) {
                     ☃xxxxx++;
                     ☃xxxxxx.a = ☃xxxxxx.a + (☃xxxxxxxx.a - ☃xxxx.a);
                     ☃xxxxxx.b = ☃xxxxxx.b + (☃xxxxxxxx.b - ☃xxxx.b);
                  }
               }
            }

            if (☃xxxxx > 0) {
               ☃xxxxxx.a /= ☃xxxxx;
               ☃xxxxxx.b /= ☃xxxxx;
               double ☃xxxxxxxx = ☃xxxxxx.b();
               if (☃xxxxxxxx > 0.0) {
                  ☃xxxxxx.a();
                  ☃xxxx.b(☃xxxxxx);
               } else {
                  ☃xxxx.a(☃, ☃, ☃, ☃, ☃);
               }

               ☃ = true;
            }

            if (☃xxxx.a(☃, ☃, ☃, ☃)) {
               ☃ = true;
            }
         }

         if (!☃) {
            for (bj.a ☃xxx : ☃) {
               if (!☃xxx.b(☃)) {
                  ☃xxx.a(☃, ☃, ☃, ☃, ☃);
                  ☃ = true;
               }
            }
         }
      }

      if (☃xx >= 10000) {
         throw new bz("commands.spreadplayers.failure." + (☃ ? "teams" : "players"), ☃.length, ☃.a, ☃.b, String.format("%.2f", ☃x));
      } else {
         return ☃xx;
      }
   }

   private double a(List<pk> var1, adm var2, bj.a[] var3, boolean var4) {
      double ☃ = 0.0;
      int ☃x = 0;
      Map<auq, bj.a> ☃xx = Maps.newHashMap();

      for (int ☃xxx = 0; ☃xxx < ☃.size(); ☃xxx++) {
         pk ☃xxxx = ☃.get(☃xxx);
         bj.a ☃xxxxx;
         if (☃) {
            auq ☃xxxxxx = ☃xxxx instanceof wn ? ((wn)☃xxxx).bO() : null;
            if (!☃xx.containsKey(☃xxxxxx)) {
               ☃xx.put(☃xxxxxx, ☃[☃x++]);
            }

            ☃xxxxx = ☃xx.get(☃xxxxxx);
         } else {
            ☃xxxxx = ☃[☃x++];
         }

         ☃xxxx.a((double)(ns.c(☃xxxxx.a) + 0.5F), (double)☃xxxxx.a(☃), ns.c(☃xxxxx.b) + 0.5);
         double ☃xxxxxx = Double.MAX_VALUE;

         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃.length; ☃xxxxxxx++) {
            if (☃xxxxx != ☃[☃xxxxxxx]) {
               double ☃xxxxxxxx = ☃xxxxx.a(☃[☃xxxxxxx]);
               ☃xxxxxx = Math.min(☃xxxxxxxx, ☃xxxxxx);
            }
         }

         ☃ += ☃xxxxxx;
      }

      return ☃ / ☃.size();
   }

   private bj.a[] a(Random var1, int var2, double var3, double var5, double var7, double var9) {
      bj.a[] ☃ = new bj.a[☃];

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         bj.a ☃xx = new bj.a();
         ☃xx.a(☃, ☃, ☃, ☃, ☃);
         ☃[☃x] = ☃xx;
      }

      return ☃;
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length >= 1 && ☃.length <= 2 ? b(☃, 0, ☃) : null;
   }

   static class a {
      double a;
      double b;

      a() {
      }

      a(double var1, double var3) {
         this.a = ☃;
         this.b = ☃;
      }

      double a(bj.a var1) {
         double ☃ = this.a - ☃.a;
         double ☃x = this.b - ☃.b;
         return Math.sqrt(☃ * ☃ + ☃x * ☃x);
      }

      void a() {
         double ☃ = this.b();
         this.a /= ☃;
         this.b /= ☃;
      }

      float b() {
         return ns.a(this.a * this.a + this.b * this.b);
      }

      public void b(bj.a var1) {
         this.a = this.a - ☃.a;
         this.b = this.b - ☃.b;
      }

      public boolean a(double var1, double var3, double var5, double var7) {
         boolean ☃ = false;
         if (this.a < ☃) {
            this.a = ☃;
            ☃ = true;
         } else if (this.a > ☃) {
            this.a = ☃;
            ☃ = true;
         }

         if (this.b < ☃) {
            this.b = ☃;
            ☃ = true;
         } else if (this.b > ☃) {
            this.b = ☃;
            ☃ = true;
         }

         return ☃;
      }

      public int a(adm var1) {
         cj ☃ = new cj(this.a, 256.0, this.b);

         while (☃.o() > 0) {
            ☃ = ☃.b();
            if (☃.p(☃).c().t() != arm.a) {
               return ☃.o() + 1;
            }
         }

         return 257;
      }

      public boolean b(adm var1) {
         cj ☃ = new cj(this.a, 256.0, this.b);

         while (☃.o() > 0) {
            ☃ = ☃.b();
            arm ☃x = ☃.p(☃).c().t();
            if (☃x != arm.a) {
               return !☃x.d() && ☃x != arm.o;
            }
         }

         return false;
      }

      public void a(Random var1, double var2, double var4, double var6, double var8) {
         this.a = ns.a(☃, ☃, ☃);
         this.b = ns.a(☃, ☃, ☃);
      }
   }
}
