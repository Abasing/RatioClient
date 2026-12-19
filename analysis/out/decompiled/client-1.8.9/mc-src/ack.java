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
      if (☃ == null) {
         return 0;
      } else {
         du ☃ = ☃.p();
         if (☃ == null) {
            return 0;
         } else {
            for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
               int ☃xx = ☃.b(☃x).e("id");
               int ☃xxx = ☃.b(☃x).e("lvl");
               if (☃xx == ☃) {
                  return ☃xxx;
               }
            }

            return 0;
         }
      }
   }

   public static Map<Integer, Integer> a(zx var0) {
      Map<Integer, Integer> ☃ = Maps.newLinkedHashMap();
      du ☃x = ☃.b() == zy.cd ? zy.cd.h(☃) : ☃.p();
      if (☃x != null) {
         for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
            int ☃xxx = ☃x.b(☃xx).e("id");
            int ☃xxxx = ☃x.b(☃xx).e("lvl");
            ☃.put(☃xxx, ☃xxxx);
         }
      }

      return ☃;
   }

   public static void a(Map<Integer, Integer> var0, zx var1) {
      du ☃ = new du();

      for (int ☃x : ☃.keySet()) {
         aci ☃xx = aci.c(☃x);
         if (☃xx != null) {
            dn ☃xxx = new dn();
            ☃xxx.a("id", (short)☃x);
            ☃xxx.a("lvl", (short)☃.get(☃x).intValue());
            ☃.a(☃xxx);
            if (☃.b() == zy.cd) {
               zy.cd.a(☃, new acl(☃xx, ☃.get(☃x)));
            }
         }
      }

      if (☃.c() > 0) {
         if (☃.b() != zy.cd) {
            ☃.a("ench", ☃);
         }
      } else if (☃.n()) {
         ☃.o().o("ench");
      }
   }

   public static int a(int var0, zx[] var1) {
      if (☃ == null) {
         return 0;
      } else {
         int ☃ = 0;

         for (zx ☃x : ☃) {
            int ☃xx = a(☃, ☃x);
            if (☃xx > ☃) {
               ☃ = ☃xx;
            }
         }

         return ☃;
      }
   }

   private static void a(ack.c var0, zx var1) {
      if (☃ != null) {
         du ☃ = ☃.p();
         if (☃ != null) {
            for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
               int ☃xx = ☃.b(☃x).e("id");
               int ☃xxx = ☃.b(☃x).e("lvl");
               if (aci.c(☃xx) != null) {
                  ☃.a(aci.c(☃xx), ☃xxx);
               }
            }
         }
      }
   }

   private static void a(ack.c var0, zx[] var1) {
      for (zx ☃ : ☃) {
         a(☃, ☃);
      }
   }

   public static int a(zx[] var0, ow var1) {
      b.a = 0;
      b.b = ☃;
      a(b, ☃);
      if (b.a > 25) {
         b.a = 25;
      } else if (b.a < 0) {
         b.a = 0;
      }

      return (b.a + 1 >> 1) + a.nextInt((b.a >> 1) + 1);
   }

   public static float a(zx var0, pw var1) {
      c.a = 0.0F;
      c.b = ☃;
      a(c, ☃);
      return c.a;
   }

   public static void a(pr var0, pk var1) {
      d.b = ☃;
      d.a = ☃;
      if (☃ != null) {
         a(d, ☃.as());
      }

      if (☃ instanceof wn) {
         a(d, ☃.bA());
      }
   }

   public static void b(pr var0, pk var1) {
      e.a = ☃;
      e.b = ☃;
      if (☃ != null) {
         a(e, ☃.as());
      }

      if (☃ instanceof wn) {
         a(e, ☃.bA());
      }
   }

   public static int a(pr var0) {
      return a(aci.o.B, ☃.bA());
   }

   public static int b(pr var0) {
      return a(aci.p.B, ☃.bA());
   }

   public static int a(pk var0) {
      return a(aci.h.B, ☃.as());
   }

   public static int b(pk var0) {
      return a(aci.k.B, ☃.as());
   }

   public static int c(pr var0) {
      return a(aci.r.B, ☃.bA());
   }

   public static boolean e(pr var0) {
      return a(aci.s.B, ☃.bA()) > 0;
   }

   public static int f(pr var0) {
      return a(aci.u.B, ☃.bA());
   }

   public static int g(pr var0) {
      return a(aci.z.B, ☃.bA());
   }

   public static int h(pr var0) {
      return a(aci.A.B, ☃.bA());
   }

   public static int i(pr var0) {
      return a(aci.q.B, ☃.bA());
   }

   public static boolean j(pr var0) {
      return a(aci.i.B, ☃.as()) > 0;
   }

   public static zx a(aci var0, pr var1) {
      for (zx ☃ : ☃.as()) {
         if (☃ != null && a(☃.B, ☃) > 0) {
            return ☃;
         }
      }

      return null;
   }

   public static int a(Random var0, int var1, int var2, zx var3) {
      zw ☃ = ☃.b();
      int ☃x = ☃.b();
      if (☃x <= 0) {
         return 0;
      } else {
         if (☃ > 15) {
            ☃ = 15;
         }

         int ☃xx = ☃.nextInt(8) + 1 + (☃ >> 1) + ☃.nextInt(☃ + 1);
         if (☃ == 0) {
            return Math.max(☃xx / 3, 1);
         } else {
            return ☃ == 1 ? ☃xx * 2 / 3 + 1 : Math.max(☃xx, ☃ * 2);
         }
      }
   }

   public static zx a(Random var0, zx var1, int var2) {
      List<acl> ☃ = b(☃, ☃, ☃);
      boolean ☃x = ☃.b() == zy.aL;
      if (☃x) {
         ☃.a(zy.cd);
      }

      if (☃ != null) {
         for (acl ☃xx : ☃) {
            if (☃x) {
               zy.cd.a(☃, ☃xx);
            } else {
               ☃.a(☃xx.b, ☃xx.c);
            }
         }
      }

      return ☃;
   }

   public static List<acl> b(Random var0, zx var1, int var2) {
      zw ☃ = ☃.b();
      int ☃x = ☃.b();
      if (☃x <= 0) {
         return null;
      } else {
         ☃x /= 2;
         ☃x = 1 + ☃.nextInt((☃x >> 1) + 1) + ☃.nextInt((☃x >> 1) + 1);
         int ☃xx = ☃x + ☃;
         float ☃xxx = (☃.nextFloat() + ☃.nextFloat() - 1.0F) * 0.15F;
         int ☃xxxx = (int)(☃xx * (1.0F + ☃xxx) + 0.5F);
         if (☃xxxx < 1) {
            ☃xxxx = 1;
         }

         List<acl> ☃xxxxx = null;
         Map<Integer, acl> ☃xxxxxx = b(☃xxxx, ☃);
         if (☃xxxxxx != null && !☃xxxxxx.isEmpty()) {
            acl ☃xxxxxxx = oa.a(☃, ☃xxxxxx.values());
            if (☃xxxxxxx != null) {
               ☃xxxxx = Lists.newArrayList();
               ☃xxxxx.add(☃xxxxxxx);

               for (int ☃xxxxxxxx = ☃xxxx; ☃.nextInt(50) <= ☃xxxxxxxx; ☃xxxxxxxx >>= 1) {
                  Iterator<Integer> ☃xxxxxxxxx = ☃xxxxxx.keySet().iterator();

                  while (☃xxxxxxxxx.hasNext()) {
                     Integer ☃xxxxxxxxxx = ☃xxxxxxxxx.next();
                     boolean ☃xxxxxxxxxxx = true;

                     for (acl ☃xxxxxxxxxxxx : ☃xxxxx) {
                        if (!☃xxxxxxxxxxxx.b.a(aci.c(☃xxxxxxxxxx))) {
                           ☃xxxxxxxxxxx = false;
                           break;
                        }
                     }

                     if (!☃xxxxxxxxxxx) {
                        ☃xxxxxxxxx.remove();
                     }
                  }

                  if (!☃xxxxxx.isEmpty()) {
                     acl ☃xxxxxxxxxx = oa.a(☃, ☃xxxxxx.values());
                     ☃xxxxx.add(☃xxxxxxxxxx);
                  }
               }
            }
         }

         return ☃xxxxx;
      }
   }

   public static Map<Integer, acl> b(int var0, zx var1) {
      zw ☃ = ☃.b();
      Map<Integer, acl> ☃x = null;
      boolean ☃xx = ☃.b() == zy.aL;

      for (aci ☃xxx : aci.b) {
         if (☃xxx != null && (☃xxx.C.a(☃) || ☃xx)) {
            for (int ☃xxxx = ☃xxx.e(); ☃xxxx <= ☃xxx.b(); ☃xxxx++) {
               if (☃ >= ☃xxx.a(☃xxxx) && ☃ <= ☃xxx.b(☃xxxx)) {
                  if (☃x == null) {
                     ☃x = Maps.newHashMap();
                  }

                  ☃x.put(☃xxx.B, new acl(☃xxx, ☃xxxx));
               }
            }
         }
      }

      return ☃x;
   }

   static final class a implements ack.c {
      public pr a;
      public pk b;

      private a() {
      }

      @Override
      public void a(aci var1, int var2) {
         ☃.a(this.a, this.b, ☃);
      }
   }

   static final class b implements ack.c {
      public pr a;
      public pk b;

      private b() {
      }

      @Override
      public void a(aci var1, int var2) {
         ☃.b(this.a, this.b, ☃);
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
         this.a = this.a + ☃.a(☃, this.b);
      }
   }

   static final class e implements ack.c {
      public int a;
      public ow b;

      private e() {
      }

      @Override
      public void a(aci var1, int var2) {
         this.a = this.a + ☃.a(☃, this.b);
      }
   }
}
