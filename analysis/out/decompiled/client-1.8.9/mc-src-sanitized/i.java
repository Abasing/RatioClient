import com.google.common.base.Functions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;

public abstract class i implements k {
   private static h a;

   public int a() {
      return 4;
   }

   @Override
   public List<String> b() {
      return Collections.emptyList();
   }

   @Override
   public boolean a(m var1) {
      return snowman.a(this.a(), this.c());
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return null;
   }

   public static int a(String var0) throws cb {
      try {
         return Integer.parseInt(snowman);
      } catch (NumberFormatException var2) {
         throw new cb("commands.generic.num.invalid", snowman);
      }
   }

   public static int a(String var0, int var1) throws cb {
      return a(snowman, snowman, Integer.MAX_VALUE);
   }

   public static int a(String var0, int var1, int var2) throws cb {
      int snowman = a(snowman);
      if (snowman < snowman) {
         throw new cb("commands.generic.num.tooSmall", snowman, snowman);
      } else if (snowman > snowman) {
         throw new cb("commands.generic.num.tooBig", snowman, snowman);
      } else {
         return snowman;
      }
   }

   public static long b(String var0) throws cb {
      try {
         return Long.parseLong(snowman);
      } catch (NumberFormatException var2) {
         throw new cb("commands.generic.num.invalid", snowman);
      }
   }

   public static long a(String var0, long var1, long var3) throws cb {
      long snowman = b(snowman);
      if (snowman < snowman) {
         throw new cb("commands.generic.num.tooSmall", snowman, snowman);
      } else if (snowman > snowman) {
         throw new cb("commands.generic.num.tooBig", snowman, snowman);
      } else {
         return snowman;
      }
   }

   public static cj a(m var0, String[] var1, int var2, boolean var3) throws cb {
      cj snowman = snowman.c();
      return new cj(b(snowman.n(), snowman[snowman], -30000000, 30000000, snowman), b(snowman.o(), snowman[snowman + 1], 0, 256, false), b(snowman.p(), snowman[snowman + 2], -30000000, 30000000, snowman));
   }

   public static double c(String var0) throws cb {
      try {
         double snowman = Double.parseDouble(snowman);
         if (!Doubles.isFinite(snowman)) {
            throw new cb("commands.generic.num.invalid", snowman);
         } else {
            return snowman;
         }
      } catch (NumberFormatException var3) {
         throw new cb("commands.generic.num.invalid", snowman);
      }
   }

   public static double a(String var0, double var1) throws cb {
      return a(snowman, snowman, Double.MAX_VALUE);
   }

   public static double a(String var0, double var1, double var3) throws cb {
      double snowman = c(snowman);
      if (snowman < snowman) {
         throw new cb("commands.generic.double.tooSmall", snowman, snowman);
      } else if (snowman > snowman) {
         throw new cb("commands.generic.double.tooBig", snowman, snowman);
      } else {
         return snowman;
      }
   }

   public static boolean d(String var0) throws bz {
      if (snowman.equals("true") || snowman.equals("1")) {
         return true;
      } else if (!snowman.equals("false") && !snowman.equals("0")) {
         throw new bz("commands.generic.boolean.invalid", snowman);
      } else {
         return false;
      }
   }

   public static lf b(m var0) throws cd {
      if (snowman instanceof lf) {
         return (lf)snowman;
      } else {
         throw new cd("You must specify which player you wish to perform this action on.");
      }
   }

   public static lf a(m var0, String var1) throws cd {
      lf snowman = o.a(snowman, snowman);
      if (snowman == null) {
         try {
            snowman = MinecraftServer.N().ap().a(UUID.fromString(snowman));
         } catch (IllegalArgumentException var4) {
         }
      }

      if (snowman == null) {
         snowman = MinecraftServer.N().ap().a(snowman);
      }

      if (snowman == null) {
         throw new cd();
      } else {
         return snowman;
      }
   }

   public static pk b(m var0, String var1) throws ca {
      return a(snowman, snowman, pk.class);
   }

   public static <T extends pk> T a(m var0, String var1, Class<? extends T> var2) throws ca {
      pk snowman = o.a(snowman, snowman, snowman);
      MinecraftServer snowmanx = MinecraftServer.N();
      if (snowman == null) {
         snowman = snowmanx.ap().a(snowman);
      }

      if (snowman == null) {
         try {
            UUID snowmanxx = UUID.fromString(snowman);
            snowman = snowmanx.a(snowmanxx);
            if (snowman == null) {
               snowman = snowmanx.ap().a(snowmanxx);
            }
         } catch (IllegalArgumentException var6) {
            throw new ca("commands.generic.entity.invalidUuid");
         }
      }

      if (snowman != null && snowman.isAssignableFrom(snowman.getClass())) {
         return (T)snowman;
      } else {
         throw new ca();
      }
   }

   public static List<pk> c(m var0, String var1) throws ca {
      return (List<pk>)(o.b(snowman) ? o.b(snowman, snowman, pk.class) : Lists.newArrayList(new pk[]{b(snowman, snowman)}));
   }

   public static String d(m var0, String var1) throws cd {
      try {
         return a(snowman, snowman).e_();
      } catch (cd var3) {
         if (o.b(snowman)) {
            throw var3;
         } else {
            return snowman;
         }
      }
   }

   public static String e(m var0, String var1) throws ca {
      try {
         return a(snowman, snowman).e_();
      } catch (cd var5) {
         try {
            return b(snowman, snowman).aK().toString();
         } catch (ca var4) {
            if (o.b(snowman)) {
               throw var4;
            } else {
               return snowman;
            }
         }
      }
   }

   public static eu a(m var0, String[] var1, int var2) throws cd {
      return b(snowman, snowman, snowman, false);
   }

   public static eu b(m var0, String[] var1, int var2, boolean var3) throws cd {
      eu snowman = new fa("");

      for (int snowmanx = snowman; snowmanx < snowman.length; snowmanx++) {
         if (snowmanx > snowman) {
            snowman.a(" ");
         }

         eu snowmanxx = new fa(snowman[snowmanx]);
         if (snowman) {
            eu snowmanxxx = o.b(snowman, snowman[snowmanx]);
            if (snowmanxxx == null) {
               if (o.b(snowman[snowmanx])) {
                  throw new cd();
               }
            } else {
               snowmanxx = snowmanxxx;
            }
         }

         snowman.a(snowmanxx);
      }

      return snowman;
   }

   public static String a(String[] var0, int var1) {
      StringBuilder snowman = new StringBuilder();

      for (int snowmanx = snowman; snowmanx < snowman.length; snowmanx++) {
         if (snowmanx > snowman) {
            snowman.append(" ");
         }

         String snowmanxx = snowman[snowmanx];
         snowman.append(snowmanxx);
      }

      return snowman.toString();
   }

   public static i.a a(double var0, String var2, boolean var3) throws cb {
      return a(snowman, snowman, -30000000, 30000000, snowman);
   }

   public static i.a a(double var0, String var2, int var3, int var4, boolean var5) throws cb {
      boolean snowman = snowman.startsWith("~");
      if (snowman && Double.isNaN(snowman)) {
         throw new cb("commands.generic.num.invalid", snowman);
      } else {
         double snowmanx = 0.0;
         if (!snowman || snowman.length() > 1) {
            boolean snowmanxx = snowman.contains(".");
            if (snowman) {
               snowman = snowman.substring(1);
            }

            snowmanx += c(snowman);
            if (!snowmanxx && !snowman && snowman) {
               snowmanx += 0.5;
            }
         }

         if (snowman != 0 || snowman != 0) {
            if (snowmanx < snowman) {
               throw new cb("commands.generic.double.tooSmall", snowmanx, snowman);
            }

            if (snowmanx > snowman) {
               throw new cb("commands.generic.double.tooBig", snowmanx, snowman);
            }
         }

         return new i.a(snowmanx + (snowman ? snowman : 0.0), snowmanx, snowman);
      }
   }

   public static double b(double var0, String var2, boolean var3) throws cb {
      return b(snowman, snowman, -30000000, 30000000, snowman);
   }

   public static double b(double var0, String var2, int var3, int var4, boolean var5) throws cb {
      boolean snowman = snowman.startsWith("~");
      if (snowman && Double.isNaN(snowman)) {
         throw new cb("commands.generic.num.invalid", snowman);
      } else {
         double snowmanx = snowman ? snowman : 0.0;
         if (!snowman || snowman.length() > 1) {
            boolean snowmanxx = snowman.contains(".");
            if (snowman) {
               snowman = snowman.substring(1);
            }

            snowmanx += c(snowman);
            if (!snowmanxx && !snowman && snowman) {
               snowmanx += 0.5;
            }
         }

         if (snowman != 0 || snowman != 0) {
            if (snowmanx < snowman) {
               throw new cb("commands.generic.double.tooSmall", snowmanx, snowman);
            }

            if (snowmanx > snowman) {
               throw new cb("commands.generic.double.tooBig", snowmanx, snowman);
            }
         }

         return snowmanx;
      }
   }

   public static zw f(m var0, String var1) throws cb {
      jy snowman = new jy(snowman);
      zw snowmanx = zw.e.a(snowman);
      if (snowmanx == null) {
         throw new cb("commands.give.item.notFound", snowman);
      } else {
         return snowmanx;
      }
   }

   public static afh g(m var0, String var1) throws cb {
      jy snowman = new jy(snowman);
      if (!afh.c.d(snowman)) {
         throw new cb("commands.give.block.notFound", snowman);
      } else {
         afh snowmanx = afh.c.a(snowman);
         if (snowmanx == null) {
            throw new cb("commands.give.block.notFound", snowman);
         } else {
            return snowmanx;
         }
      }
   }

   public static String a(Object[] var0) {
      StringBuilder snowman = new StringBuilder();

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         String snowmanxx = snowman[snowmanx].toString();
         if (snowmanx > 0) {
            if (snowmanx == snowman.length - 1) {
               snowman.append(" and ");
            } else {
               snowman.append(", ");
            }
         }

         snowman.append(snowmanxx);
      }

      return snowman.toString();
   }

   public static eu a(List<eu> var0) {
      eu snowman = new fa("");

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         if (snowmanx > 0) {
            if (snowmanx == snowman.size() - 1) {
               snowman.a(" and ");
            } else if (snowmanx > 0) {
               snowman.a(", ");
            }
         }

         snowman.a(snowman.get(snowmanx));
      }

      return snowman;
   }

   public static String a(Collection<String> var0) {
      return a(snowman.toArray(new String[snowman.size()]));
   }

   public static List<String> a(String[] var0, int var1, cj var2) {
      if (snowman == null) {
         return null;
      } else {
         int snowman = snowman.length - 1;
         String snowmanx;
         if (snowman == snowman) {
            snowmanx = Integer.toString(snowman.n());
         } else if (snowman == snowman + 1) {
            snowmanx = Integer.toString(snowman.o());
         } else {
            if (snowman != snowman + 2) {
               return null;
            }

            snowmanx = Integer.toString(snowman.p());
         }

         return Lists.newArrayList(new String[]{snowmanx});
      }
   }

   public static List<String> b(String[] var0, int var1, cj var2) {
      if (snowman == null) {
         return null;
      } else {
         int snowman = snowman.length - 1;
         String snowmanx;
         if (snowman == snowman) {
            snowmanx = Integer.toString(snowman.n());
         } else {
            if (snowman != snowman + 1) {
               return null;
            }

            snowmanx = Integer.toString(snowman.p());
         }

         return Lists.newArrayList(new String[]{snowmanx});
      }
   }

   public static boolean a(String var0, String var1) {
      return snowman.regionMatches(true, 0, snowman, 0, snowman.length());
   }

   public static List<String> a(String[] var0, String... var1) {
      return a(snowman, Arrays.asList(snowman));
   }

   public static List<String> a(String[] var0, Collection<?> var1) {
      String snowman = snowman[snowman.length - 1];
      List<String> snowmanx = Lists.newArrayList();
      if (!snowman.isEmpty()) {
         for (String snowmanxx : Iterables.transform(snowman, Functions.toStringFunction())) {
            if (a(snowman, snowmanxx)) {
               snowmanx.add(snowmanxx);
            }
         }

         if (snowmanx.isEmpty()) {
            for (Object snowmanxxx : snowman) {
               if (snowmanxxx instanceof jy && a(snowman, ((jy)snowmanxxx).a())) {
                  snowmanx.add(String.valueOf(snowmanxxx));
               }
            }
         }
      }

      return snowmanx;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return false;
   }

   public static void a(m var0, k var1, String var2, Object... var3) {
      a(snowman, snowman, 0, snowman, snowman);
   }

   public static void a(m var0, k var1, int var2, String var3, Object... var4) {
      if (a != null) {
         a.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   public static void a(h var0) {
      a = snowman;
   }

   public int a(k var1) {
      return this.c().compareTo(snowman.c());
   }

   public static class a {
      private final double a;
      private final double b;
      private final boolean c;

      protected a(double var1, double var3, boolean var5) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
      }

      public double a() {
         return this.a;
      }

      public double b() {
         return this.b;
      }

      public boolean c() {
         return this.c;
      }
   }
}
