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
      return a(snowman, snowman, lf.class);
   }

   public static <T extends pk> T a(m var0, String var1, Class<? extends T> var2) {
      List<T> snowman = b(snowman, snowman, snowman);
      return snowman.size() == 1 ? snowman.get(0) : null;
   }

   public static eu b(m var0, String var1) {
      List<pk> snowman = b(snowman, snowman, pk.class);
      if (snowman.isEmpty()) {
         return null;
      } else {
         List<eu> snowmanx = Lists.newArrayList();

         for (pk snowmanxx : snowman) {
            snowmanx.add(snowmanxx.f_());
         }

         return i.a(snowmanx);
      }
   }

   public static <T extends pk> List<T> b(m var0, String var1, Class<? extends T> var2) {
      Matcher snowman = a.matcher(snowman);
      if (snowman.matches() && snowman.a(1, "@")) {
         Map<String, String> snowmanx = c(snowman.group(2));
         if (!b(snowman, snowmanx)) {
            return Collections.emptyList();
         } else {
            String snowmanxx = snowman.group(1);
            cj snowmanxxx = b(snowmanx, snowman.c());
            List<adm> snowmanxxxx = a(snowman, snowmanx);
            List<T> snowmanxxxxx = Lists.newArrayList();

            for (adm snowmanxxxxxx : snowmanxxxx) {
               if (snowmanxxxxxx != null) {
                  List<Predicate<pk>> snowmanxxxxxxx = Lists.newArrayList();
                  snowmanxxxxxxx.addAll(a(snowmanx, snowmanxx));
                  snowmanxxxxxxx.addAll(b(snowmanx));
                  snowmanxxxxxxx.addAll(c(snowmanx));
                  snowmanxxxxxxx.addAll(d(snowmanx));
                  snowmanxxxxxxx.addAll(e(snowmanx));
                  snowmanxxxxxxx.addAll(f(snowmanx));
                  snowmanxxxxxxx.addAll(a(snowmanx, snowmanxxx));
                  snowmanxxxxxxx.addAll(g(snowmanx));
                  snowmanxxxxx.addAll(a(snowmanx, snowman, snowmanxxxxxxx, snowmanxx, snowmanxxxxxx, snowmanxxx));
               }
            }

            return a(snowmanxxxxx, snowmanx, snowman, snowman, snowmanxx, snowmanxxx);
         }
      } else {
         return Collections.emptyList();
      }
   }

   private static List<adm> a(m var0, Map<String, String> var1) {
      List<adm> snowman = Lists.newArrayList();
      if (h(snowman)) {
         snowman.add(snowman.e());
      } else {
         Collections.addAll(snowman, MinecraftServer.N().d);
      }

      return snowman;
   }

   private static <T extends pk> boolean b(m var0, Map<String, String> var1) {
      String snowman = b(snowman, "type");
      snowman = snowman != null && snowman.startsWith("!") ? snowman.substring(1) : snowman;
      if (snowman != null && !pm.b(snowman)) {
         fb snowmanx = new fb("commands.generic.entity.invalidType", snowman);
         snowmanx.b().a(a.m);
         snowman.a(snowmanx);
         return false;
      } else {
         return true;
      }
   }

   private static List<Predicate<pk>> a(Map<String, String> var0, String var1) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final String snowmanx = b(snowman, "type");
      final boolean snowmanxx = snowmanx != null && snowmanx.startsWith("!");
      if (snowmanxx) {
         snowmanx = snowmanx.substring(1);
      }

      boolean snowmanxxx = !snowman.equals("e");
      boolean snowmanxxxx = snowman.equals("r") && snowmanx != null;
      if ((snowmanx == null || !snowman.equals("e")) && !snowmanxxxx) {
         if (snowmanxxx) {
            snowman.add(new Predicate<pk>() {
               public boolean a(pk var1) {
                  return snowman instanceof wn;
               }
            });
         }
      } else {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               return pm.a(snowman, snowman) != snowman;
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> b(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final int snowmanx = a(snowman, "lm", -1);
      final int snowmanxx = a(snowman, "l", -1);
      if (snowmanx > -1 || snowmanxx > -1) {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(snowman instanceof lf)) {
                  return false;
               } else {
                  lf snowmanxxx = (lf)snowman;
                  return (snowman <= -1 || snowmanxxx.bB >= snowman) && (snowman <= -1 || snowmanxxx.bB <= snowman);
               }
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> c(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final int snowmanx = a(snowman, "m", adp.a.a.a());
      if (snowmanx != adp.a.a.a()) {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(snowman instanceof lf)) {
                  return false;
               } else {
                  lf snowmanxx = (lf)snowman;
                  return snowmanxx.c.b().a() == snowman;
               }
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> d(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final String snowmanx = b(snowman, "team");
      final boolean snowmanxx = snowmanx != null && snowmanx.startsWith("!");
      if (snowmanxx) {
         snowmanx = snowmanx.substring(1);
      }

      if (snowmanx != null) {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               if (!(snowman instanceof pr)) {
                  return false;
               } else {
                  pr snowmanxxx = (pr)snowman;
                  auq snowmanx = snowmanxxx.bO();
                  String snowmanxx = snowmanx == null ? "" : snowmanx.b();
                  return snowmanxx.equals(snowman) != snowman;
               }
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> e(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final Map<String, Integer> snowmanx = a(snowman);
      if (snowmanx != null && snowmanx.size() > 0) {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               auo snowmanxx = MinecraftServer.N().a(0).Z();

               for (Entry<String, Integer> snowmanx : snowman.entrySet()) {
                  String snowmanxx = snowmanx.getKey();
                  boolean snowmanxxx = false;
                  if (snowmanxx.endsWith("_min") && snowmanxx.length() > 4) {
                     snowmanxxx = true;
                     snowmanxx = snowmanxx.substring(0, snowmanxx.length() - 4);
                  }

                  auk snowmanxxxx = snowmanxx.b(snowmanxx);
                  if (snowmanxxxx == null) {
                     return false;
                  }

                  String snowmanxxxxx = snowman instanceof lf ? snowman.e_() : snowman.aK().toString();
                  if (!snowmanxx.b(snowmanxxxxx, snowmanxxxx)) {
                     return false;
                  }

                  aum snowmanxxxxxx = snowmanxx.c(snowmanxxxxx, snowmanxxxx);
                  int snowmanxxxxxxx = snowmanxxxxxx.c();
                  if (snowmanxxxxxxx < snowmanx.getValue() && snowmanxxx) {
                     return false;
                  }

                  if (snowmanxxxxxxx > snowmanx.getValue() && !snowmanxxx) {
                     return false;
                  }
               }

               return true;
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> f(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final String snowmanx = b(snowman, "name");
      final boolean snowmanxx = snowmanx != null && snowmanx.startsWith("!");
      if (snowmanxx) {
         snowmanx = snowmanx.substring(1);
      }

      if (snowmanx != null) {
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               return snowman.e_().equals(snowman) != snowman;
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> a(Map<String, String> var0, final cj var1) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      final int snowmanx = a(snowman, "rm", -1);
      final int snowmanxx = a(snowman, "r", -1);
      if (snowman != null && (snowmanx >= 0 || snowmanxx >= 0)) {
         final int snowmanxxx = snowmanx * snowmanx;
         final int snowmanxxxx = snowmanxx * snowmanxx;
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1x) {
               int snowmanxxxxx = (int)snowman.c(snowman);
               return (snowman < 0 || snowmanxxxxx >= snowman) && (snowman < 0 || snowmanxxxxx <= snowman);
            }
         });
      }

      return snowman;
   }

   private static List<Predicate<pk>> g(Map<String, String> var0) {
      List<Predicate<pk>> snowman = Lists.newArrayList();
      if (snowman.containsKey("rym") || snowman.containsKey("ry")) {
         final int snowmanx = a(a(snowman, "rym", 0));
         final int snowmanxx = a(a(snowman, "ry", 359));
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               int snowmanxxx = o.a((int)Math.floor(snowman.y));
               return snowman > snowman ? snowmanxxx >= snowman || snowmanxxx <= snowman : snowmanxxx >= snowman && snowmanxxx <= snowman;
            }
         });
      }

      if (snowman.containsKey("rxm") || snowman.containsKey("rx")) {
         final int snowmanx = a(a(snowman, "rxm", 0));
         final int snowmanxx = a(a(snowman, "rx", 359));
         snowman.add(new Predicate<pk>() {
            public boolean a(pk var1) {
               int snowman = o.a((int)Math.floor(snowman.z));
               return snowman > snowman ? snowman >= snowman || snowman <= snowman : snowman >= snowman && snowman <= snowman;
            }
         });
      }

      return snowman;
   }

   private static <T extends pk> List<T> a(Map<String, String> var0, Class<? extends T> var1, List<Predicate<pk>> var2, String var3, adm var4, cj var5) {
      List<T> snowman = Lists.newArrayList();
      String snowmanx = b(snowman, "type");
      snowmanx = snowmanx != null && snowmanx.startsWith("!") ? snowmanx.substring(1) : snowmanx;
      boolean snowmanxx = !snowman.equals("e");
      boolean snowmanxxx = snowman.equals("r") && snowmanx != null;
      int snowmanxxxx = a(snowman, "dx", 0);
      int snowmanxxxxx = a(snowman, "dy", 0);
      int snowmanxxxxxx = a(snowman, "dz", 0);
      int snowmanxxxxxxx = a(snowman, "r", -1);
      Predicate<pk> snowmanxxxxxxxx = Predicates.and(snowman);
      Predicate<pk> snowmanxxxxxxxxx = Predicates.and(po.a, snowmanxxxxxxxx);
      if (snowman != null) {
         int snowmanxxxxxxxxxx = snowman.j.size();
         int snowmanxxxxxxxxxxx = snowman.f.size();
         boolean snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx < snowmanxxxxxxxxxxx / 16;
         if (snowman.containsKey("dx") || snowman.containsKey("dy") || snowman.containsKey("dz")) {
            final aug snowmanxxxxxxxxxxxxx = a(snowman, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
            if (snowmanxx && snowmanxxxxxxxxxxxx && !snowmanxxx) {
               Predicate<pk> snowmanxxxxxxxxxxxxxx = new Predicate<pk>() {
                  public boolean a(pk var1) {
                     return snowman.s < snowman.a || snowman.t < snowman.b || snowman.u < snowman.c ? false : !(snowman.s >= snowman.d) && !(snowman.t >= snowman.e) && !(snowman.u >= snowman.f);
                  }
               };
               snowman.addAll(snowman.b(snowman, Predicates.and(snowmanxxxxxxxxx, snowmanxxxxxxxxxxxxxx)));
            } else {
               snowman.addAll(snowman.a(snowman, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxx));
            }
         } else if (snowmanxxxxxxx >= 0) {
            aug snowmanxxxxxxxxxxxxx = new aug(snowman.n() - snowmanxxxxxxx, snowman.o() - snowmanxxxxxxx, snowman.p() - snowmanxxxxxxx, snowman.n() + snowmanxxxxxxx + 1, snowman.o() + snowmanxxxxxxx + 1, snowman.p() + snowmanxxxxxxx + 1);
            if (snowmanxx && snowmanxxxxxxxxxxxx && !snowmanxxx) {
               snowman.addAll(snowman.b(snowman, snowmanxxxxxxxxx));
            } else {
               snowman.addAll(snowman.a(snowman, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxx));
            }
         } else if (snowman.equals("a")) {
            snowman.addAll(snowman.b(snowman, snowmanxxxxxxxx));
         } else if (!snowman.equals("p") && (!snowman.equals("r") || snowmanxxx)) {
            snowman.addAll(snowman.a(snowman, snowmanxxxxxxxxx));
         } else {
            snowman.addAll(snowman.b(snowman, snowmanxxxxxxxxx));
         }
      } else if (snowman.equals("a")) {
         snowman.addAll(snowman.b(snowman, snowmanxxxxxxxx));
      } else if (!snowman.equals("p") && (!snowman.equals("r") || snowmanxxx)) {
         snowman.addAll(snowman.a(snowman, snowmanxxxxxxxxx));
      } else {
         snowman.addAll(snowman.b(snowman, snowmanxxxxxxxxx));
      }

      return snowman;
   }

   private static <T extends pk> List<T> a(List<T> var0, Map<String, String> var1, m var2, Class<? extends T> var3, String var4, final cj var5) {
      int snowman = a(snowman, "c", !snowman.equals("a") && !snowman.equals("e") ? 1 : 0);
      if (!snowman.equals("p") && !snowman.equals("a") && !snowman.equals("e")) {
         if (snowman.equals("r")) {
            Collections.shuffle(snowman);
         }
      } else if (snowman != null) {
         Collections.sort(snowman, new Comparator<pk>() {
            public int a(pk var1, pk var2x) {
               return ComparisonChain.start().compare(snowman.b(snowman), var2x.b(snowman)).result();
            }
         });
      }

      pk snowmanx = snowman.f();
      if (snowmanx != null && snowman.isAssignableFrom(snowmanx.getClass()) && snowman == 1 && snowman.contains(snowmanx) && !"r".equals(snowman)) {
         snowman = Lists.newArrayList(new pk[]{snowmanx});
      }

      if (snowman != 0) {
         if (snowman < 0) {
            Collections.reverse(snowman);
         }

         snowman = snowman.subList(0, Math.min(Math.abs(snowman), snowman.size()));
      }

      return snowman;
   }

   private static aug a(cj var0, int var1, int var2, int var3) {
      boolean snowman = snowman < 0;
      boolean snowmanx = snowman < 0;
      boolean snowmanxx = snowman < 0;
      int snowmanxxx = snowman.n() + (snowman ? snowman : 0);
      int snowmanxxxx = snowman.o() + (snowmanx ? snowman : 0);
      int snowmanxxxxx = snowman.p() + (snowmanxx ? snowman : 0);
      int snowmanxxxxxx = snowman.n() + (snowman ? 0 : snowman) + 1;
      int snowmanxxxxxxx = snowman.o() + (snowmanx ? 0 : snowman) + 1;
      int snowmanxxxxxxxx = snowman.p() + (snowmanxx ? 0 : snowman) + 1;
      return new aug(snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
   }

   public static int a(int var0) {
      snowman %= 360;
      if (snowman >= 160) {
         snowman -= 360;
      }

      if (snowman < 0) {
         snowman += 360;
      }

      return snowman;
   }

   private static cj b(Map<String, String> var0, cj var1) {
      return new cj(a(snowman, "x", snowman.n()), a(snowman, "y", snowman.o()), a(snowman, "z", snowman.p()));
   }

   private static boolean h(Map<String, String> var0) {
      for (String snowman : d) {
         if (snowman.containsKey(snowman)) {
            return true;
         }
      }

      return false;
   }

   private static int a(Map<String, String> var0, String var1, int var2) {
      return snowman.containsKey(snowman) ? ns.a(snowman.get(snowman), snowman) : snowman;
   }

   private static String b(Map<String, String> var0, String var1) {
      return snowman.get(snowman);
   }

   public static Map<String, Integer> a(Map<String, String> var0) {
      Map<String, Integer> snowman = Maps.newHashMap();

      for (String snowmanx : snowman.keySet()) {
         if (snowmanx.startsWith("score_") && snowmanx.length() > "score_".length()) {
            snowman.put(snowmanx.substring("score_".length()), ns.a(snowman.get(snowmanx), 1));
         }
      }

      return snowman;
   }

   public static boolean a(String var0) {
      Matcher snowman = a.matcher(snowman);
      if (!snowman.matches()) {
         return false;
      } else {
         Map<String, String> snowmanx = c(snowman.group(2));
         String snowmanxx = snowman.group(1);
         int snowmanxxx = !"a".equals(snowmanxx) && !"e".equals(snowmanxx) ? 1 : 0;
         return a(snowmanx, "c", snowmanxxx) != 1;
      }
   }

   public static boolean b(String var0) {
      return a.matcher(snowman).matches();
   }

   private static Map<String, String> c(String var0) {
      Map<String, String> snowman = Maps.newHashMap();
      if (snowman == null) {
         return snowman;
      } else {
         int snowmanx = 0;
         int snowmanxx = -1;

         for (Matcher snowmanxxx = b.matcher(snowman); snowmanxxx.find(); snowmanxx = snowmanxxx.end()) {
            String snowmanxxxx = null;
            switch (snowmanx++) {
               case 0:
                  snowmanxxxx = "x";
                  break;
               case 1:
                  snowmanxxxx = "y";
                  break;
               case 2:
                  snowmanxxxx = "z";
                  break;
               case 3:
                  snowmanxxxx = "r";
            }

            if (snowmanxxxx != null && snowmanxxx.group(1).length() > 0) {
               snowman.put(snowmanxxxx, snowmanxxx.group(1));
            }
         }

         if (snowmanxx < snowman.length()) {
            Matcher snowmanxxx = c.matcher(snowmanxx == -1 ? snowman : snowman.substring(snowmanxx));

            while (snowmanxxx.find()) {
               snowman.put(snowmanxxx.group(1), snowmanxxx.group(2));
            }
         }

         return snowman;
      }
   }
}
