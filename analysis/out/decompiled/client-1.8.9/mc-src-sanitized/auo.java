import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class auo {
   private final Map<String, auk> a = Maps.newHashMap();
   private final Map<auu, List<auk>> b = Maps.newHashMap();
   private final Map<String, Map<auk, aum>> c = Maps.newHashMap();
   private final auk[] d = new auk[19];
   private final Map<String, aul> e = Maps.newHashMap();
   private final Map<String, aul> f = Maps.newHashMap();
   private static String[] g = null;

   public auk b(String var1) {
      return this.a.get(snowman);
   }

   public auk a(String var1, auu var2) {
      if (snowman.length() > 16) {
         throw new IllegalArgumentException("The objective name '" + snowman + "' is too long!");
      } else {
         auk snowman = this.b(snowman);
         if (snowman != null) {
            throw new IllegalArgumentException("An objective with the name '" + snowman + "' already exists!");
         } else {
            snowman = new auk(this, snowman, snowman);
            List<auk> snowmanx = this.b.get(snowman);
            if (snowmanx == null) {
               snowmanx = Lists.newArrayList();
               this.b.put(snowman, snowmanx);
            }

            snowmanx.add(snowman);
            this.a.put(snowman, snowman);
            this.a(snowman);
            return snowman;
         }
      }
   }

   public Collection<auk> a(auu var1) {
      Collection<auk> snowman = this.b.get(snowman);
      return snowman == null ? Lists.newArrayList() : Lists.newArrayList(snowman);
   }

   public boolean b(String var1, auk var2) {
      Map<auk, aum> snowman = this.c.get(snowman);
      if (snowman == null) {
         return false;
      } else {
         aum snowmanx = snowman.get(snowman);
         return snowmanx != null;
      }
   }

   public aum c(String var1, auk var2) {
      if (snowman.length() > 40) {
         throw new IllegalArgumentException("The player name '" + snowman + "' is too long!");
      } else {
         Map<auk, aum> snowman = this.c.get(snowman);
         if (snowman == null) {
            snowman = Maps.newHashMap();
            this.c.put(snowman, snowman);
         }

         aum snowmanx = snowman.get(snowman);
         if (snowmanx == null) {
            snowmanx = new aum(this, snowman, snowman);
            snowman.put(snowman, snowmanx);
         }

         return snowmanx;
      }
   }

   public Collection<aum> i(auk var1) {
      List<aum> snowman = Lists.newArrayList();

      for (Map<auk, aum> snowmanx : this.c.values()) {
         aum snowmanxx = snowmanx.get(snowman);
         if (snowmanxx != null) {
            snowman.add(snowmanxx);
         }
      }

      Collections.sort(snowman, aum.a);
      return snowman;
   }

   public Collection<auk> c() {
      return this.a.values();
   }

   public Collection<String> d() {
      return this.c.keySet();
   }

   public void d(String var1, auk var2) {
      if (snowman == null) {
         Map<auk, aum> snowman = this.c.remove(snowman);
         if (snowman != null) {
            this.a(snowman);
         }
      } else {
         Map<auk, aum> snowman = this.c.get(snowman);
         if (snowman != null) {
            aum snowmanx = snowman.remove(snowman);
            if (snowman.size() < 1) {
               Map<auk, aum> snowmanxx = this.c.remove(snowman);
               if (snowmanxx != null) {
                  this.a(snowman);
               }
            } else if (snowmanx != null) {
               this.a(snowman, snowman);
            }
         }
      }
   }

   public Collection<aum> e() {
      Collection<Map<auk, aum>> snowman = this.c.values();
      List<aum> snowmanx = Lists.newArrayList();

      for (Map<auk, aum> snowmanxx : snowman) {
         snowmanx.addAll(snowmanxx.values());
      }

      return snowmanx;
   }

   public Map<auk, aum> c(String var1) {
      Map<auk, aum> snowman = this.c.get(snowman);
      if (snowman == null) {
         snowman = Maps.newHashMap();
      }

      return snowman;
   }

   public void k(auk var1) {
      this.a.remove(snowman.b());

      for (int snowman = 0; snowman < 19; snowman++) {
         if (this.a(snowman) == snowman) {
            this.a(snowman, null);
         }
      }

      List<auk> snowmanx = this.b.get(snowman.c());
      if (snowmanx != null) {
         snowmanx.remove(snowman);
      }

      for (Map<auk, aum> snowmanxx : this.c.values()) {
         snowmanxx.remove(snowman);
      }

      this.c(snowman);
   }

   public void a(int var1, auk var2) {
      this.d[snowman] = snowman;
   }

   public auk a(int var1) {
      return this.d[snowman];
   }

   public aul d(String var1) {
      return this.e.get(snowman);
   }

   public aul e(String var1) {
      if (snowman.length() > 16) {
         throw new IllegalArgumentException("The team name '" + snowman + "' is too long!");
      } else {
         aul snowman = this.d(snowman);
         if (snowman != null) {
            throw new IllegalArgumentException("A team with the name '" + snowman + "' already exists!");
         } else {
            snowman = new aul(this, snowman);
            this.e.put(snowman, snowman);
            this.a(snowman);
            return snowman;
         }
      }
   }

   public void d(aul var1) {
      this.e.remove(snowman.b());

      for (String snowman : snowman.d()) {
         this.f.remove(snowman);
      }

      this.c(snowman);
   }

   public boolean a(String var1, String var2) {
      if (snowman.length() > 40) {
         throw new IllegalArgumentException("The player name '" + snowman + "' is too long!");
      } else if (!this.e.containsKey(snowman)) {
         return false;
      } else {
         aul snowman = this.d(snowman);
         if (this.h(snowman) != null) {
            this.f(snowman);
         }

         this.f.put(snowman, snowman);
         snowman.d().add(snowman);
         return true;
      }
   }

   public boolean f(String var1) {
      aul snowman = this.h(snowman);
      if (snowman != null) {
         this.a(snowman, snowman);
         return true;
      } else {
         return false;
      }
   }

   public void a(String var1, aul var2) {
      if (this.h(snowman) != snowman) {
         throw new IllegalStateException("Player is either on another team or not on any team. Cannot remove from team '" + snowman.b() + "'.");
      } else {
         this.f.remove(snowman);
         snowman.d().remove(snowman);
      }
   }

   public Collection<String> f() {
      return this.e.keySet();
   }

   public Collection<aul> g() {
      return this.e.values();
   }

   public aul h(String var1) {
      return this.f.get(snowman);
   }

   public void a(auk var1) {
   }

   public void b(auk var1) {
   }

   public void c(auk var1) {
   }

   public void a(aum var1) {
   }

   public void a(String var1) {
   }

   public void a(String var1, auk var2) {
   }

   public void a(aul var1) {
   }

   public void b(aul var1) {
   }

   public void c(aul var1) {
   }

   public static String b(int var0) {
      switch (snowman) {
         case 0:
            return "list";
         case 1:
            return "sidebar";
         case 2:
            return "belowName";
         default:
            if (snowman >= 3 && snowman <= 18) {
               a snowman = a.a(snowman - 3);
               if (snowman != null && snowman != a.v) {
                  return "sidebar.team." + snowman.e();
               }
            }

            return null;
      }
   }

   public static int i(String var0) {
      if (snowman.equalsIgnoreCase("list")) {
         return 0;
      } else if (snowman.equalsIgnoreCase("sidebar")) {
         return 1;
      } else if (snowman.equalsIgnoreCase("belowName")) {
         return 2;
      } else {
         if (snowman.startsWith("sidebar.team.")) {
            String snowman = snowman.substring("sidebar.team.".length());
            a snowmanx = a.b(snowman);
            if (snowmanx != null && snowmanx.b() >= 0) {
               return snowmanx.b() + 3;
            }
         }

         return -1;
      }
   }

   public static String[] h() {
      if (g == null) {
         g = new String[19];

         for (int snowman = 0; snowman < 19; snowman++) {
            g[snowman] = b(snowman);
         }
      }

      return g;
   }

   public void a(pk var1) {
      if (snowman != null && !(snowman instanceof wn) && !snowman.ai()) {
         String snowman = snowman.aK().toString();
         this.d(snowman, null);
         this.f(snowman);
      }
   }
}
