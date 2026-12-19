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
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this) {
         snowman = this.a(snowman, snowman, snowman);
         return snowman.b(a);
      } else {
         return agi.b.d;
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) && snowman.d(snowman.a());
   }

   @Override
   public boolean a(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() != this) {
         return true;
      } else {
         agi.b snowmanx = this.a(snowman, snowman, snowman).b(a);
         return snowmanx == agi.b.d || snowmanx == agi.b.c;
      }
   }

   @Override
   protected void e(adm var1, cj var2, alz var3) {
      if (!this.f(snowman, snowman, snowman)) {
         boolean snowman = snowman.b(b) == agi.a.a;
         cj snowmanx = snowman ? snowman : snowman.a();
         cj snowmanxx = snowman ? snowman.b() : snowman;
         afh snowmanxxx = (afh)(snowman ? this : snowman.p(snowmanx).c());
         afh snowmanxxxx = (afh)(snowman ? snowman.p(snowmanxx).c() : this);
         if (snowmanxxx == this) {
            snowman.a(snowmanx, afi.a.Q(), 2);
         }

         if (snowmanxxxx == this) {
            snowman.a(snowmanxx, afi.a.Q(), 3);
            if (!snowman) {
               this.b(snowman, snowmanxx, snowman, 0);
            }
         }
      }
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (snowman.b(b) == agi.a.a) {
         return snowman.p(snowman.b()).c() == this;
      } else {
         alz snowman = snowman.p(snowman.a());
         return snowman.c() == this && super.f(snowman, snowman, snowman);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      if (snowman.b(b) == agi.a.a) {
         return null;
      } else {
         agi.b snowman = snowman.b(a);
         if (snowman == agi.b.d) {
            return null;
         } else if (snowman == agi.b.c) {
            return snowman.nextInt(8) == 0 ? zy.N : null;
         } else {
            return zw.a(this);
         }
      }
   }

   @Override
   public int a(alz var1) {
      return snowman.b(b) != agi.a.a && snowman.b(a) != agi.b.c ? snowman.b(a).a() : 0;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      agi.b snowman = this.e(snowman, snowman);
      return snowman != agi.b.c && snowman != agi.b.d ? 16777215 : aea.a(snowman, snowman);
   }

   public void a(adm var1, cj var2, agi.b var3, int var4) {
      snowman.a(snowman, this.Q().a(b, agi.a.b).a(a, snowman), snowman);
      snowman.a(snowman.a(), this.Q().a(b, agi.a.a), snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      snowman.a(snowman.a(), this.Q().a(b, agi.a.a), 2);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (snowman.D || snowman.bZ() == null || snowman.bZ().b() != zy.be || snowman.b(b) != agi.a.b || !this.b(snowman, snowman, snowman, snowman)) {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (snowman.b(b) == agi.a.a) {
         if (snowman.p(snowman.b()).c() == this) {
            if (!snowman.bA.d) {
               alz snowman = snowman.p(snowman.b());
               agi.b snowmanx = snowman.b(a);
               if (snowmanx != agi.b.d && snowmanx != agi.b.c) {
                  snowman.b(snowman.b(), true);
               } else if (!snowman.D) {
                  if (snowman.bZ() != null && snowman.bZ().b() == zy.be) {
                     this.b(snowman, snowman, snowman, snowman);
                     snowman.g(snowman.b());
                  } else {
                     snowman.b(snowman.b(), true);
                  }
               } else {
                  snowman.g(snowman.b());
               }
            } else {
               snowman.g(snowman.b());
            }
         }
      } else if (snowman.bA.d && snowman.p(snowman.a()).c() == this) {
         snowman.a(snowman.a(), afi.a.Q(), 2);
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   private boolean b(adm var1, cj var2, alz var3, wn var4) {
      agi.b snowman = snowman.b(a);
      if (snowman != agi.b.d && snowman != agi.b.c) {
         return false;
      } else {
         snowman.b(na.ab[afh.a(this)]);
         int snowmanx = (snowman == agi.b.c ? akc.a.b : akc.a.c).a();
         a(snowman, snowman, new zx(afi.H, 2, snowmanx));
         return true;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (agi.b snowman : agi.b.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public int j(adm var1, cj var2) {
      return this.e(snowman, snowman).a();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      agi.b snowman = this.e(snowman, snowman);
      return snowman != agi.b.c && snowman != agi.b.d;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      a(snowman, snowman, new zx(this, 1, this.e(snowman, snowman).a()));
   }

   @Override
   public alz a(int var1) {
      return (snowman & 8) > 0 ? this.Q().a(b, agi.a.a) : this.Q().a(b, agi.a.b).a(a, agi.b.a(snowman & 7));
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (snowman.b(b) == agi.a.a) {
         alz snowman = snowman.p(snowman.b());
         if (snowman.c() == this) {
            snowman = snowman.a(a, snowman.b(a));
         }
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      return snowman.b(b) == agi.a.a ? 8 | snowman.b(N).b() : snowman.b(a).a();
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
         this(snowman, snowman, snowman);
      }

      private b(int var3, String var4, String var5) {
         this.h = snowman;
         this.i = snowman;
         this.j = snowman;
      }

      public int a() {
         return this.h;
      }

      @Override
      public String toString() {
         return this.i;
      }

      public static agi.b a(int var0) {
         if (snowman < 0 || snowman >= g.length) {
            snowman = 0;
         }

         return g[snowman];
      }

      @Override
      public String l() {
         return this.i;
      }

      public String c() {
         return this.j;
      }

      static {
         for (agi.b snowman : values()) {
            g[snowman.a()] = snowman;
         }
      }
   }
}
