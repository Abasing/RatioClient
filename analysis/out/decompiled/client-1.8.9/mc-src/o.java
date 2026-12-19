import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.server.MinecraftServer;

public class o {
   private static final Pattern a = Pattern.compile("^@([pare])(?:\\[([\\w=,!-]*)\\])?$");
   private static final Pattern b = Pattern.compile("\\G([-!]?[\\w-]*)(?:$|,)");
   private static final Pattern c = Pattern.compile("\\G(\\w+)=([-!]?[\\w-]*)(?:$|,)");
   private static final Set<String> d = Sets.newHashSet(new String[]{"x", "y", "z", "dx", "dy", "dz", "rm", "r"});

   public static lf a(m var0, String var1) {
      return a(☃, ☃, lf.class);
   }

   public static <T extends pk> T a(m var0, String var1, Class<? extends T> var2) {
      List<T> ☃ = b(☃, ☃, ☃);
      return ☃.size() == 1 ? ☃.get(0) : null;
   }

   public static eu b(m var0, String var1) {
      List<pk> ☃ = b(☃, ☃, pk.class);
      if (☃.isEmpty()) {
         return null;
      } else {
         List<eu> ☃x = Lists.newArrayList();

         for (pk ☃xx : ☃) {
            ☃x.add(☃xx.f_());
         }

         return i.a(☃x);
      }
   }

   public static <T extends pk> List<T> b(m var0, String var1, Class<? extends T> var2) {
      Matcher ☃ = a.matcher(☃);
      if (☃.matches() && ☃.a(1, "@")) {
         Map<String, String> ☃x = c(☃.group(2));
         if (!b(☃, ☃x)) {
            return Collections.emptyList();
         } else {
            String ☃xx = ☃.group(1);
            cj ☃xxx = b(☃x, ☃.c());
            List<adm> ☃xxxx = a(☃, ☃x);
            List<T> ☃xxxxx = Lists.newArrayList();

            for (adm ☃xxxxxx : ☃xxxx) {
               if (☃xxxxxx != null) {
                  List<Predicate<pk>> ☃xxxxxxx = Lists.newArrayList();
                  ☃xxxxxxx.addAll(a(☃x, ☃xx));
                  ☃xxxxxxx.addAll(b(☃x));
                  ☃xxxxxxx.addAll(c(☃x));
                  ☃xxxxxxx.addAll(d(☃x));
                  ☃xxxxxxx.addAll(e(☃x));
                  ☃xxxxxxx.addAll(f(☃x));
                  ☃xxxxxxx.addAll(a(☃x, ☃xxx));
                  ☃xxxxxxx.addAll(g(☃x));
                  ☃xxxxx.addAll(a(☃x, ☃, ☃xxxxxxx, ☃xx, ☃xxxxxx, ☃xxx));
               }
            }

            return a(☃xxxxx, ☃x, ☃, ☃, ☃xx, ☃xxx);
         }
      } else {
         return Collections.emptyList();
      }
   }

   private static List<adm> a(m var0, Map<String, String> var1) {
      List<adm> ☃ = Lists.newArrayList();
      if (h(☃)) {
         ☃.add(☃.e());
      } else {
         Collections.addAll(☃, MinecraftServer.N().d);
      }

      return ☃;
   }

   private static <T extends pk> boolean b(m var0, Map<String, String> var1) {
      String ☃ = b(☃, "type");
      ☃ = ☃ != null && ☃.startsWith("!") ? ☃.substring(1) : ☃;
      if (☃ != null && !pm.b(☃)) {
         fb ☃x = new fb("commands.generic.entity.invalidType", ☃);
         ☃x.b().a(a.m);
         ☃.a(☃x);
         return false;
      } else {
         return true;
      }
   }

   private static List<Predicate<pk>> a(Map<String, String> var0, String var1) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final String ☃x = b(☃, "type");
      final boolean ☃xx = ☃x != null && ☃x.startsWith("!");
      if (☃xx) {
         ☃x = ☃x.substring(1);
      }

      boolean ☃xxx = !☃.equals("e");
      boolean ☃xxxx = ☃.equals("r") && ☃x != null;
      if ((☃x == null || !☃.equals("e")) && !☃xxxx) {
         if (☃xxx) {
            ☃.add(new Predicate<pk>() {
               public boolean a(pk var1) {
                  return ☃ instanceof wn;
               }
            });
         }
      } else {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               return pm.a(☃, ☃) != ☃;
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> b(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final int ☃x = a(☃, "lm", -1);
      final int ☃xx = a(☃, "l", -1);
      if (☃x > -1 || ☃xx > -1) {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(☃ instanceof lf)) {
                  return false;
               } else {
                  lf ☃xxx = (lf)☃;
                  return (☃ <= -1 || ☃xxx.bB >= ☃) && (☃ <= -1 || ☃xxx.bB <= ☃);
               }
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> c(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final int ☃x = a(☃, "m", adp.a.a.a());
      if (☃x != adp.a.a.a()) {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(☃ instanceof lf)) {
                  return false;
               } else {
                  lf ☃xx = (lf)☃;
                  return ☃xx.c.b().a() == ☃;
               }
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> d(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final String ☃x = b(☃, "team");
      final boolean ☃xx = ☃x != null && ☃x.startsWith("!");
      if (☃xx) {
         ☃x = ☃x.substring(1);
      }

      if (☃x != null) {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(☃ instanceof pr)) {
                  return false;
               } else {
                  pr ☃xxx = (pr)☃;
                  auq ☃x = ☃xxx.bO();
                  String ☃xx = ☃x == null ? "" : ☃x.b();
                  return ☃xx.equals(☃) != ☃;
               }
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> e(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final Map<String, Integer> ☃x = a(☃);
      if (☃x != null && ☃x.size() > 0) {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               auo ☃xx = MinecraftServer.N().a(0).Z();

               for (Entry<String, Integer> ☃x : ☃.entrySet()) {
                  String ☃xx = ☃x.getKey();
                  boolean ☃xxx = false;
                  if (☃xx.endsWith("_min") && ☃xx.length() > 4) {
                     ☃xxx = true;
                     ☃xx = ☃xx.substring(0, ☃xx.length() - 4);
                  }

                  auk ☃xxxx = ☃xx.b(☃xx);
                  if (☃xxxx == null) {
                     return false;
                  }

                  String ☃xxxxx = ☃ instanceof lf ? ☃.e_() : ☃.aK().toString();
                  if (!☃xx.b(☃xxxxx, ☃xxxx)) {
                     return false;
                  }

                  aum ☃xxxxxx = ☃xx.c(☃xxxxx, ☃xxxx);
                  int ☃xxxxxxx = ☃xxxxxx.c();
                  if (☃xxxxxxx < ☃x.getValue() && ☃xxx) {
                     return false;
                  }

                  if (☃xxxxxxx > ☃x.getValue() && !☃xxx) {
                     return false;
                  }
               }

               return true;
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> f(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final String ☃x = b(☃, "name");
      final boolean ☃xx = ☃x != null && ☃x.startsWith("!");
      if (☃xx) {
         ☃x = ☃x.substring(1);
      }

      if (☃x != null) {
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               return ☃.e_().equals(☃) != ☃;
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> a(Map<String, String> var0, final cj var1) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      final int ☃x = a(☃, "rm", -1);
      final int ☃xx = a(☃, "r", -1);
      if (☃ != null && (☃x >= 0 || ☃xx >= 0)) {
         final int ☃xxx = ☃x * ☃x;
         final int ☃xxxx = ☃xx * ☃xx;
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1x) {
               int ☃xxxxx = (int)☃.c(☃);
               return (☃ < 0 || ☃xxxxx >= ☃) && (☃ < 0 || ☃xxxxx <= ☃);
            }
         });
      }

      return ☃;
   }

   private static List<Predicate<pk>> g(Map<String, String> var0) {
      List<Predicate<pk>> ☃ = Lists.newArrayList();
      if (☃.containsKey("rym") || ☃.containsKey("ry")) {
         final int ☃x = a(a(☃, "rym", 0));
         final int ☃xx = a(a(☃, "ry", 359));
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               int ☃xxx = o.a((int)Math.floor(☃.y));
               return ☃ > ☃ ? ☃xxx >= ☃ || ☃xxx <= ☃ : ☃xxx >= ☃ && ☃xxx <= ☃;
            }
         });
      }

      if (☃.containsKey("rxm") || ☃.containsKey("rx")) {
         final int ☃x = a(a(☃, "rxm", 0));
         final int ☃xx = a(a(☃, "rx", 359));
         ☃.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               int ☃ = o.a((int)Math.floor(☃.z));
               return ☃ > ☃ ? ☃ >= ☃ || ☃ <= ☃ : ☃ >= ☃ && ☃ <= ☃;
            }
         });
      }

      return ☃;
   }

   private static <T extends pk> List<T> a(Map<String, String> var0, Class<? extends T> var1, List<Predicate<pk>> var2, String var3, adm var4, cj var5) {
      List<T> ☃ = Lists.newArrayList();
      String ☃x = b(☃, "type");
      ☃x = ☃x != null && ☃x.startsWith("!") ? ☃x.substring(1) : ☃x;
      boolean ☃xx = !☃.equals("e");
      boolean ☃xxx = ☃.equals("r") && ☃x != null;
      int ☃xxxx = a(☃, "dx", 0);
      int ☃xxxxx = a(☃, "dy", 0);
      int ☃xxxxxx = a(☃, "dz", 0);
      int ☃xxxxxxx = a(☃, "r", -1);
      Predicate<pk> ☃xxxxxxxx = Predicates.and(☃);
      Predicate<pk> ☃xxxxxxxxx = Predicates.and(po.a, ☃xxxxxxxx);
      if (☃ != null) {
         int ☃xxxxxxxxxx = ☃.j.size();
         int ☃xxxxxxxxxxx = ☃.f.size();
         boolean ☃xxxxxxxxxxxx = ☃xxxxxxxxxx < ☃xxxxxxxxxxx / 16;
         if (☃.containsKey("dx") || ☃.containsKey("dy") || ☃.containsKey("dz")) {
            final aug ☃xxxxxxxxxxxxx = a(☃, ☃xxxx, ☃xxxxx, ☃xxxxxx);
            if (☃xx && ☃xxxxxxxxxxxx && !☃xxx) {
               Predicate<pk> ☃xxxxxxxxxxxxxx = new Predicate<pk>() {
                  public boolean a(pk var1) {
                     return ☃.s < ☃.a || ☃.t < ☃.b || ☃.u < ☃.c ? false : !(☃.s >= ☃.d) && !(☃.t >= ☃.e) && !(☃.u >= ☃.f);
                  }
               };
               ☃.addAll(☃.b(☃, Predicates.and(☃xxxxxxxxx, ☃xxxxxxxxxxxxxx)));
            } else {
               ☃.addAll(☃.a(☃, ☃xxxxxxxxxxxxx, ☃xxxxxxxxx));
            }
         } else if (☃xxxxxxx >= 0) {
            aug ☃xxxxxxxxxxxxx = new aug(☃.n() - ☃xxxxxxx, ☃.o() - ☃xxxxxxx, ☃.p() - ☃xxxxxxx, ☃.n() + ☃xxxxxxx + 1, ☃.o() + ☃xxxxxxx + 1, ☃.p() + ☃xxxxxxx + 1);
            if (☃xx && ☃xxxxxxxxxxxx && !☃xxx) {
               ☃.addAll(☃.b(☃, ☃xxxxxxxxx));
            } else {
               ☃.addAll(☃.a(☃, ☃xxxxxxxxxxxxx, ☃xxxxxxxxx));
            }
         } else if (☃.equals("a")) {
            ☃.addAll(☃.b(☃, ☃xxxxxxxx));
         } else if (!☃.equals("p") && (!☃.equals("r") || ☃xxx)) {
            ☃.addAll(☃.a(☃, ☃xxxxxxxxx));
         } else {
            ☃.addAll(☃.b(☃, ☃xxxxxxxxx));
         }
      } else if (☃.equals("a")) {
         ☃.addAll(☃.b(☃, ☃xxxxxxxx));
      } else if (!☃.equals("p") && (!☃.equals("r") || ☃xxx)) {
         ☃.addAll(☃.a(☃, ☃xxxxxxxxx));
      } else {
         ☃.addAll(☃.b(☃, ☃xxxxxxxxx));
      }

      return ☃;
   }

   private static <T extends pk> List<T> a(List<T> var0, Map<String, String> var1, m var2, Class<? extends T> var3, String var4, final cj var5) {
      int ☃ = a(☃, "c", !☃.equals("a") && !☃.equals("e") ? 1 : 0);
      if (!☃.equals("p") && !☃.equals("a") && !☃.equals("e")) {
         if (☃.equals("r")) {
            Collections.shuffle(☃);
         }
      } else if (☃ != null) {
         Collections.sort(☃, new Comparator<pk>() {
            public int a(pk var1, pk var2x) {
               return ComparisonChain.start().compare(☃.b(☃), var2x.b(☃)).result();
            }
         });
      }

      pk ☃x = ☃.f();
      if (☃x != null && ☃.isAssignableFrom(☃x.getClass()) && ☃ == 1 && ☃.contains(☃x) && !"r".equals(☃)) {
         ☃ = Lists.newArrayList(new pk[]{☃x});
      }

      if (☃ != 0) {
         if (☃ < 0) {
            Collections.reverse(☃);
         }

         ☃ = ☃.subList(0, Math.min(Math.abs(☃), ☃.size()));
      }

      return ☃;
   }

   private static aug a(cj var0, int var1, int var2, int var3) {
      boolean ☃ = ☃ < 0;
      boolean ☃x = ☃ < 0;
      boolean ☃xx = ☃ < 0;
      int ☃xxx = ☃.n() + (☃ ? ☃ : 0);
      int ☃xxxx = ☃.o() + (☃x ? ☃ : 0);
      int ☃xxxxx = ☃.p() + (☃xx ? ☃ : 0);
      int ☃xxxxxx = ☃.n() + (☃ ? 0 : ☃) + 1;
      int ☃xxxxxxx = ☃.o() + (☃x ? 0 : ☃) + 1;
      int ☃xxxxxxxx = ☃.p() + (☃xx ? 0 : ☃) + 1;
      return new aug(☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
   }

   public static int a(int var0) {
      ☃ %= 360;
      if (☃ >= 160) {
         ☃ -= 360;
      }

      if (☃ < 0) {
         ☃ += 360;
      }

      return ☃;
   }

   private static cj b(Map<String, String> var0, cj var1) {
      return new cj(a(☃, "x", ☃.n()), a(☃, "y", ☃.o()), a(☃, "z", ☃.p()));
   }

   private static boolean h(Map<String, String> var0) {
      for (String ☃ : d) {
         if (☃.containsKey(☃)) {
            return true;
         }
      }

      return false;
   }

   private static int a(Map<String, String> var0, String var1, int var2) {
      return ☃.containsKey(☃) ? ns.a(☃.get(☃), ☃) : ☃;
   }

   private static String b(Map<String, String> var0, String var1) {
      return ☃.get(☃);
   }

   public static Map<String, Integer> a(Map<String, String> var0) {
      Map<String, Integer> ☃ = Maps.newHashMap();

      for (String ☃x : ☃.keySet()) {
         if (☃x.startsWith("score_") && ☃x.length() > "score_".length()) {
            ☃.put(☃x.substring("score_".length()), ns.a(☃.get(☃x), 1));
         }
      }

      return ☃;
   }

   public static boolean a(String var0) {
      Matcher ☃ = a.matcher(☃);
      if (!☃.matches()) {
         return false;
      } else {
         Map<String, String> ☃x = c(☃.group(2));
         String ☃xx = ☃.group(1);
         int ☃xxx = !"a".equals(☃xx) && !"e".equals(☃xx) ? 1 : 0;
         return a(☃x, "c", ☃xxx) != 1;
      }
   }

   public static boolean b(String var0) {
      return a.matcher(☃).matches();
   }

   private static Map<String, String> c(String var0) {
      Map<String, String> ☃ = Maps.newHashMap();
      if (☃ == null) {
         return ☃;
      } else {
         int ☃x = 0;
         int ☃xx = -1;

         for (Matcher ☃xxx = b.matcher(☃); ☃xxx.find(); ☃xx = ☃xxx.end()) {
            String ☃xxxx = null;
            switch (☃x++) {
               case 0:
                  ☃xxxx = "x";
                  break;
               case 1:
                  ☃xxxx = "y";
                  break;
               case 2:
                  ☃xxxx = "z";
                  break;
               case 3:
                  ☃xxxx = "r";
            }

            if (☃xxxx != null && ☃xxx.group(1).length() > 0) {
               ☃.put(☃xxxx, ☃xxx.group(1));
            }
         }

         if (☃xx < ☃.length()) {
            Matcher ☃xxx = c.matcher(☃xx == -1 ? ☃ : ☃.substring(☃xx));

            while (☃xxx.find()) {
               ☃.put(☃xxx.group(1), ☃xxx.group(2));
            }
         }

         return ☃;
      }
   }
}
