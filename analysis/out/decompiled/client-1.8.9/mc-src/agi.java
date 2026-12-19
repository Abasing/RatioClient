import java.util.List;
import java.util.Random;

public class agi extends afm implements afj {
   public static final amm<agi.b> a = amm.a("variant", agi.b.class);
   public static final amm<agi.a> b = amm.a("half", agi.a.class);
   public static final amm<cq> N = age.O;

   public agi() {
      super(arm.l);
      this.j(this.M.b().a(a, agi.b.a).a(b, agi.a.b).a(N, cq.c));
      this.c(0.0F);
      this.a(h);
      this.c("doublePlant");
   }

   @Override
   public void a(adq var1, cj var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   public agi.b e(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this) {
         ☃ = this.a(☃, ☃, ☃);
         return ☃.b(a);
      } else {
         return agi.b.d;
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) && ☃.d(☃.a());
   }

   @Override
   public boolean a(adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() != this) {
         return true;
      } else {
         agi.b ☃x = this.a(☃, ☃, ☃).b(a);
         return ☃x == agi.b.d || ☃x == agi.b.c;
      }
   }

   @Override
   protected void e(adm var1, cj var2, alz var3) {
      if (!this.f(☃, ☃, ☃)) {
         boolean ☃ = ☃.b(b) == agi.a.a;
         cj ☃x = ☃ ? ☃ : ☃.a();
         cj ☃xx = ☃ ? ☃.b() : ☃;
         afh ☃xxx = (afh)(☃ ? this : ☃.p(☃x).c());
         afh ☃xxxx = (afh)(☃ ? ☃.p(☃xx).c() : this);
         if (☃xxx == this) {
            ☃.a(☃x, afi.a.Q(), 2);
         }

         if (☃xxxx == this) {
            ☃.a(☃xx, afi.a.Q(), 3);
            if (!☃) {
               this.b(☃, ☃xx, ☃, 0);
            }
         }
      }
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (☃.b(b) == agi.a.a) {
         return ☃.p(☃.b()).c() == this;
      } else {
         alz ☃ = ☃.p(☃.a());
         return ☃.c() == this && super.f(☃, ☃, ☃);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      if (☃.b(b) == agi.a.a) {
         return null;
      } else {
         agi.b ☃ = ☃.b(a);
         if (☃ == agi.b.d) {
            return null;
         } else if (☃ == agi.b.c) {
            return ☃.nextInt(8) == 0 ? zy.N : null;
         } else {
            return zw.a(this);
         }
      }
   }

   @Override
   public int a(alz var1) {
      return ☃.b(b) != agi.a.a && ☃.b(a) != agi.b.c ? ☃.b(a).a() : 0;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      agi.b ☃ = this.e(☃, ☃);
      return ☃ != agi.b.c && ☃ != agi.b.d ? 16777215 : aea.a(☃, ☃);
   }

   public void a(adm var1, cj var2, agi.b var3, int var4) {
      ☃.a(☃, this.Q().a(b, agi.a.b).a(a, ☃), ☃);
      ☃.a(☃.a(), this.Q().a(b, agi.a.a), ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      ☃.a(☃.a(), this.Q().a(b, agi.a.a), 2);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (☃.D || ☃.bZ() == null || ☃.bZ().b() != zy.be || ☃.b(b) != agi.a.b || !this.b(☃, ☃, ☃, ☃)) {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (☃.b(b) == agi.a.a) {
         if (☃.p(☃.b()).c() == this) {
            if (!☃.bA.d) {
               alz ☃ = ☃.p(☃.b());
               agi.b ☃x = ☃.b(a);
               if (☃x != agi.b.d && ☃x != agi.b.c) {
                  ☃.b(☃.b(), true);
               } else if (!☃.D) {
                  if (☃.bZ() != null && ☃.bZ().b() == zy.be) {
                     this.b(☃, ☃, ☃, ☃);
                     ☃.g(☃.b());
                  } else {
                     ☃.b(☃.b(), true);
                  }
               } else {
                  ☃.g(☃.b());
               }
            } else {
               ☃.g(☃.b());
            }
         }
      } else if (☃.bA.d && ☃.p(☃.a()).c() == this) {
         ☃.a(☃.a(), afi.a.Q(), 2);
      }

      super.a(☃, ☃, ☃, ☃);
   }

   private boolean b(adm var1, cj var2, alz var3, wn var4) {
      agi.b ☃ = ☃.b(a);
      if (☃ != agi.b.d && ☃ != agi.b.c) {
         return false;
      } else {
         ☃.b(na.ab[afh.a(this)]);
         int ☃x = (☃ == agi.b.c ? akc.a.b : akc.a.c).a();
         a(☃, ☃, new zx(afi.H, 2, ☃x));
         return true;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (agi.b ☃ : agi.b.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public int j(adm var1, cj var2) {
      return this.e(☃, ☃).a();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      agi.b ☃ = this.e(☃, ☃);
      return ☃ != agi.b.c && ☃ != agi.b.d;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      a(☃, ☃, new zx(this, 1, this.e(☃, ☃).a()));
   }

   @Override
   public alz a(int var1) {
      return (☃ & 8) > 0 ? this.Q().a(b, agi.a.a) : this.Q().a(b, agi.a.b).a(a, agi.b.a(☃ & 7));
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (☃.b(b) == agi.a.a) {
         alz ☃ = ☃.p(☃.b());
         if (☃.c() == this) {
            ☃ = ☃.a(a, ☃.b(a));
         }
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      return ☃.b(b) == agi.a.a ? 8 | ☃.b(N).b() : ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, b, a, N);
   }

   @Override
   public afh.a R() {
      return afh.a.b;
   }

   public static enum a implements nw {
      a,
      b;

      @Override
      public String toString() {
         return this.l();
      }

      @Override
      public String l() {
         return this == a ? "upper" : "lower";
      }
   }

   public static enum b implements nw {
      a(0, "sunflower"),
      b(1, "syringa"),
      c(2, "double_grass", "grass"),
      d(3, "double_fern", "fern"),
      e(4, "double_rose", "rose"),
      f(5, "paeonia");

      private static final agi.b[] g = new agi.b[values().length];
      private final int h;
      private final String i;
      private final String j;

      private b(int var3, String var4) {
         this(☃, ☃, ☃);
      }

      private b(int var3, String var4, String var5) {
         this.h = ☃;
         this.i = ☃;
         this.j = ☃;
      }

      public int a() {
         return this.h;
      }

      @Override
      public String toString() {
         return this.i;
      }

      public static agi.b a(int var0) {
         if (☃ < 0 || ☃ >= g.length) {
            ☃ = 0;
         }

         return g[☃];
      }

      @Override
      public String l() {
         return this.i;
      }

      public String c() {
         return this.j;
      }

      static {
         for (agi.b ☃ : values()) {
            g[☃.a()] = ☃;
         }
      }
   }
}
