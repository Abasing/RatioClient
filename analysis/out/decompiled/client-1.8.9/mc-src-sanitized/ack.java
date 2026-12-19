import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ack {
   private static final Random a = new Random();
   private static final ack.e b = new ack.e();
   private static final ack.d c = new ack.d();
   private static final ack.b d = new ack.b();
   private static final ack.a e = new ack.a();

   public static int a(int var0, zx var1) {
      if (snowman == null) {
         return 0;
      } else {
         du snowman = snowman.p();
         if (snowman == null) {
            return 0;
         } else {
            for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
               int snowmanxx = snowman.b(snowmanx).e("id");
               int snowmanxxx = snowman.b(snowmanx).e("lvl");
               if (snowmanxx == snowman) {
                  return snowmanxxx;
               }
            }

            return 0;
         }
      }
   }

   public static Map<Integer, Integer> a(zx var0) {
      Map<Integer, Integer> snowman = Maps.newLinkedHashMap();
      du snowmanx = snowman.b() == zy.cd ? zy.cd.h(snowman) : snowman.p();
      if (snowmanx != null) {
         for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
            int snowmanxxx = snowmanx.b(snowmanxx).e("id");
            int snowmanxxxx = snowmanx.b(snowmanxx).e("lvl");
            snowman.put(snowmanxxx, snowmanxxxx);
         }
      }

      return snowman;
   }

   public static void a(Map<Integer, Integer> var0, zx var1) {
      du snowman = new du();

      for (int snowmanx : snowman.keySet()) {
         aci snowmanxx = aci.c(snowmanx);
         if (snowmanxx != null) {
            dn snowmanxxx = new dn();
            snowmanxxx.a("id", (short)snowmanx);
            snowmanxxx.a("lvl", (short)snowman.get(snowmanx).intValue());
            snowman.a(snowmanxxx);
            if (snowman.b() == zy.cd) {
               zy.cd.a(snowman, new acl(snowmanxx, snowman.get(snowmanx)));
            }
         }
      }

      if (snowman.c() > 0) {
         if (snowman.b() != zy.cd) {
            snowman.a("ench", snowman);
         }
      } else if (snowman.n()) {
         snowman.o().o("ench");
      }
   }

   public static int a(int var0, zx[] var1) {
      if (snowman == null) {
         return 0;
      } else {
         int snowman = 0;

         for (zx snowmanx : snowman) {
            int snowmanxx = a(snowman, snowmanx);
            if (snowmanxx > snowman) {
               snowman = snowmanxx;
            }
         }

         return snowman;
      }
   }

   private static void a(ack.c var0, zx var1) {
      if (snowman != null) {
         du snowman = snowman.p();
         if (snowman != null) {
            for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
               int snowmanxx = snowman.b(snowmanx).e("id");
               int snowmanxxx = snowman.b(snowmanx).e("lvl");
               if (aci.c(snowmanxx) != null) {
                  snowman.a(aci.c(snowmanxx), snowmanxxx);
               }
            }
         }
      }
   }

   private static void a(ack.c var0, zx[] var1) {
      for (zx snowman : snowman) {
         a(snowman, snowman);
      }
   }

   public static int a(zx[] var0, ow var1) {
      b.a = 0;
      b.b = snowman;
      a(b, snowman);
      if (b.a > 25) {
         b.a = 25;
      } else if (b.a < 0) {
         b.a = 0;
      }

      return (b.a + 1 >> 1) + a.nextInt((b.a >> 1) + 1);
   }

   public static float a(zx var0, pw var1) {
      c.a = 0.0F;
      c.b = snowman;
      a(c, snowman);
      return c.a;
   }

   public static void a(pr var0, pk var1) {
      d.b = snowman;
      d.a = snowman;
      if (snowman != null) {
         a(d, snowman.as());
      }

      if (snowman instanceof wn) {
         a(d, snowman.bA());
      }
   }

   public static void b(pr var0, pk var1) {
      e.a = snowman;
      e.b = snowman;
      if (snowman != null) {
         a(e, snowman.as());
      }

      if (snowman instanceof wn) {
         a(e, snowman.bA());
      }
   }

   public static int a(pr var0) {
      return a(aci.o.B, snowman.bA());
   }

   public static int b(pr var0) {
      return a(aci.p.B, snowman.bA());
   }

   public static int a(pk var0) {
      return a(aci.h.B, snowman.as());
   }

   public static int b(pk var0) {
      return a(aci.k.B, snowman.as());
   }

   public static int c(pr var0) {
      return a(aci.r.B, snowman.bA());
   }

   public static boolean e(pr var0) {
      return a(aci.s.B, snowman.bA()) > 0;
   }

   public static int f(pr var0) {
      return a(aci.u.B, snowman.bA());
   }

   public static int g(pr var0) {
      return a(aci.z.B, snowman.bA());
   }

   public static int h(pr var0) {
      return a(aci.A.B, snowman.bA());
   }

   public static int i(pr var0) {
      return a(aci.q.B, snowman.bA());
   }

   public static boolean j(pr var0) {
      return a(aci.i.B, snowman.as()) > 0;
   }

   public static zx a(aci var0, pr var1) {
      for (zx snowman : snowman.as()) {
         if (snowman != null && a(snowman.B, snowman) > 0) {
            return snowman;
         }
      }

      return null;
   }

   public static int a(Random var0, int var1, int var2, zx var3) {
      zw snowman = snowman.b();
      int snowmanx = snowman.b();
      if (snowmanx <= 0) {
         return 0;
      } else {
         if (snowman > 15) {
            snowman = 15;
         }

         int snowmanxx = snowman.nextInt(8) + 1 + (snowman >> 1) + snowman.nextInt(snowman + 1);
         if (snowman == 0) {
            return Math.max(snowmanxx / 3, 1);
         } else {
            return snowman == 1 ? snowmanxx * 2 / 3 + 1 : Math.max(snowmanxx, snowman * 2);
         }
      }
   }

   public static zx a(Random var0, zx var1, int var2) {
      List<acl> snowman = b(snowman, snowman, snowman);
      boolean snowmanx = snowman.b() == zy.aL;
      if (snowmanx) {
         snowman.a(zy.cd);
      }

      if (snowman != null) {
         for (acl snowmanxx : snowman) {
            if (snowmanx) {
               zy.cd.a(snowman, snowmanxx);
            } else {
               snowman.a(snowmanxx.b, snowmanxx.c);
            }
         }
      }

      return snowman;
   }

   public static List<acl> b(Random var0, zx var1, int var2) {
      zw snowman = snowman.b();
      int snowmanx = snowman.b();
      if (snowmanx <= 0) {
         return null;
      } else {
         snowmanx /= 2;
         snowmanx = 1 + snowman.nextInt((snowmanx >> 1) + 1) + snowman.nextInt((snowmanx >> 1) + 1);
         int snowmanxx = snowmanx + snowman;
         float snowmanxxx = (snowman.nextFloat() + snowman.nextFloat() - 1.0F) * 0.15F;
         int snowmanxxxx = (int)(snowmanxx * (1.0F + snowmanxxx) + 0.5F);
         if (snowmanxxxx < 1) {
            snowmanxxxx = 1;
         }

         List<acl> snowmanxxxxx = null;
         Map<Integer, acl> snowmanxxxxxx = b(snowmanxxxx, snowman);
         if (snowmanxxxxxx != null && !snowmanxxxxxx.isEmpty()) {
            acl snowmanxxxxxxx = oa.a(snowman, snowmanxxxxxx.values());
            if (snowmanxxxxxxx != null) {
               snowmanxxxxx = Lists.newArrayList();
               snowmanxxxxx.add(snowmanxxxxxxx);

               for (int snowmanxxxxxxxx = snowmanxxxx; snowman.nextInt(50) <= snowmanxxxxxxxx; snowmanxxxxxxxx >>= 1) {
                  Iterator<Integer> snowmanxxxxxxxxx = snowmanxxxxxx.keySet().iterator();

                  while (snowmanxxxxxxxxx.hasNext()) {
                     Integer snowmanxxxxxxxxxx = snowmanxxxxxxxxx.next();
                     boolean snowmanxxxxxxxxxxx = true;

                     for (acl snowmanxxxxxxxxxxxx : snowmanxxxxx) {
                        if (!snowmanxxxxxxxxxxxx.b.a(aci.c(snowmanxxxxxxxxxx))) {
                           snowmanxxxxxxxxxxx = false;
                           break;
                        }
                     }

                     if (!snowmanxxxxxxxxxxx) {
                        snowmanxxxxxxxxx.remove();
                     }
                  }

                  if (!snowmanxxxxxx.isEmpty()) {
                     acl snowmanxxxxxxxxxx = oa.a(snowman, snowmanxxxxxx.values());
                     snowmanxxxxx.add(snowmanxxxxxxxxxx);
                  }
               }
            }
         }

         return snowmanxxxxx;
      }
   }

   public static Map<Integer, acl> b(int var0, zx var1) {
      zw snowman = snowman.b();
      Map<Integer, acl> snowmanx = null;
      boolean snowmanxx = snowman.b() == zy.aL;

      for (aci snowmanxxx : aci.b) {
         if (snowmanxxx != null && (snowmanxxx.C.a(snowman) || snowmanxx)) {
            for (int snowmanxxxx = snowmanxxx.e(); snowmanxxxx <= snowmanxxx.b(); snowmanxxxx++) {
               if (snowman >= snowmanxxx.a(snowmanxxxx) && snowman <= snowmanxxx.b(snowmanxxxx)) {
                  if (snowmanx == null) {
                     snowmanx = Maps.newHashMap();
                  }

                  snowmanx.put(snowmanxxx.B, new acl(snowmanxxx, snowmanxxxx));
               }
            }
         }
      }

      return snowmanx;
   }

   static final class a implements ack.c {
      public pr a;
      public pk b;

      private a() {
      }

      @Override
      public void a(aci var1, int var2) {
         snowman.a(this.a, this.b, snowman);
      }
   }

   static final class b implements ack.c {
      public pr a;
      public pk b;

      private b() {
      }

      @Override
      public void a(aci var1, int var2) {
         snowman.b(this.a, this.b, snowman);
      }
   }

   interface c {
      void a(aci var1, int var2);
   }

   static final class d implements ack.c {
      public float a;
      public pw b;

      private d() {
      }

      @Override
      public void a(aci var1, int var2) {
         this.a = this.a + snowman.a(snowman, this.b);
      }
   }

   static final class e implements ack.c {
      public int a;
      public ow b;

      private e() {
      }

      @Override
      public void a(aci var1, int var2) {
         this.a = this.a + snowman.a(snowman, this.b);
      }
   }
}
