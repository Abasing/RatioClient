import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class j implements l {
   private static final Logger a = LogManager.getLogger();
   private final Map<String, k> b = Maps.newHashMap();
   private final Set<k> c = Sets.newHashSet();

   @Override
   public int a(m var1, String var2) {
      ☃ = ☃.trim();
      if (☃.startsWith("/")) {
         ☃ = ☃.substring(1);
      }

      String[] ☃ = ☃.split(" ");
      String ☃x = ☃[0];
      ☃ = a(☃);
      k ☃xx = this.b.get(☃x);
      int ☃xxx = this.a(☃xx, ☃);
      int ☃xxxx = 0;
      if (☃xx == null) {
         fb ☃xxxxx = new fb("commands.generic.notFound");
         ☃xxxxx.b().a(a.m);
         ☃.a(☃xxxxx);
      } else if (☃xx.a(☃)) {
         if (☃xxx > -1) {
            List<pk> ☃xxxxx = o.b(☃, ☃[☃xxx], pk.class);
            String ☃xxxxxx = ☃[☃xxx];
            ☃.a(n.a.c, ☃xxxxx.size());

            for (pk ☃xxxxxxx : ☃xxxxx) {
               ☃[☃xxx] = ☃xxxxxxx.aK().toString();
               if (this.a(☃, ☃, ☃xx, ☃)) {
                  ☃xxxx++;
               }
            }

            ☃[☃xxx] = ☃xxxxxx;
         } else {
            ☃.a(n.a.c, 1);
            if (this.a(☃, ☃, ☃xx, ☃)) {
               ☃xxxx++;
            }
         }
      } else {
         fb ☃xxxxx = new fb("commands.generic.permission");
         ☃xxxxx.b().a(a.m);
         ☃.a(☃xxxxx);
      }

      ☃.a(n.a.a, ☃xxxx);
      return ☃xxxx;
   }

   protected boolean a(m var1, String[] var2, k var3, String var4) {
      try {
         ☃.a(☃, ☃);
         return true;
      } catch (cf var7) {
         fb ☃ = new fb("commands.generic.usage", new fb(var7.getMessage(), var7.a()));
         ☃.b().a(a.m);
         ☃.a(☃);
      } catch (bz var8) {
         fb ☃x = new fb(var8.getMessage(), var8.a());
         ☃x.b().a(a.m);
         ☃.a(☃x);
      } catch (Throwable var9) {
         fb ☃xx = new fb("commands.generic.exception");
         ☃xx.b().a(a.m);
         ☃.a(☃xx);
         a.warn("Couldn't process command: '" + ☃ + "'");
      }

      return false;
   }

   public k a(k var1) {
      this.b.put(☃.c(), ☃);
      this.c.add(☃);

      for (String ☃ : ☃.b()) {
         k ☃x = this.b.get(☃);
         if (☃x == null || !☃x.c().equals(☃)) {
            this.b.put(☃, ☃);
         }
      }

      return ☃;
   }

   private static String[] a(String[] var0) {
      String[] ☃ = new String[☃.length - 1];
      System.arraycopy(☃, 1, ☃, 0, ☃.length - 1);
      return ☃;
   }

   @Override
   public List<String> a(m var1, String var2, cj var3) {
      String[] ☃ = ☃.split(" ", -1);
      String ☃x = ☃[0];
      if (☃.length == 1) {
         List<String> ☃xx = Lists.newArrayList();

         for (Entry<String, k> ☃xxx : this.b.entrySet()) {
            if (i.a(☃x, ☃xxx.getKey()) && ☃xxx.getValue().a(☃)) {
               ☃xx.add(☃xxx.getKey());
            }
         }

         return ☃xx;
      } else {
         if (☃.length > 1) {
            k ☃xx = this.b.get(☃x);
            if (☃xx != null && ☃xx.a(☃)) {
               return ☃xx.a(☃, a(☃), ☃);
            }
         }

         return null;
      }
   }

   @Override
   public List<k> a(m var1) {
      List<k> ☃ = Lists.newArrayList();

      for (k ☃x : this.c) {
         if (☃x.a(☃)) {
            ☃.add(☃x);
         }
      }

      return ☃;
   }

   @Override
   public Map<String, k> a() {
      return this.b;
   }

   private int a(k var1, String[] var2) {
      if (☃ == null) {
         return -1;
      } else {
         for (int ☃ = 0; ☃ < ☃.length; ☃++) {
            if (☃.b(☃, ☃) && o.a(☃[☃])) {
               return ☃;
            }
         }

         return -1;
      }
   }
}
