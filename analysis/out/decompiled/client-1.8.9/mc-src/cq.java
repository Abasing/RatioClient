import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public enum cq implements nw {
   a(0, 1, -1, "down", cq.b.b, cq.a.b, new df(0, -1, 0)),
   b(1, 0, -1, "up", cq.b.a, cq.a.b, new df(0, 1, 0)),
   c(2, 3, 2, "north", cq.b.b, cq.a.c, new df(0, 0, -1)),
   d(3, 2, 0, "south", cq.b.a, cq.a.c, new df(0, 0, 1)),
   e(4, 5, 1, "west", cq.b.b, cq.a.a, new df(-1, 0, 0)),
   f(5, 4, 3, "east", cq.b.a, cq.a.a, new df(1, 0, 0));

   private final int g;
   private final int h;
   private final int i;
   private final String j;
   private final cq.a k;
   private final cq.b l;
   private final df m;
   private static final cq[] n = new cq[6];
   private static final cq[] o = new cq[4];
   private static final Map<String, cq> p = Maps.newHashMap();

   private cq(int var3, int var4, int var5, String var6, cq.b var7, cq.a var8, df var9) {
      this.g = ☃;
      this.i = ☃;
      this.h = ☃;
      this.j = ☃;
      this.k = ☃;
      this.l = ☃;
      this.m = ☃;
   }

   public int a() {
      return this.g;
   }

   public int b() {
      return this.i;
   }

   public cq.b c() {
      return this.l;
   }

   public cq d() {
      return a(this.h);
   }

   public cq a(cq.a var1) {
      switch (☃) {
         case a:
            if (this != e && this != f) {
               return this.n();
            }

            return this;
         case b:
            if (this != b && this != a) {
               return this.e();
            }

            return this;
         case c:
            if (this != c && this != d) {
               return this.p();
            }

            return this;
         default:
            throw new IllegalStateException("Unable to get CW facing for axis " + ☃);
      }
   }

   public cq e() {
      switch (this) {
         case c:
            return f;
         case f:
            return d;
         case d:
            return e;
         case e:
            return c;
         default:
            throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   private cq n() {
      switch (this) {
         case c:
            return a;
         case f:
         case e:
         default:
            throw new IllegalStateException("Unable to get X-rotated facing of " + this);
         case d:
            return b;
         case b:
            return c;
         case a:
            return d;
      }
   }

   private cq p() {
      switch (this) {
         case f:
            return a;
         case d:
         default:
            throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case e:
            return b;
         case b:
            return f;
         case a:
            return e;
      }
   }

   public cq f() {
      switch (this) {
         case c:
            return e;
         case f:
            return c;
         case d:
            return f;
         case e:
            return d;
         default:
            throw new IllegalStateException("Unable to get CCW facing of " + this);
      }
   }

   public int g() {
      return this.k == cq.a.a ? this.l.a() : 0;
   }

   public int h() {
      return this.k == cq.a.b ? this.l.a() : 0;
   }

   public int i() {
      return this.k == cq.a.c ? this.l.a() : 0;
   }

   public String j() {
      return this.j;
   }

   public cq.a k() {
      return this.k;
   }

   public static cq a(String var0) {
      return ☃ == null ? null : p.get(☃.toLowerCase());
   }

   public static cq a(int var0) {
      return n[ns.a(☃ % n.length)];
   }

   public static cq b(int var0) {
      return o[ns.a(☃ % o.length)];
   }

   public static cq a(double var0) {
      return b(ns.c(☃ / 90.0 + 0.5) & 3);
   }

   public static cq a(Random var0) {
      return values()[☃.nextInt(values().length)];
   }

   public static cq a(float var0, float var1, float var2) {
      cq ☃ = c;
      float ☃x = Float.MIN_VALUE;

      for (cq ☃xx : values()) {
         float ☃xxx = ☃ * ☃xx.m.n() + ☃ * ☃xx.m.o() + ☃ * ☃xx.m.p();
         if (☃xxx > ☃x) {
            ☃x = ☃xxx;
            ☃ = ☃xx;
         }
      }

      return ☃;
   }

   @Override
   public String toString() {
      return this.j;
   }

   @Override
   public String l() {
      return this.j;
   }

   public static cq a(cq.b var0, cq.a var1) {
      for (cq ☃ : values()) {
         if (☃.c() == ☃ && ☃.k() == ☃) {
            return ☃;
         }
      }

      throw new IllegalArgumentException("No such direction: " + ☃ + " " + ☃);
   }

   public df m() {
      return this.m;
   }

   static {
      for (cq ☃ : values()) {
         n[☃.g] = ☃;
         if (☃.k().c()) {
            o[☃.i] = ☃;
         }

         p.put(☃.j().toLowerCase(), ☃);
      }
   }

   public static enum a implements Predicate<cq>, nw {
      a("x", cq.c.a),
      b("y", cq.c.b),
      c("z", cq.c.a);

      private static final Map<String, cq.a> d = Maps.newHashMap();
      private final String e;
      private final cq.c f;

      private a(String var3, cq.c var4) {
         this.e = ☃;
         this.f = ☃;
      }

      public static cq.a a(String var0) {
         return ☃ == null ? null : d.get(☃.toLowerCase());
      }

      public String a() {
         return this.e;
      }

      public boolean b() {
         return this.f == cq.c.b;
      }

      public boolean c() {
         return this.f == cq.c.a;
      }

      @Override
      public String toString() {
         return this.e;
      }

      public boolean a(cq var1) {
         return ☃ != null && ☃.k() == this;
      }

      public cq.c d() {
         return this.f;
      }

      @Override
      public String l() {
         return this.e;
      }

      static {
         for (cq.a ☃ : values()) {
            d.put(☃.a().toLowerCase(), ☃);
         }
      }
   }

   public static enum b {
      a(1, "Towards positive"),
      b(-1, "Towards negative");

      private final int c;
      private final String d;

      private b(int var3, String var4) {
         this.c = ☃;
         this.d = ☃;
      }

      public int a() {
         return this.c;
      }

      @Override
      public String toString() {
         return this.d;
      }
   }

   public static enum c implements Predicate<cq>, Iterable<cq> {
      a,
      b;

      public cq[] a() {
         switch (this) {
            case a:
               return new cq[]{cq.c, cq.f, cq.d, cq.e};
            case b:
               return new cq[]{cq.b, cq.a};
            default:
               throw new Error("Someone's been tampering with the universe!");
         }
      }

      public cq a(Random var1) {
         cq[] ☃ = this.a();
         return ☃[☃.nextInt(☃.length)];
      }

      public boolean a(cq var1) {
         return ☃ != null && ☃.k().d() == this;
      }

      @Override
      public Iterator<cq> iterator() {
         return Iterators.forArray(this.a());
      }
   }
}
