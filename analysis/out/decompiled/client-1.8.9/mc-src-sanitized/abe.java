import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class abe {
   public static final String a = null;
   public static final String b = "-0+1-2-3&4-4+13";
   public static final String c = "+0-1-2-3&4-4+13";
   public static final String d = "-0-1+2-3&4-4+13";
   public static final String e = "-0+3-4+13";
   public static final String f = "+0-1+2-3&4-4+13";
   public static final String g = "+0-1-2+3&4-4+13";
   public static final String h = "+0+1-2-3&4-4+13";
   public static final String i = "-5+6-7";
   public static final String j = "+5-6-7";
   public static final String k = "+14&13-13";
   public static final String l = "-0+1+2-3+13&4-4";
   public static final String m = "+0-1+2+3+13&4-4";
   public static final String n = "+0+1-2+3&4-4+13";
   private static final Map<Integer, String> o = Maps.newHashMap();
   private static final Map<Integer, String> p = Maps.newHashMap();
   private static final Map<Integer, Integer> q = Maps.newHashMap();
   private static final String[] r = new String[]{
      "potion.prefix.mundane",
      "potion.prefix.uninteresting",
      "potion.prefix.bland",
      "potion.prefix.clear",
      "potion.prefix.milky",
      "potion.prefix.diffuse",
      "potion.prefix.artless",
      "potion.prefix.thin",
      "potion.prefix.awkward",
      "potion.prefix.flat",
      "potion.prefix.bulky",
      "potion.prefix.bungling",
      "potion.prefix.buttered",
      "potion.prefix.smooth",
      "potion.prefix.suave",
      "potion.prefix.debonair",
      "potion.prefix.thick",
      "potion.prefix.elegant",
      "potion.prefix.fancy",
      "potion.prefix.charming",
      "potion.prefix.dashing",
      "potion.prefix.refined",
      "potion.prefix.cordial",
      "potion.prefix.sparkling",
      "potion.prefix.potent",
      "potion.prefix.foul",
      "potion.prefix.odorless",
      "potion.prefix.rank",
      "potion.prefix.harsh",
      "potion.prefix.acrid",
      "potion.prefix.gross",
      "potion.prefix.stinky"
   };

   public static boolean a(int var0, int var1) {
      return (snowman & 1 << snowman) != 0;
   }

   private static int c(int var0, int var1) {
      return a(snowman, snowman) ? 1 : 0;
   }

   private static int d(int var0, int var1) {
      return a(snowman, snowman) ? 0 : 1;
   }

   public static int a(int var0) {
      return a(snowman, 5, 4, 3, 2, 1);
   }

   public static int a(Collection<pf> var0) {
      int snowman = 3694022;
      if (snowman != null && !snowman.isEmpty()) {
         float snowmanx = 0.0F;
         float snowmanxx = 0.0F;
         float snowmanxxx = 0.0F;
         float snowmanxxxx = 0.0F;

         for (pf snowmanxxxxx : snowman) {
            if (snowmanxxxxx.f()) {
               int snowmanxxxxxx = pe.a[snowmanxxxxx.a()].k();

               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx <= snowmanxxxxx.c(); snowmanxxxxxxx++) {
                  snowmanx += (snowmanxxxxxx >> 16 & 0xFF) / 255.0F;
                  snowmanxx += (snowmanxxxxxx >> 8 & 0xFF) / 255.0F;
                  snowmanxxx += (snowmanxxxxxx >> 0 & 0xFF) / 255.0F;
                  snowmanxxxx++;
               }
            }
         }

         if (snowmanxxxx == 0.0F) {
            return 0;
         } else {
            snowmanx = snowmanx / snowmanxxxx * 255.0F;
            snowmanxx = snowmanxx / snowmanxxxx * 255.0F;
            snowmanxxx = snowmanxxx / snowmanxxxx * 255.0F;
            return (int)snowmanx << 16 | (int)snowmanxx << 8 | (int)snowmanxxx;
         }
      } else {
         return snowman;
      }
   }

   public static boolean b(Collection<pf> var0) {
      for (pf snowman : snowman) {
         if (!snowman.e()) {
            return false;
         }
      }

      return true;
   }

   public static int a(int var0, boolean var1) {
      Integer snowman = nl.a(snowman);
      if (!snowman) {
         if (q.containsKey(snowman)) {
            return q.get(snowman);
         } else {
            int snowmanx = a(b(snowman, false));
            q.put(snowman, snowmanx);
            return snowmanx;
         }
      } else {
         return a(b(snowman, true));
      }
   }

   public static String c(int var0) {
      int snowman = a(snowman);
      return r[snowman];
   }

   private static int a(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, int var6) {
      int snowman = 0;
      if (snowman) {
         snowman = d(snowman, snowman);
      } else if (snowman != -1) {
         if (snowman == 0 && h(snowman) == snowman) {
            snowman = 1;
         } else if (snowman == 1 && h(snowman) > snowman) {
            snowman = 1;
         } else if (snowman == 2 && h(snowman) < snowman) {
            snowman = 1;
         }
      } else {
         snowman = c(snowman, snowman);
      }

      if (snowman) {
         snowman *= snowman;
      }

      if (snowman) {
         snowman *= -1;
      }

      return snowman;
   }

   private static int h(int var0) {
      int snowman;
      for (snowman = 0; snowman > 0; snowman++) {
         snowman &= snowman - 1;
      }

      return snowman;
   }

   private static int a(String var0, int var1, int var2, int var3) {
      if (snowman < snowman.length() && snowman >= 0 && snowman < snowman) {
         int snowman = snowman.indexOf(124, snowman);
         if (snowman >= 0 && snowman < snowman) {
            int snowmanx = a(snowman, snowman, snowman - 1, snowman);
            if (snowmanx > 0) {
               return snowmanx;
            } else {
               int snowmanxx = a(snowman, snowman + 1, snowman, snowman);
               return snowmanxx > 0 ? snowmanxx : 0;
            }
         } else {
            int snowmanx = snowman.indexOf(38, snowman);
            if (snowmanx >= 0 && snowmanx < snowman) {
               int snowmanxx = a(snowman, snowman, snowmanx - 1, snowman);
               if (snowmanxx <= 0) {
                  return 0;
               } else {
                  int snowmanxxx = a(snowman, snowmanx + 1, snowman, snowman);
                  if (snowmanxxx <= 0) {
                     return 0;
                  } else {
                     return snowmanxx > snowmanxxx ? snowmanxx : snowmanxxx;
                  }
               }
            } else {
               boolean snowmanxx = false;
               boolean snowmanxxx = false;
               boolean snowmanxxxx = false;
               boolean snowmanxxxxx = false;
               boolean snowmanxxxxxx = false;
               int snowmanxxxxxxx = -1;
               int snowmanxxxxxxxx = 0;
               int snowmanxxxxxxxxx = 0;
               int snowmanxxxxxxxxxx = 0;

               for (int snowmanxxxxxxxxxxx = snowman; snowmanxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxx++) {
                  char snowmanxxxxxxxxxxxx = snowman.charAt(snowmanxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxx >= '0' && snowmanxxxxxxxxxxxx <= '9') {
                     if (snowmanxx) {
                        snowmanxxxxxxxxx = snowmanxxxxxxxxxxxx - '0';
                        snowmanxxx = true;
                     } else {
                        snowmanxxxxxxxx *= 10;
                        snowmanxxxxxxxx += snowmanxxxxxxxxxxxx - '0';
                        snowmanxxxx = true;
                     }
                  } else if (snowmanxxxxxxxxxxxx == '*') {
                     snowmanxx = true;
                  } else if (snowmanxxxxxxxxxxxx == '!') {
                     if (snowmanxxxx) {
                        snowmanxxxxxxxxxx += a(snowmanxxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman);
                        snowmanxxxxx = false;
                        snowmanxxxxxx = false;
                        snowmanxx = false;
                        snowmanxxx = false;
                        snowmanxxxx = false;
                        snowmanxxxxxxxxx = 0;
                        snowmanxxxxxxxx = 0;
                        snowmanxxxxxxx = -1;
                     }

                     snowmanxxxxx = true;
                  } else if (snowmanxxxxxxxxxxxx == '-') {
                     if (snowmanxxxx) {
                        snowmanxxxxxxxxxx += a(snowmanxxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman);
                        snowmanxxxxx = false;
                        snowmanxxxxxx = false;
                        snowmanxx = false;
                        snowmanxxx = false;
                        snowmanxxxx = false;
                        snowmanxxxxxxxxx = 0;
                        snowmanxxxxxxxx = 0;
                        snowmanxxxxxxx = -1;
                     }

                     snowmanxxxxxx = true;
                  } else if (snowmanxxxxxxxxxxxx != '=' && snowmanxxxxxxxxxxxx != '<' && snowmanxxxxxxxxxxxx != '>') {
                     if (snowmanxxxxxxxxxxxx == '+' && snowmanxxxx) {
                        snowmanxxxxxxxxxx += a(snowmanxxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman);
                        snowmanxxxxx = false;
                        snowmanxxxxxx = false;
                        snowmanxx = false;
                        snowmanxxx = false;
                        snowmanxxxx = false;
                        snowmanxxxxxxxxx = 0;
                        snowmanxxxxxxxx = 0;
                        snowmanxxxxxxx = -1;
                     }
                  } else {
                     if (snowmanxxxx) {
                        snowmanxxxxxxxxxx += a(snowmanxxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman);
                        snowmanxxxxx = false;
                        snowmanxxxxxx = false;
                        snowmanxx = false;
                        snowmanxxx = false;
                        snowmanxxxx = false;
                        snowmanxxxxxxxxx = 0;
                        snowmanxxxxxxxx = 0;
                        snowmanxxxxxxx = -1;
                     }

                     if (snowmanxxxxxxxxxxxx == '=') {
                        snowmanxxxxxxx = 0;
                     } else if (snowmanxxxxxxxxxxxx == '<') {
                        snowmanxxxxxxx = 2;
                     } else if (snowmanxxxxxxxxxxxx == '>') {
                        snowmanxxxxxxx = 1;
                     }
                  }
               }

               if (snowmanxxxx) {
                  snowmanxxxxxxxxxx += a(snowmanxxxxx, snowmanxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman);
               }

               return snowmanxxxxxxxxxx;
            }
         }
      } else {
         return 0;
      }
   }

   public static List<pf> b(int var0, boolean var1) {
      List<pf> snowman = null;

      for (pe snowmanx : pe.a) {
         if (snowmanx != null && (!snowmanx.j() || snowman)) {
            String snowmanxx = o.get(snowmanx.d());
            if (snowmanxx != null) {
               int snowmanxxx = a(snowmanxx, 0, snowmanxx.length(), snowman);
               if (snowmanxxx > 0) {
                  int snowmanxxxx = 0;
                  String snowmanxxxxx = p.get(snowmanx.d());
                  if (snowmanxxxxx != null) {
                     snowmanxxxx = a(snowmanxxxxx, 0, snowmanxxxxx.length(), snowman);
                     if (snowmanxxxx < 0) {
                        snowmanxxxx = 0;
                     }
                  }

                  if (snowmanx.b()) {
                     snowmanxxx = 1;
                  } else {
                     snowmanxxx = 1200 * (snowmanxxx * 3 + (snowmanxxx - 1) * 2);
                     snowmanxxx >>= snowmanxxxx;
                     snowmanxxx = (int)Math.round(snowmanxxx * snowmanx.h());
                     if ((snowman & 16384) != 0) {
                        snowmanxxx = (int)Math.round(snowmanxxx * 0.75 + 0.5);
                     }
                  }

                  if (snowman == null) {
                     snowman = Lists.newArrayList();
                  }

                  pf snowmanxxxxxx = new pf(snowmanx.d(), snowmanxxx, snowmanxxxx);
                  if ((snowman & 16384) != 0) {
                     snowmanxxxxxx.a(true);
                  }

                  snowman.add(snowmanxxxxxx);
               }
            }
         }
      }

      return snowman;
   }

   private static int a(int var0, int var1, boolean var2, boolean var3, boolean var4) {
      if (snowman) {
         if (!a(snowman, snowman)) {
            return 0;
         }
      } else if (snowman) {
         snowman &= ~(1 << snowman);
      } else if (snowman) {
         if ((snowman & 1 << snowman) == 0) {
            snowman |= 1 << snowman;
         } else {
            snowman &= ~(1 << snowman);
         }
      } else {
         snowman |= 1 << snowman;
      }

      return snowman;
   }

   public static int a(int var0, String var1) {
      int snowman = 0;
      int snowmanx = snowman.length();
      boolean snowmanxx = false;
      boolean snowmanxxx = false;
      boolean snowmanxxxx = false;
      boolean snowmanxxxxx = false;
      int snowmanxxxxxx = 0;

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx < snowmanx; snowmanxxxxxxx++) {
         char snowmanxxxxxxxx = snowman.charAt(snowmanxxxxxxx);
         if (snowmanxxxxxxxx >= '0' && snowmanxxxxxxxx <= '9') {
            snowmanxxxxxx *= 10;
            snowmanxxxxxx += snowmanxxxxxxxx - '0';
            snowmanxx = true;
         } else if (snowmanxxxxxxxx == '!') {
            if (snowmanxx) {
               snowman = a(snowman, snowmanxxxxxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
               snowmanxxxxx = false;
               snowmanxxx = false;
               snowmanxxxx = false;
               snowmanxx = false;
               snowmanxxxxxx = 0;
            }

            snowmanxxx = true;
         } else if (snowmanxxxxxxxx == '-') {
            if (snowmanxx) {
               snowman = a(snowman, snowmanxxxxxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
               snowmanxxxxx = false;
               snowmanxxx = false;
               snowmanxxxx = false;
               snowmanxx = false;
               snowmanxxxxxx = 0;
            }

            snowmanxxxx = true;
         } else if (snowmanxxxxxxxx == '+') {
            if (snowmanxx) {
               snowman = a(snowman, snowmanxxxxxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
               snowmanxxxxx = false;
               snowmanxxx = false;
               snowmanxxxx = false;
               snowmanxx = false;
               snowmanxxxxxx = 0;
            }
         } else if (snowmanxxxxxxxx == '&') {
            if (snowmanxx) {
               snowman = a(snowman, snowmanxxxxxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
               snowmanxxxxx = false;
               snowmanxxx = false;
               snowmanxxxx = false;
               snowmanxx = false;
               snowmanxxxxxx = 0;
            }

            snowmanxxxxx = true;
         }
      }

      if (snowmanxx) {
         snowman = a(snowman, snowmanxxxxxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
      }

      return snowman & 32767;
   }

   public static int a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return (a(snowman, snowman) ? 16 : 0) | (a(snowman, snowman) ? 8 : 0) | (a(snowman, snowman) ? 4 : 0) | (a(snowman, snowman) ? 2 : 0) | (a(snowman, snowman) ? 1 : 0);
   }

   static {
      o.put(pe.l.d(), "0 & !1 & !2 & !3 & 0+6");
      o.put(pe.c.d(), "!0 & 1 & !2 & !3 & 1+6");
      o.put(pe.n.d(), "0 & 1 & !2 & !3 & 0+6");
      o.put(pe.h.d(), "0 & !1 & 2 & !3");
      o.put(pe.u.d(), "!0 & !1 & 2 & !3 & 2+6");
      o.put(pe.t.d(), "!0 & !1 & !2 & 3 & 3+6");
      o.put(pe.i.d(), "!0 & !1 & 2 & 3");
      o.put(pe.d.d(), "!0 & 1 & !2 & 3 & 3+6");
      o.put(pe.g.d(), "0 & !1 & !2 & 3 & 3+6");
      o.put(pe.r.d(), "!0 & 1 & 2 & !3 & 2+6");
      o.put(pe.p.d(), "!0 & 1 & 2 & 3 & 2+6");
      o.put(pe.o.d(), "0 & !1 & 2 & 3 & 2+6");
      o.put(pe.j.d(), "0 & 1 & !2 & 3 & 3+6");
      p.put(pe.c.d(), "5");
      p.put(pe.e.d(), "5");
      p.put(pe.g.d(), "5");
      p.put(pe.l.d(), "5");
      p.put(pe.i.d(), "5");
      p.put(pe.h.d(), "5");
      p.put(pe.m.d(), "5");
      p.put(pe.u.d(), "5");
      p.put(pe.j.d(), "5");
   }
}
