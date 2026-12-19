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
      return ☃.a(this.a(), this.c());
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return null;
   }

   public static int a(String var0) throws cb {
      try {
         return Integer.parseInt(☃);
      } catch (NumberFormatException var2) {
         throw new cb("commands.generic.num.invalid", ☃);
      }
   }

   public static int a(String var0, int var1) throws cb {
      return a(☃, ☃, Integer.MAX_VALUE);
   }

   public static int a(String var0, int var1, int var2) throws cb {
      int ☃ = a(☃);
      if (☃ < ☃) {
         throw new cb("commands.generic.num.tooSmall", ☃, ☃);
      } else if (☃ > ☃) {
         throw new cb("commands.generic.num.tooBig", ☃, ☃);
      } else {
         return ☃;
      }
   }

   public static long b(String var0) throws cb {
      try {
         return Long.parseLong(☃);
      } catch (NumberFormatException var2) {
         throw new cb("commands.generic.num.invalid", ☃);
      }
   }

   public static long a(String var0, long var1, long var3) throws cb {
      long ☃ = b(☃);
      if (☃ < ☃) {
         throw new cb("commands.generic.num.tooSmall", ☃, ☃);
      } else if (☃ > ☃) {
         throw new cb("commands.generic.num.tooBig", ☃, ☃);
      } else {
         return ☃;
      }
   }

   public static cj a(m var0, String[] var1, int var2, boolean var3) throws cb {
      cj ☃ = ☃.c();
      return new cj(b(☃.n(), ☃[☃], -30000000, 30000000, ☃), b(☃.o(), ☃[☃ + 1], 0, 256, false), b(☃.p(), ☃[☃ + 2], -30000000, 30000000, ☃));
   }

   public static double c(String var0) throws cb {
      try {
         double ☃ = Double.parseDouble(☃);
         if (!Doubles.isFinite(☃)) {
            throw new cb("commands.generic.num.invalid", ☃);
         } else {
            return ☃;
         }
      } catch (NumberFormatException var3) {
         throw new cb("commands.generic.num.invalid", ☃);
      }
   }

   public static double a(String var0, double var1) throws cb {
      return a(☃, ☃, Double.MAX_VALUE);
   }

   public static double a(String var0, double var1, double var3) throws cb {
      double ☃ = c(☃);
      if (☃ < ☃) {
         throw new cb("commands.generic.double.tooSmall", ☃, ☃);
      } else if (☃ > ☃) {
         throw new cb("commands.generic.double.tooBig", ☃, ☃);
      } else {
         return ☃;
      }
   }

   public static boolean d(String var0) throws bz {
      if (☃.equals("true") || ☃.equals("1")) {
         return true;
      } else if (!☃.equals("false") && !☃.equals("0")) {
         throw new bz("commands.generic.boolean.invalid", ☃);
      } else {
         return false;
      }
   }

   public static lf b(m var0) throws cd {
      if (☃ instanceof lf) {
         return (lf)☃;
      } else {
         throw new cd("You must specify which player you wish to perform this action on.");
      }
   }

   public static lf a(m var0, String var1) throws cd {
      lf ☃ = o.a(☃, ☃);
      if (☃ == null) {
         try {
            ☃ = MinecraftServer.N().ap().a(UUID.fromString(☃));
         } catch (IllegalArgumentException var4) {
         }
      }

      if (☃ == null) {
         ☃ = MinecraftServer.N().ap().a(☃);
      }

      if (☃ == null) {
         throw new cd();
      } else {
         return ☃;
      }
   }

   public static pk b(m var0, String var1) throws ca {
      return a(☃, ☃, pk.class);
   }

   public static <T extends pk> T a(m var0, String var1, Class<? extends T> var2) throws ca {
      pk ☃ = o.a(☃, ☃, ☃);
      MinecraftServer ☃x = MinecraftServer.N();
      if (☃ == null) {
         ☃ = ☃x.ap().a(☃);
      }

      if (☃ == null) {
         try {
            UUID ☃xx = UUID.fromString(☃);
            ☃ = ☃x.a(☃xx);
            if (☃ == null) {
               ☃ = ☃x.ap().a(☃xx);
            }
         } catch (IllegalArgumentException var6) {
            throw new ca("commands.generic.entity.invalidUuid");
         }
      }

      if (☃ != null && ☃.isAssignableFrom(☃.getClass())) {
         return (T)☃;
      } else {
         throw new ca();
      }
   }

   public static List<pk> c(m var0, String var1) throws ca {
      return (List<pk>)(o.b(☃) ? o.b(☃, ☃, pk.class) : Lists.newArrayList(new pk[]{b(☃, ☃)}));
   }

   public static String d(m var0, String var1) throws cd {
      try {
         return a(☃, ☃).e_();
      } catch (cd var3) {
         if (o.b(☃)) {
            throw var3;
         } else {
            return ☃;
         }
      }
   }

   public static String e(m var0, String var1) throws ca {
      try {
         return a(☃, ☃).e_();
      } catch (cd var5) {
         try {
            return b(☃, ☃).aK().toString();
         } catch (ca var4) {
            if (o.b(☃)) {
               throw var4;
            } else {
               return ☃;
            }
         }
      }
   }

   public static eu a(m var0, String[] var1, int var2) throws cd {
      return b(☃, ☃, ☃, false);
   }

   public static eu b(m var0, String[] var1, int var2, boolean var3) throws cd {
      eu ☃ = new fa("");

      for (int ☃x = ☃; ☃x < ☃.length; ☃x++) {
         if (☃x > ☃) {
            ☃.a(" ");
         }

         eu ☃xx = new fa(☃[☃x]);
         if (☃) {
            eu ☃xxx = o.b(☃, ☃[☃x]);
            if (☃xxx == null) {
               if (o.b(☃[☃x])) {
                  throw new cd();
               }
            } else {
               ☃xx = ☃xxx;
            }
         }

         ☃.a(☃xx);
      }

      return ☃;
   }

   public static String a(String[] var0, int var1) {
      StringBuilder ☃ = new StringBuilder();

      for (int ☃x = ☃; ☃x < ☃.length; ☃x++) {
         if (☃x > ☃) {
            ☃.append(" ");
         }

         String ☃xx = ☃[☃x];
         ☃.append(☃xx);
      }

      return ☃.toString();
   }

   public static i.a a(double var0, String var2, boolean var3) throws cb {
      return a(☃, ☃, -30000000, 30000000, ☃);
   }

   public static i.a a(double var0, String var2, int var3, int var4, boolean var5) throws cb {
      boolean ☃ = ☃.startsWith("~");
      if (☃ && Double.isNaN(☃)) {
         throw new cb("commands.generic.num.invalid", ☃);
      } else {
         double ☃x = 0.0;
         if (!☃ || ☃.length() > 1) {
            boolean ☃xx = ☃.contains(".");
            if (☃) {
               ☃ = ☃.substring(1);
            }

            ☃x += c(☃);
            if (!☃xx && !☃ && ☃) {
               ☃x += 0.5;
            }
         }

         if (☃ != 0 || ☃ != 0) {
            if (☃x < ☃) {
               throw new cb("commands.generic.double.tooSmall", ☃x, ☃);
            }

            if (☃x > ☃) {
               throw new cb("commands.generic.double.tooBig", ☃x, ☃);
            }
         }

         return new i.a(☃x + (☃ ? ☃ : 0.0), ☃x, ☃);
      }
   }

   public static double b(double var0, String var2, boolean var3) throws cb {
      return b(☃, ☃, -30000000, 30000000, ☃);
   }

   public static double b(double var0, String var2, int var3, int var4, boolean var5) throws cb {
      boolean ☃ = ☃.startsWith("~");
      if (☃ && Double.isNaN(☃)) {
         throw new cb("commands.generic.num.invalid", ☃);
      } else {
         double ☃x = ☃ ? ☃ : 0.0;
         if (!☃ || ☃.length() > 1) {
            boolean ☃xx = ☃.contains(".");
            if (☃) {
               ☃ = ☃.substring(1);
            }

            ☃x += c(☃);
            if (!☃xx && !☃ && ☃) {
               ☃x += 0.5;
            }
         }

         if (☃ != 0 || ☃ != 0) {
            if (☃x < ☃) {
               throw new cb("commands.generic.double.tooSmall", ☃x, ☃);
            }

            if (☃x > ☃) {
               throw new cb("commands.generic.double.tooBig", ☃x, ☃);
            }
         }

         return ☃x;
      }
   }

   public static zw f(m var0, String var1) throws cb {
      jy ☃ = new jy(☃);
      zw ☃x = zw.e.a(☃);
      if (☃x == null) {
         throw new cb("commands.give.item.notFound", ☃);
      } else {
         return ☃x;
      }
   }

   public static afh g(m var0, String var1) throws cb {
      jy ☃ = new jy(☃);
      if (!afh.c.d(☃)) {
         throw new cb("commands.give.block.notFound", ☃);
      } else {
         afh ☃x = afh.c.a(☃);
         if (☃x == null) {
            throw new cb("commands.give.block.notFound", ☃);
         } else {
            return ☃x;
         }
      }
   }

   public static String a(Object[] var0) {
      StringBuilder ☃ = new StringBuilder();

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         String ☃xx = ☃[☃x].toString();
         if (☃x > 0) {
            if (☃x == ☃.length - 1) {
               ☃.append(" and ");
            } else {
               ☃.append(", ");
            }
         }

         ☃.append(☃xx);
      }

      return ☃.toString();
   }

   public static eu a(List<eu> var0) {
      eu ☃ = new fa("");

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         if (☃x > 0) {
            if (☃x == ☃.size() - 1) {
               ☃.a(" and ");
            } else if (☃x > 0) {
               ☃.a(", ");
            }
         }

         ☃.a(☃.get(☃x));
      }

      return ☃;
   }

   public static String a(Collection<String> var0) {
      return a(☃.toArray(new String[☃.size()]));
   }

   public static List<String> a(String[] var0, int var1, cj var2) {
      if (☃ == null) {
         return null;
      } else {
         int ☃ = ☃.length - 1;
         String ☃x;
         if (☃ == ☃) {
            ☃x = Integer.toString(☃.n());
         } else if (☃ == ☃ + 1) {
            ☃x = Integer.toString(☃.o());
         } else {
            if (☃ != ☃ + 2) {
               return null;
            }

            ☃x = Integer.toString(☃.p());
         }

         return Lists.newArrayList(new String[]{☃x});
      }
   }

   public static List<String> b(String[] var0, int var1, cj var2) {
      if (☃ == null) {
         return null;
      } else {
         int ☃ = ☃.length - 1;
         String ☃x;
         if (☃ == ☃) {
            ☃x = Integer.toString(☃.n());
         } else {
            if (☃ != ☃ + 1) {
               return null;
            }

            ☃x = Integer.toString(☃.p());
         }

         return Lists.newArrayList(new String[]{☃x});
      }
   }

   public static boolean a(String var0, String var1) {
      return ☃.regionMatches(true, 0, ☃, 0, ☃.length());
   }

   public static List<String> a(String[] var0, String... var1) {
      return a(☃, Arrays.asList(☃));
   }

   public static List<String> a(String[] var0, Collection<?> var1) {
      String ☃ = ☃[☃.length - 1];
      List<String> ☃x = Lists.newArrayList();
      if (!☃.isEmpty()) {
         for (String ☃xx : Iterables.transform(☃, Functions.toStringFunction())) {
            if (a(☃, ☃xx)) {
               ☃x.add(☃xx);
            }
         }

         if (☃x.isEmpty()) {
            for (Object ☃xxx : ☃) {
               if (☃xxx instanceof jy && a(☃, ((jy)☃xxx).a())) {
                  ☃x.add(String.valueOf(☃xxx));
               }
            }
         }
      }

      return ☃x;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return false;
   }

   public static void a(m var0, k var1, String var2, Object... var3) {
      a(☃, ☃, 0, ☃, ☃);
   }

   public static void a(m var0, k var1, int var2, String var3, Object... var4) {
      if (a != null) {
         a.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   public static void a(h var0) {
      a = ☃;
   }

   public int a(k var1) {
      return this.c().compareTo(☃.c());
   }

   public static class a {
      private final double a;
      private final double b;
      private final boolean c;

      protected a(double var1, double var3, boolean var5) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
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
