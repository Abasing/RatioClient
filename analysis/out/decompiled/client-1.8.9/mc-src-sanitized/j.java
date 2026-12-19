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
      snowman = snowman.trim();
      if (snowman.startsWith("/")) {
         snowman = snowman.substring(1);
      }

      String[] snowman = snowman.split(" ");
      String snowmanx = snowman[0];
      snowman = a(snowman);
      k snowmanxx = this.b.get(snowmanx);
      int snowmanxxx = this.a(snowmanxx, snowman);
      int snowmanxxxx = 0;
      if (snowmanxx == null) {
         fb snowmanxxxxx = new fb("commands.generic.notFound");
         snowmanxxxxx.b().a(a.m);
         snowman.a(snowmanxxxxx);
      } else if (snowmanxx.a(snowman)) {
         if (snowmanxxx > -1) {
            List<pk> snowmanxxxxx = o.b(snowman, snowman[snowmanxxx], pk.class);
            String snowmanxxxxxx = snowman[snowmanxxx];
            snowman.a(n.a.c, snowmanxxxxx.size());

            for (pk snowmanxxxxxxx : snowmanxxxxx) {
               snowman[snowmanxxx] = snowmanxxxxxxx.aK().toString();
               if (this.a(snowman, snowman, snowmanxx, snowman)) {
                  snowmanxxxx++;
               }
            }

            snowman[snowmanxxx] = snowmanxxxxxx;
         } else {
            snowman.a(n.a.c, 1);
            if (this.a(snowman, snowman, snowmanxx, snowman)) {
               snowmanxxxx++;
            }
         }
      } else {
         fb snowmanxxxxx = new fb("commands.generic.permission");
         snowmanxxxxx.b().a(a.m);
         snowman.a(snowmanxxxxx);
      }

      snowman.a(n.a.a, snowmanxxxx);
      return snowmanxxxx;
   }

   protected boolean a(m var1, String[] var2, k var3, String var4) {
      try {
         snowman.a(snowman, snowman);
         return true;
      } catch (cf var7) {
         fb snowman = new fb("commands.generic.usage", new fb(var7.getMessage(), var7.a()));
         snowman.b().a(a.m);
         snowman.a(snowman);
      } catch (bz var8) {
         fb snowmanx = new fb(var8.getMessage(), var8.a());
         snowmanx.b().a(a.m);
         snowman.a(snowmanx);
      } catch (Throwable var9) {
         fb snowmanxx = new fb("commands.generic.exception");
         snowmanxx.b().a(a.m);
         snowman.a(snowmanxx);
         a.warn("Couldn't process command: '" + snowman + "'");
      }

      return false;
   }

   public k a(k var1) {
      this.b.put(snowman.c(), snowman);
      this.c.add(snowman);

      for (String snowman : snowman.b()) {
         k snowmanx = this.b.get(snowman);
         if (snowmanx == null || !snowmanx.c().equals(snowman)) {
            this.b.put(snowman, snowman);
         }
      }

      return snowman;
   }

   private static String[] a(String[] var0) {
      String[] snowman = new String[snowman.length - 1];
      System.arraycopy(snowman, 1, snowman, 0, snowman.length - 1);
      return snowman;
   }

   @Override
   public List<String> a(m var1, String var2, cj var3) {
      String[] snowman = snowman.split(" ", -1);
      String snowmanx = snowman[0];
      if (snowman.length == 1) {
         List<String> snowmanxx = Lists.newArrayList();

         for (Entry<String, k> snowmanxxx : this.b.entrySet()) {
            if (i.a(snowmanx, snowmanxxx.getKey()) && snowmanxxx.getValue().a(snowman)) {
               snowmanxx.add(snowmanxxx.getKey());
            }
         }

         return snowmanxx;
      } else {
         if (snowman.length > 1) {
            k snowmanxx = this.b.get(snowmanx);
            if (snowmanxx != null && snowmanxx.a(snowman)) {
               return snowmanxx.a(snowman, a(snowman), snowman);
            }
         }

         return null;
      }
   }

   @Override
   public List<k> a(m var1) {
      List<k> snowman = Lists.newArrayList();

      for (k snowmanx : this.c) {
         if (snowmanx.a(snowman)) {
            snowman.add(snowmanx);
         }
      }

      return snowman;
   }

   @Override
   public Map<String, k> a() {
      return this.b;
   }

   private int a(k var1, String[] var2) {
      if (snowman == null) {
         return -1;
      } else {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            if (snowman.b(snowman, snowman) && o.a(snowman[snowman])) {
               return snowman;
            }
         }

         return -1;
      }
   }
}
