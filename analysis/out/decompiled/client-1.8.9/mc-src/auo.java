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
      return this.a.get(☃);
   }

   public auk a(String var1, auu var2) {
      if (☃.length() > 16) {
         throw new IllegalArgumentException("The objective name '" + ☃ + "' is too long!");
      } else {
         auk ☃ = this.b(☃);
         if (☃ != null) {
            throw new IllegalArgumentException("An objective with the name '" + ☃ + "' already exists!");
         } else {
            ☃ = new auk(this, ☃, ☃);
            List<auk> ☃x = this.b.get(☃);
            if (☃x == null) {
               ☃x = Lists.newArrayList();
               this.b.put(☃, ☃x);
            }

            ☃x.add(☃);
            this.a.put(☃, ☃);
            this.a(☃);
            return ☃;
         }
      }
   }

   public Collection<auk> a(auu var1) {
      Collection<auk> ☃ = this.b.get(☃);
      return ☃ == null ? Lists.newArrayList() : Lists.newArrayList(☃);
   }

   public boolean b(String var1, auk var2) {
      Map<auk, aum> ☃ = this.c.get(☃);
      if (☃ == null) {
         return false;
      } else {
         aum ☃x = ☃.get(☃);
         return ☃x != null;
      }
   }

   public aum c(String var1, auk var2) {
      if (☃.length() > 40) {
         throw new IllegalArgumentException("The player name '" + ☃ + "' is too long!");
      } else {
         Map<auk, aum> ☃ = this.c.get(☃);
         if (☃ == null) {
            ☃ = Maps.newHashMap();
            this.c.put(☃, ☃);
         }

         aum ☃x = ☃.get(☃);
         if (☃x == null) {
            ☃x = new aum(this, ☃, ☃);
            ☃.put(☃, ☃x);
         }

         return ☃x;
      }
   }

   public Collection<aum> i(auk var1) {
      List<aum> ☃ = Lists.newArrayList();

      for (Map<auk, aum> ☃x : this.c.values()) {
         aum ☃xx = ☃x.get(☃);
         if (☃xx != null) {
            ☃.add(☃xx);
         }
      }

      Collections.sort(☃, aum.a);
      return ☃;
   }

   public Collection<auk> c() {
      return this.a.values();
   }

   public Collection<String> d() {
      return this.c.keySet();
   }

   public void d(String var1, auk var2) {
      if (☃ == null) {
         Map<auk, aum> ☃ = this.c.remove(☃);
         if (☃ != null) {
            this.a(☃);
         }
      } else {
         Map<auk, aum> ☃ = this.c.get(☃);
         if (☃ != null) {
            aum ☃x = ☃.remove(☃);
            if (☃.size() < 1) {
               Map<auk, aum> ☃xx = this.c.remove(☃);
               if (☃xx != null) {
                  this.a(☃);
               }
            } else if (☃x != null) {
               this.a(☃, ☃);
            }
         }
      }
   }

   public Collection<aum> e() {
      Collection<Map<auk, aum>> ☃ = this.c.values();
      List<aum> ☃x = Lists.newArrayList();

      for (Map<auk, aum> ☃xx : ☃) {
         ☃x.addAll(☃xx.values());
      }

      return ☃x;
   }

   public Map<auk, aum> c(String var1) {
      Map<auk, aum> ☃ = this.c.get(☃);
      if (☃ == null) {
         ☃ = Maps.newHashMap();
      }

      return ☃;
   }

   public void k(auk var1) {
      this.a.remove(☃.b());

      for (int ☃ = 0; ☃ < 19; ☃++) {
         if (this.a(☃) == ☃) {
            this.a(☃, null);
         }
      }

      List<auk> ☃x = this.b.get(☃.c());
      if (☃x != null) {
         ☃x.remove(☃);
      }

      for (Map<auk, aum> ☃xx : this.c.values()) {
         ☃xx.remove(☃);
      }

      this.c(☃);
   }

   public void a(int var1, auk var2) {
      this.d[☃] = ☃;
   }

   public auk a(int var1) {
      return this.d[☃];
   }

   public aul d(String var1) {
      return this.e.get(☃);
   }

   public aul e(String var1) {
      if (☃.length() > 16) {
         throw new IllegalArgumentException("The team name '" + ☃ + "' is too long!");
      } else {
         aul ☃ = this.d(☃);
         if (☃ != null) {
            throw new IllegalArgumentException("A team with the name '" + ☃ + "' already exists!");
         } else {
            ☃ = new aul(this, ☃);
            this.e.put(☃, ☃);
            this.a(☃);
            return ☃;
         }
      }
   }

   public void d(aul var1) {
      this.e.remove(☃.b());

      for (String ☃ : ☃.d()) {
         this.f.remove(☃);
      }

      this.c(☃);
   }

   public boolean a(String var1, String var2) {
      if (☃.length() > 40) {
         throw new IllegalArgumentException("The player name '" + ☃ + "' is too long!");
      } else if (!this.e.containsKey(☃)) {
         return false;
      } else {
         aul ☃ = this.d(☃);
         if (this.h(☃) != null) {
            this.f(☃);
         }

         this.f.put(☃, ☃);
         ☃.d().add(☃);
         return true;
      }
   }

   public boolean f(String var1) {
      aul ☃ = this.h(☃);
      if (☃ != null) {
         this.a(☃, ☃);
         return true;
      } else {
         return false;
      }
   }

   public void a(String var1, aul var2) {
      if (this.h(☃) != ☃) {
         throw new IllegalStateException("Player is either on another team or not on any team. Cannot remove from team '" + ☃.b() + "'.");
      } else {
         this.f.remove(☃);
         ☃.d().remove(☃);
      }
   }

   public Collection<String> f() {
      return this.e.keySet();
   }

   public Collection<aul> g() {
      return this.e.values();
   }

   public aul h(String var1) {
      return this.f.get(☃);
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
      switch (☃) {
         case 0:
            return "list";
         case 1:
            return "sidebar";
         case 2:
            return "belowName";
         default:
            if (☃ >= 3 && ☃ <= 18) {
               a ☃ = a.a(☃ - 3);
               if (☃ != null && ☃ != a.v) {
                  return "sidebar.team." + ☃.e();
               }
            }

            return null;
      }
   }

   public static int i(String var0) {
      if (☃.equalsIgnoreCase("list")) {
         return 0;
      } else if (☃.equalsIgnoreCase("sidebar")) {
         return 1;
      } else if (☃.equalsIgnoreCase("belowName")) {
         return 2;
      } else {
         if (☃.startsWith("sidebar.team.")) {
            String ☃ = ☃.substring("sidebar.team.".length());
            a ☃x = a.b(☃);
            if (☃x != null && ☃x.b() >= 0) {
               return ☃x.b() + 3;
            }
         }

         return -1;
      }
   }

   public static String[] h() {
      if (g == null) {
         g = new String[19];

         for (int ☃ = 0; ☃ < 19; ☃++) {
            g[☃] = b(☃);
         }
      }

      return g;
   }

   public void a(pk var1) {
      if (☃ != null && !(☃ instanceof wn) && !☃.ai()) {
         String ☃ = ☃.aK().toString();
         this.d(☃, null);
         this.f(☃);
      }
   }
}
