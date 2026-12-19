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
      this.c = ☃;
   }

   public Map<String, Map<String, String>> b() {
      return this.b;
   }

   public List<aqa> c() {
      return this.a;
   }

   public void d() {
      int ☃ = 0;

      for (aqa ☃x : this.a) {
         ☃x.b(☃);
         ☃ += ☃x.b();
      }
   }

   @Override
   public String toString() {
      StringBuilder ☃ = new StringBuilder();
      ☃.append(3);
      ☃.append(";");

      for (int ☃x = 0; ☃x < this.a.size(); ☃x++) {
         if (☃x > 0) {
            ☃.append(",");
         }

         ☃.append(this.a.get(☃x).toString());
      }

      ☃.append(";");
      ☃.append(this.c);
      if (!this.b.isEmpty()) {
         ☃.append(";");
         int ☃x = 0;

         for (Entry<String, Map<String, String>> ☃xx : this.b.entrySet()) {
            if (☃x++ > 0) {
               ☃.append(",");
            }

            ☃.append(☃xx.getKey().toLowerCase());
            Map<String, String> ☃xxx = ☃xx.getValue();
            if (!☃xxx.isEmpty()) {
               ☃.append("(");
               int ☃xxxx = 0;

               for (Entry<String, String> ☃xxxxx : ☃xxx.entrySet()) {
                  if (☃xxxx++ > 0) {
                     ☃.append(" ");
                  }

                  ☃.append(☃xxxxx.getKey());
                  ☃.append("=");
                  ☃.append(☃xxxxx.getValue());
               }

               ☃.append(")");
            }
         }
      } else {
         ☃.append(";");
      }

      return ☃.toString();
   }

   private static aqa a(int var0, String var1, int var2) {
      String[] ☃ = ☃ >= 3 ? ☃.split("\\*", 2) : ☃.split("x", 2);
      int ☃x = 1;
      int ☃xx = 0;
      if (☃.length == 2) {
         try {
            ☃x = Integer.parseInt(☃[0]);
            if (☃ + ☃x >= 256) {
               ☃x = 256 - ☃;
            }

            if (☃x < 0) {
               ☃x = 0;
            }
         } catch (Throwable var8) {
            return null;
         }
      }

      afh ☃xxx = null;

      try {
         String ☃xxxx = ☃[☃.length - 1];
         if (☃ < 3) {
            ☃ = ☃xxxx.split(":", 2);
            if (☃.length > 1) {
               ☃xx = Integer.parseInt(☃[1]);
            }

            ☃xxx = afh.c(Integer.parseInt(☃[0]));
         } else {
            ☃ = ☃xxxx.split(":", 3);
            ☃xxx = ☃.length > 1 ? afh.b(☃[0] + ":" + ☃[1]) : null;
            if (☃xxx != null) {
               ☃xx = ☃.length > 2 ? Integer.parseInt(☃[2]) : 0;
            } else {
               ☃xxx = afh.b(☃[0]);
               if (☃xxx != null) {
                  ☃xx = ☃.length > 1 ? Integer.parseInt(☃[1]) : 0;
               }
            }

            if (☃xxx == null) {
               return null;
            }
         }

         if (☃xxx == afi.a) {
            ☃xx = 0;
         }

         if (☃xx < 0 || ☃xx > 15) {
            ☃xx = 0;
         }
      } catch (Throwable var9) {
         return null;
      }

      aqa ☃xxxxx = new aqa(☃, ☃x, ☃xxx, ☃xx);
      ☃xxxxx.b(☃);
      return ☃xxxxx;
   }

   private static List<aqa> a(int var0, String var1) {
      if (☃ != null && ☃.length() >= 1) {
         List<aqa> ☃ = Lists.newArrayList();
         String[] ☃x = ☃.split(",");
         int ☃xx = 0;

         for (String ☃xxx : ☃x) {
            aqa ☃xxxx = a(☃, ☃xxx, ☃xx);
            if (☃xxxx == null) {
               return null;
            }

            ☃.add(☃xxxx);
            ☃xx += ☃xxxx.b();
         }

         return ☃;
      } else {
         return null;
      }
   }

   public static apz a(String var0) {
      if (☃ == null) {
         return e();
      } else {
         String[] ☃ = ☃.split(";", -1);
         int ☃x = ☃.length == 1 ? 0 : ns.a(☃[0], 0);
         if (☃x >= 0 && ☃x <= 3) {
            apz ☃xx = new apz();
            int ☃xxx = ☃.length == 1 ? 0 : 1;
            List<aqa> ☃xxxx = a(☃x, ☃[☃xxx++]);
            if (☃xxxx != null && !☃xxxx.isEmpty()) {
               ☃xx.c().addAll(☃xxxx);
               ☃xx.d();
               int ☃xxxxx = ady.q.az;
               if (☃x > 0 && ☃.length > ☃xxx) {
                  ☃xxxxx = ns.a(☃[☃xxx++], ☃xxxxx);
               }

               ☃xx.a(☃xxxxx);
               if (☃x > 0 && ☃.length > ☃xxx) {
                  String[] ☃xxxxxx = ☃[☃xxx++].toLowerCase().split(",");

                  for (String ☃xxxxxxx : ☃xxxxxx) {
                     String[] ☃xxxxxxxx = ☃xxxxxxx.split("\\(", 2);
                     Map<String, String> ☃xxxxxxxxx = Maps.newHashMap();
                     if (☃xxxxxxxx[0].length() > 0) {
                        ☃xx.b().put(☃xxxxxxxx[0], ☃xxxxxxxxx);
                        if (☃xxxxxxxx.length > 1 && ☃xxxxxxxx[1].endsWith(")") && ☃xxxxxxxx[1].length() > 1) {
                           String[] ☃xxxxxxxxxx = ☃xxxxxxxx[1].substring(0, ☃xxxxxxxx[1].length() - 1).split(" ");

                           for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃xxxxxxxxxx.length; ☃xxxxxxxxxxx++) {
                              String[] ☃xxxxxxxxxxxx = ☃xxxxxxxxxx[☃xxxxxxxxxxx].split("=", 2);
                              if (☃xxxxxxxxxxxx.length == 2) {
                                 ☃xxxxxxxxx.put(☃xxxxxxxxxxxx[0], ☃xxxxxxxxxxxx[1]);
                              }
                           }
                        }
                     }
                  }
               } else {
                  ☃xx.b().put("village", Maps.newHashMap());
               }

               return ☃xx;
            } else {
               return e();
            }
         } else {
            return e();
         }
      }
   }

   public static apz e() {
      apz ☃ = new apz();
      ☃.a(ady.q.az);
      ☃.c().add(new aqa(1, afi.h));
      ☃.c().add(new aqa(2, afi.d));
      ☃.c().add(new aqa(1, afi.c));
      ☃.d();
      ☃.b().put("village", Maps.newHashMap());
      return ☃;
   }
}
