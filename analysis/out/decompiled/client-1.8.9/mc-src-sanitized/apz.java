import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class apz {
   private final List<aqa> a = Lists.newArrayList();
   private final Map<String, Map<String, String>> b = Maps.newHashMap();
   private int c;

   public int a() {
      return this.c;
   }

   public void a(int var1) {
      this.c = snowman;
   }

   public Map<String, Map<String, String>> b() {
      return this.b;
   }

   public List<aqa> c() {
      return this.a;
   }

   public void d() {
      int snowman = 0;

      for (aqa snowmanx : this.a) {
         snowmanx.b(snowman);
         snowman += snowmanx.b();
      }
   }

   @Override
   public String toString() {
      StringBuilder snowman = new StringBuilder();
      snowman.append(3);
      snowman.append(";");

      for (int snowmanx = 0; snowmanx < this.a.size(); snowmanx++) {
         if (snowmanx > 0) {
            snowman.append(",");
         }

         snowman.append(this.a.get(snowmanx).toString());
      }

      snowman.append(";");
      snowman.append(this.c);
      if (!this.b.isEmpty()) {
         snowman.append(";");
         int snowmanx = 0;

         for (Entry<String, Map<String, String>> snowmanxx : this.b.entrySet()) {
            if (snowmanx++ > 0) {
               snowman.append(",");
            }

            snowman.append(snowmanxx.getKey().toLowerCase());
            Map<String, String> snowmanxxx = snowmanxx.getValue();
            if (!snowmanxxx.isEmpty()) {
               snowman.append("(");
               int snowmanxxxx = 0;

               for (Entry<String, String> snowmanxxxxx : snowmanxxx.entrySet()) {
                  if (snowmanxxxx++ > 0) {
                     snowman.append(" ");
                  }

                  snowman.append(snowmanxxxxx.getKey());
                  snowman.append("=");
                  snowman.append(snowmanxxxxx.getValue());
               }

               snowman.append(")");
            }
         }
      } else {
         snowman.append(";");
      }

      return snowman.toString();
   }

   private static aqa a(int var0, String var1, int var2) {
      String[] snowman = snowman >= 3 ? snowman.split("\\*", 2) : snowman.split("x", 2);
      int snowmanx = 1;
      int snowmanxx = 0;
      if (snowman.length == 2) {
         try {
            snowmanx = Integer.parseInt(snowman[0]);
            if (snowman + snowmanx >= 256) {
               snowmanx = 256 - snowman;
            }

            if (snowmanx < 0) {
               snowmanx = 0;
            }
         } catch (Throwable var8) {
            return null;
         }
      }

      afh snowmanxxx = null;

      try {
         String snowmanxxxx = snowman[snowman.length - 1];
         if (snowman < 3) {
            snowman = snowmanxxxx.split(":", 2);
            if (snowman.length > 1) {
               snowmanxx = Integer.parseInt(snowman[1]);
            }

            snowmanxxx = afh.c(Integer.parseInt(snowman[0]));
         } else {
            snowman = snowmanxxxx.split(":", 3);
            snowmanxxx = snowman.length > 1 ? afh.b(snowman[0] + ":" + snowman[1]) : null;
            if (snowmanxxx != null) {
               snowmanxx = snowman.length > 2 ? Integer.parseInt(snowman[2]) : 0;
            } else {
               snowmanxxx = afh.b(snowman[0]);
               if (snowmanxxx != null) {
                  snowmanxx = snowman.length > 1 ? Integer.parseInt(snowman[1]) : 0;
               }
            }

            if (snowmanxxx == null) {
               return null;
            }
         }

         if (snowmanxxx == afi.a) {
            snowmanxx = 0;
         }

         if (snowmanxx < 0 || snowmanxx > 15) {
            snowmanxx = 0;
         }
      } catch (Throwable var9) {
         return null;
      }

      aqa snowmanxxxxx = new aqa(snowman, snowmanx, snowmanxxx, snowmanxx);
      snowmanxxxxx.b(snowman);
      return snowmanxxxxx;
   }

   private static List<aqa> a(int var0, String var1) {
      if (snowman != null && snowman.length() >= 1) {
         List<aqa> snowman = Lists.newArrayList();
         String[] snowmanx = snowman.split(",");
         int snowmanxx = 0;

         for (String snowmanxxx : snowmanx) {
            aqa snowmanxxxx = a(snowman, snowmanxxx, snowmanxx);
            if (snowmanxxxx == null) {
               return null;
            }

            snowman.add(snowmanxxxx);
            snowmanxx += snowmanxxxx.b();
         }

         return snowman;
      } else {
         return null;
      }
   }

   public static apz a(String var0) {
      if (snowman == null) {
         return e();
      } else {
         String[] snowman = snowman.split(";", -1);
         int snowmanx = snowman.length == 1 ? 0 : ns.a(snowman[0], 0);
         if (snowmanx >= 0 && snowmanx <= 3) {
            apz snowmanxx = new apz();
            int snowmanxxx = snowman.length == 1 ? 0 : 1;
            List<aqa> snowmanxxxx = a(snowmanx, snowman[snowmanxxx++]);
            if (snowmanxxxx != null && !snowmanxxxx.isEmpty()) {
               snowmanxx.c().addAll(snowmanxxxx);
               snowmanxx.d();
               int snowmanxxxxx = ady.q.az;
               if (snowmanx > 0 && snowman.length > snowmanxxx) {
                  snowmanxxxxx = ns.a(snowman[snowmanxxx++], snowmanxxxxx);
               }

               snowmanxx.a(snowmanxxxxx);
               if (snowmanx > 0 && snowman.length > snowmanxxx) {
                  String[] snowmanxxxxxx = snowman[snowmanxxx++].toLowerCase().split(",");

                  for (String snowmanxxxxxxx : snowmanxxxxxx) {
                     String[] snowmanxxxxxxxx = snowmanxxxxxxx.split("\\(", 2);
                     Map<String, String> snowmanxxxxxxxxx = Maps.newHashMap();
                     if (snowmanxxxxxxxx[0].length() > 0) {
                        snowmanxx.b().put(snowmanxxxxxxxx[0], snowmanxxxxxxxxx);
                        if (snowmanxxxxxxxx.length > 1 && snowmanxxxxxxxx[1].endsWith(")") && snowmanxxxxxxxx[1].length() > 1) {
                           String[] snowmanxxxxxxxxxx = snowmanxxxxxxxx[1].substring(0, snowmanxxxxxxxx[1].length() - 1).split(" ");

                           for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowmanxxxxxxxxxx.length; snowmanxxxxxxxxxxx++) {
                              String[] snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx[snowmanxxxxxxxxxxx].split("=", 2);
                              if (snowmanxxxxxxxxxxxx.length == 2) {
                                 snowmanxxxxxxxxx.put(snowmanxxxxxxxxxxxx[0], snowmanxxxxxxxxxxxx[1]);
                              }
                           }
                        }
                     }
                  }
               } else {
                  snowmanxx.b().put("village", Maps.newHashMap());
               }

               return snowmanxx;
            } else {
               return e();
            }
         } else {
            return e();
         }
      }
   }

   public static apz e() {
      apz snowman = new apz();
      snowman.a(ady.q.az);
      snowman.c().add(new aqa(1, afi.h));
      snowman.c().add(new aqa(2, afi.d));
      snowman.c().add(new aqa(1, afi.c));
      snowman.d();
      snowman.b().put("village", Maps.newHashMap());
      return snowman;
   }
}
