import java.util.List;
import java.util.Random;

public class ahz extends afh {
   public static final amm<ahz.a> a = amm.a("variant", ahz.a.class);

   public ahz() {
      super(arm.B);
      this.j(this.M.b().a(a, ahz.a.a));
      this.c(0.0F);
      this.a(yz.c);
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   public static boolean d(alz var0) {
      afh snowman = snowman.c();
      return snowman == afi.b.Q().a(ajy.a, ajy.a.a) || snowman == afi.e || snowman == afi.bf;
   }

   @Override
   protected zx i(alz var1) {
      switch ((ahz.a)snowman.b(a)) {
         case b:
            return new zx(afi.e);
         case c:
            return new zx(afi.bf);
         case d:
            return new zx(afi.bf, 1, ajz.a.b.a());
         case e:
            return new zx(afi.bf, 1, ajz.a.c.a());
         case f:
            return new zx(afi.bf, 1, ajz.a.d.a());
         default:
            return new zx(afi.b);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D && snowman.Q().b("doTileDrops")) {
         vz snowman = new vz(snowman);
         snowman.b(snowman.n() + 0.5, snowman.o(), snowman.p() + 0.5, 0.0F, 0.0F);
         snowman.d(snowman);
         snowman.y();
      }
   }

   @Override
   public int j(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      return snowman.c().c(snowman);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (ahz.a snowman : ahz.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ahz.a.a(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static enum a implements nw {
      a(0, "stone") {
         @Override
         public alz d() {
            return afi.b.Q().a(ajy.a, ajy.a.a);
         }
      },
      b(1, "cobblestone", "cobble") {
         @Override
         public alz d() {
            return afi.e.Q();
         }
      },
      c(2, "stone_brick", "brick") {
         @Override
         public alz d() {
            return afi.bf.Q().a(ajz.a, ajz.a.a);
         }
      },
      d(3, "mossy_brick", "mossybrick") {
         @Override
         public alz d() {
            return afi.bf.Q().a(ajz.a, ajz.a.b);
         }
      },
      e(4, "cracked_brick", "crackedbrick") {
         @Override
         public alz d() {
            return afi.bf.Q().a(ajz.a, ajz.a.c);
         }
      },
      f(5, "chiseled_brick", "chiseledbrick") {
         @Override
         public alz d() {
            return afi.bf.Q().a(ajz.a, ajz.a.d);
         }
      };

      private static final ahz.a[] g = new ahz.a[values().length];
      private final int h;
      private final String i;
      private final String j;

      private a(int var3, String var4) {
         this(snowman, snowman, snowman);
      }

      private a(int var3, String var4, String var5) {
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

      public static ahz.a a(int var0) {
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

      public abstract alz d();

      public static ahz.a a(alz var0) {
         for (ahz.a snowman : values()) {
            if (snowman == snowman.d()) {
               return snowman;
            }
         }

         return a;
      }

      static {
         for (ahz.a snowman : values()) {
            g[snowman.a()] = snowman;
         }
      }
   }
}
