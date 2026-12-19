import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;

public abstract class agw extends afm {
   protected amm<agw.a> a;

   protected agw() {
      this.j(this.M.b().a(this.n(), this.l() == agw.b.b ? agw.a.b : agw.a.a));
   }

   @Override
   public int a(alz var1) {
      return ☃.b(this.n()).b();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (agw.a ☃ : agw.a.a(this.l())) {
         ☃.add(new zx(☃, 1, ☃.b()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(this.n(), agw.a.a(this.l(), ☃));
   }

   public abstract agw.b l();

   public amo<agw.a> n() {
      if (this.a == null) {
         this.a = amm.a("type", agw.a.class, new Predicate<agw.a>() {
            public boolean a(agw.a var1) {
               return ☃.a() == agw.this.l();
            }
         });
      }

      return this.a;
   }

   @Override
   public int c(alz var1) {
      return ☃.b(this.n()).b();
   }

   @Override
   protected ama e() {
      return new ama(this, this.n());
   }

   @Override
   public afh.a R() {
      return afh.a.b;
   }

   public static enum a implements nw {
      a(agw.b.a, 0, "dandelion"),
      b(agw.b.b, 0, "poppy"),
      c(agw.b.b, 1, "blue_orchid", "blueOrchid"),
      d(agw.b.b, 2, "allium"),
      e(agw.b.b, 3, "houstonia"),
      f(agw.b.b, 4, "red_tulip", "tulipRed"),
      g(agw.b.b, 5, "orange_tulip", "tulipOrange"),
      h(agw.b.b, 6, "white_tulip", "tulipWhite"),
      i(agw.b.b, 7, "pink_tulip", "tulipPink"),
      j(agw.b.b, 8, "oxeye_daisy", "oxeyeDaisy");

      private static final agw.a[][] k = new agw.a[agw.b.values().length][];
      private final agw.b l;
      private final int m;
      private final String n;
      private final String o;

      private a(agw.b var3, int var4, String var5) {
         this(☃, ☃, ☃, ☃);
      }

      private a(agw.b var3, int var4, String var5, String var6) {
         this.l = ☃;
         this.m = ☃;
         this.n = ☃;
         this.o = ☃;
      }

      public agw.b a() {
         return this.l;
      }

      public int b() {
         return this.m;
      }

      public static agw.a a(agw.b var0, int var1) {
         agw.a[] ☃ = k[☃.ordinal()];
         if (☃ < 0 || ☃ >= ☃.length) {
            ☃ = 0;
         }

         return ☃[☃];
      }

      public static agw.a[] a(agw.b var0) {
         return k[☃.ordinal()];
      }

      @Override
      public String toString() {
         return this.n;
      }

      @Override
      public String l() {
         return this.n;
      }

      public String d() {
         return this.o;
      }

      static {
         for (final agw.b ☃ : agw.b.values()) {
            Collection<agw.a> ☃x = Collections2.filter(Lists.newArrayList(values()), new Predicate<agw.a>() {
               public boolean a(agw.a var1) {
                  return ☃.a() == ☃;
               }
            });
            k[☃.ordinal()] = ☃x.toArray(new agw.a[☃x.size()]);
         }
      }
   }

   public static enum b {
      a,
      b;

      public agw a() {
         return this == a ? afi.N : afi.O;
      }
   }
}
