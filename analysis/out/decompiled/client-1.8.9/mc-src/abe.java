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
      return (☃ & 1 << ☃) != 0;
   }

   private static int c(int var0, int var1) {
      return a(☃, ☃) ? 1 : 0;
   }

   private static int d(int var0, int var1) {
      return a(☃, ☃) ? 0 : 1;
   }

   public static int a(int var0) {
      return a(☃, 5, 4, 3, 2, 1);
   }

   public static int a(Collection<pf> var0) {
      int ☃ = 3694022;
      if (☃ != null && !☃.isEmpty()) {
         float ☃x = 0.0F;
         float ☃xx = 0.0F;
         float ☃xxx = 0.0F;
         float ☃xxxx = 0.0F;

         for (pf ☃xxxxx : ☃) {
            if (☃xxxxx.f()) {
               int ☃xxxxxx = pe.a[☃xxxxx.a()].k();

               for (int ☃xxxxxxx = 0; ☃xxxxxxx <= ☃xxxxx.c(); ☃xxxxxxx++) {
                  ☃x += (☃xxxxxx >> 16 & 0xFF) / 255.0F;
                  ☃xx += (☃xxxxxx >> 8 & 0xFF) / 255.0F;
                  ☃xxx += (☃xxxxxx >> 0 & 0xFF) / 255.0F;
                  ☃xxxx++;
               }
            }
         }

         if (☃xxxx == 0.0F) {
            return 0;
         } else {
            ☃x = ☃x / ☃xxxx * 255.0F;
            ☃xx = ☃xx / ☃xxxx * 255.0F;
            ☃xxx = ☃xxx / ☃xxxx * 255.0F;
            return (int)☃x << 16 | (int)☃xx << 8 | (int)☃xxx;
         }
      } else {
         return ☃;
      }
   }

   public static boolean b(Collection<pf> var0) {
      for (pf ☃ : ☃) {
         if (!☃.e()) {
            return false;
         }
      }

      return true;
   }

   public static int a(int var0, boolean var1) {
      Integer ☃ = nl.a(☃);
      if (!☃) {
         if (q.containsKey(☃)) {
            return q.get(☃);
         } else {
            int ☃x = a(b(☃, false));
            q.put(☃, ☃x);
            return ☃x;
         }
      } else {
         return a(b(☃, true));
      }
   }

   public static String c(int var0) {
      int ☃ = a(☃);
      return r[☃];
   }

   private static int a(boolean var0, boolean var1, boolean var2, int var3, int var4, int var5, int var6) {
      int ☃ = 0;
      if (☃) {
         ☃ = d(☃, ☃);
      } else if (☃ != -1) {
         if (☃ == 0 && h(☃) == ☃) {
            ☃ = 1;
         } else if (☃ == 1 && h(☃) > ☃) {
            ☃ = 1;
         } else if (☃ == 2 && h(☃) < ☃) {
            ☃ = 1;
         }
      } else {
         ☃ = c(☃, ☃);
      }

      if (☃) {
         ☃ *= ☃;
      }

      if (☃) {
         ☃ *= -1;
      }

      return ☃;
   }

   private static int h(int var0) {
      int ☃;
      for (☃ = 0; ☃ > 0; ☃++) {
         ☃ &= ☃ - 1;
      }

      return ☃;
   }

   private static int a(String var0, int var1, int var2, int var3) {
      if (☃ < ☃.length() && ☃ >= 0 && ☃ < ☃) {
         int ☃ = ☃.indexOf(124, ☃);
         if (☃ >= 0 && ☃ < ☃) {
            int ☃x = a(☃, ☃, ☃ - 1, ☃);
            if (☃x > 0) {
               return ☃x;
            } else {
               int ☃xx = a(☃, ☃ + 1, ☃, ☃);
               return ☃xx > 0 ? ☃xx : 0;
            }
         } else {
            int ☃x = ☃.indexOf(38, ☃);
            if (☃x >= 0 && ☃x < ☃) {
               int ☃xx = a(☃, ☃, ☃x - 1, ☃);
               if (☃xx <= 0) {
                  return 0;
               } else {
                  int ☃xxx = a(☃, ☃x + 1, ☃, ☃);
                  if (☃xxx <= 0) {
                     return 0;
                  } else {
                     return ☃xx > ☃xxx ? ☃xx : ☃xxx;
                  }
               }
            } else {
               boolean ☃xx = false;
               boolean ☃xxx = false;
               boolean ☃xxxx = false;
               boolean ☃xxxxx = false;
               boolean ☃xxxxxx = false;
               int ☃xxxxxxx = -1;
               int ☃xxxxxxxx = 0;
               int ☃xxxxxxxxx = 0;
               int ☃xxxxxxxxxx = 0;

               for (int ☃xxxxxxxxxxx = ☃; ☃xxxxxxxxxxx < ☃; ☃xxxxxxxxxxx++) {
                  char ☃xxxxxxxxxxxx = ☃.charAt(☃xxxxxxxxxxx);
                  if (☃xxxxxxxxxxxx >= '0' && ☃xxxxxxxxxxxx <= '9') {
                     if (☃xx) {
                        ☃xxxxxxxxx = ☃xxxxxxxxxxxx - '0';
                        ☃xxx = true;
                     } else {
                        ☃xxxxxxxx *= 10;
                        ☃xxxxxxxx += ☃xxxxxxxxxxxx - '0';
                        ☃xxxx = true;
                     }
                  } else if (☃xxxxxxxxxxxx == '*') {
                     ☃xx = true;
                  } else if (☃xxxxxxxxxxxx == '!') {
                     if (☃xxxx) {
                        ☃xxxxxxxxxx += a(☃xxxxx, ☃xxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃);
                        ☃xxxxx = false;
                        ☃xxxxxx = false;
                        ☃xx = false;
                        ☃xxx = false;
                        ☃xxxx = false;
                        ☃xxxxxxxxx = 0;
                        ☃xxxxxxxx = 0;
                        ☃xxxxxxx = -1;
                     }

                     ☃xxxxx = true;
                  } else if (☃xxxxxxxxxxxx == '-') {
                     if (☃xxxx) {
                        ☃xxxxxxxxxx += a(☃xxxxx, ☃xxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃);
                        ☃xxxxx = false;
                        ☃xxxxxx = false;
                        ☃xx = false;
                        ☃xxx = false;
                        ☃xxxx = false;
                        ☃xxxxxxxxx = 0;
                        ☃xxxxxxxx = 0;
                        ☃xxxxxxx = -1;
                     }

                     ☃xxxxxx = true;
                  } else if (☃xxxxxxxxxxxx != '=' && ☃xxxxxxxxxxxx != '<' && ☃xxxxxxxxxxxx != '>') {
                     if (☃xxxxxxxxxxxx == '+' && ☃xxxx) {
                        ☃xxxxxxxxxx += a(☃xxxxx, ☃xxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃);
                        ☃xxxxx = false;
                        ☃xxxxxx = false;
                        ☃xx = false;
                        ☃xxx = false;
                        ☃xxxx = false;
                        ☃xxxxxxxxx = 0;
                        ☃xxxxxxxx = 0;
                        ☃xxxxxxx = -1;
                     }
                  } else {
                     if (☃xxxx) {
                        ☃xxxxxxxxxx += a(☃xxxxx, ☃xxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃);
                        ☃xxxxx = false;
                        ☃xxxxxx = false;
                        ☃xx = false;
                        ☃xxx = false;
                        ☃xxxx = false;
                        ☃xxxxxxxxx = 0;
                        ☃xxxxxxxx = 0;
                        ☃xxxxxxx = -1;
                     }

                     if (☃xxxxxxxxxxxx == '=') {
                        ☃xxxxxxx = 0;
                     } else if (☃xxxxxxxxxxxx == '<') {
                        ☃xxxxxxx = 2;
                     } else if (☃xxxxxxxxxxxx == '>') {
                        ☃xxxxxxx = 1;
                     }
                  }
               }

               if (☃xxxx) {
                  ☃xxxxxxxxxx += a(☃xxxxx, ☃xxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃);
               }

               return ☃xxxxxxxxxx;
            }
         }
      } else {
         return 0;
      }
   }

   public static List<pf> b(int var0, boolean var1) {
      List<pf> ☃ = null;

      for (pe ☃x : pe.a) {
         if (☃x != null && (!☃x.j() || ☃)) {
            String ☃xx = o.get(☃x.d());
            if (☃xx != null) {
               int ☃xxx = a(☃xx, 0, ☃xx.length(), ☃);
               if (☃xxx > 0) {
                  int ☃xxxx = 0;
                  String ☃xxxxx = p.get(☃x.d());
                  if (☃xxxxx != null) {
                     ☃xxxx = a(☃xxxxx, 0, ☃xxxxx.length(), ☃);
                     if (☃xxxx < 0) {
                        ☃xxxx = 0;
                     }
                  }

                  if (☃x.b()) {
                     ☃xxx = 1;
                  } else {
                     ☃xxx = 1200 * (☃xxx * 3 + (☃xxx - 1) * 2);
                     ☃xxx >>= ☃xxxx;
                     ☃xxx = (int)Math.round(☃xxx * ☃x.h());
                     if ((☃ & 16384) != 0) {
                        ☃xxx = (int)Math.round(☃xxx * 0.75 + 0.5);
                     }
                  }

                  if (☃ == null) {
                     ☃ = Lists.newArrayList();
                  }

                  pf ☃xxxxxx = new pf(☃x.d(), ☃xxx, ☃xxxx);
                  if ((☃ & 16384) != 0) {
                     ☃xxxxxx.a(true);
                  }

                  ☃.add(☃xxxxxx);
               }
            }
         }
      }

      return ☃;
   }

   private static int a(int var0, int var1, boolean var2, boolean var3, boolean var4) {
      if (☃) {
         if (!a(☃, ☃)) {
            return 0;
         }
      } else if (☃) {
         ☃ &= ~(1 << ☃);
      } else if (☃) {
         if ((☃ & 1 << ☃) == 0) {
            ☃ |= 1 << ☃;
         } else {
            ☃ &= ~(1 << ☃);
         }
      } else {
         ☃ |= 1 << ☃;
      }

      return ☃;
   }

   public static int a(int var0, String var1) {
      int ☃ = 0;
      int ☃x = ☃.length();
      boolean ☃xx = false;
      boolean ☃xxx = false;
      boolean ☃xxxx = false;
      boolean ☃xxxxx = false;
      int ☃xxxxxx = 0;

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx < ☃x; ☃xxxxxxx++) {
         char ☃xxxxxxxx = ☃.charAt(☃xxxxxxx);
         if (☃xxxxxxxx >= '0' && ☃xxxxxxxx <= '9') {
            ☃xxxxxx *= 10;
            ☃xxxxxx += ☃xxxxxxxx - '0';
            ☃xx = true;
         } else if (☃xxxxxxxx == '!') {
            if (☃xx) {
               ☃ = a(☃, ☃xxxxxx, ☃xxxx, ☃xxx, ☃xxxxx);
               ☃xxxxx = false;
               ☃xxx = false;
               ☃xxxx = false;
               ☃xx = false;
               ☃xxxxxx = 0;
            }

            ☃xxx = true;
         } else if (☃xxxxxxxx == '-') {
            if (☃xx) {
               ☃ = a(☃, ☃xxxxxx, ☃xxxx, ☃xxx, ☃xxxxx);
               ☃xxxxx = false;
               ☃xxx = false;
               ☃xxxx = false;
               ☃xx = false;
               ☃xxxxxx = 0;
            }

            ☃xxxx = true;
         } else if (☃xxxxxxxx == '+') {
            if (☃xx) {
               ☃ = a(☃, ☃xxxxxx, ☃xxxx, ☃xxx, ☃xxxxx);
               ☃xxxxx = false;
               ☃xxx = false;
               ☃xxxx = false;
               ☃xx = false;
               ☃xxxxxx = 0;
            }
         } else if (☃xxxxxxxx == '&') {
            if (☃xx) {
               ☃ = a(☃, ☃xxxxxx, ☃xxxx, ☃xxx, ☃xxxxx);
               ☃xxxxx = false;
               ☃xxx = false;
               ☃xxxx = false;
               ☃xx = false;
               ☃xxxxxx = 0;
            }

            ☃xxxxx = true;
         }
      }

      if (☃xx) {
         ☃ = a(☃, ☃xxxxxx, ☃xxxx, ☃xxx, ☃xxxxx);
      }

      return ☃ & 32767;
   }

   public static int a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return (a(☃, ☃) ? 16 : 0) | (a(☃, ☃) ? 8 : 0) | (a(☃, ☃) ? 4 : 0) | (a(☃, ☃) ? 2 : 0) | (a(☃, ☃) ? 1 : 0);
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
