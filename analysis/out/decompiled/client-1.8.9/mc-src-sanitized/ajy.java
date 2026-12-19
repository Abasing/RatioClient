import java.util.List;
import java.util.Random;

public class ajy extends afh {
   public static final amm<ajy.a> a = amm.a("variant", ajy.a.class);

   public ajy() {
      super(arm.e);
      this.j(this.M.b().a(a, ajy.a.a));
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + "." + ajy.a.a.d() + ".name");
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(a).c();
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return snowman.b(a) == ajy.a.a ? zw.a(afi.e) : zw.a(afi.b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (ajy.a snowman : ajy.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ajy.a.a(snowman));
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
      a(0, arn.m, "stone"),
      b(1, arn.l, "granite"),
      c(2, arn.l, "smooth_granite", "graniteSmooth"),
      d(3, arn.p, "diorite"),
      e(4, arn.p, "smooth_diorite", "dioriteSmooth"),
      f(5, arn.m, "andesite"),
      g(6, arn.m, "smooth_andesite", "andesiteSmooth");

      private static final ajy.a[] h = new ajy.a[values().length];
      private final int i;
      private final String j;
      private final String k;
      private final arn l;

      private a(int var3, arn var4, String var5) {
         this(snowman, snowman, snowman, snowman);
      }

      private a(int var3, arn var4, String var5, String var6) {
         this.i = snowman;
         this.j = snowman;
         this.k = snowman;
         this.l = snowman;
      }

      public int a() {
         return this.i;
      }

      public arn c() {
         return this.l;
      }

      @Override
      public String toString() {
         return this.j;
      }

      public static ajy.a a(int var0) {
         if (snowman < 0 || snowman >= h.length) {
            snowman = 0;
         }

         return h[snowman];
      }

      @Override
      public String l() {
         return this.j;
      }

      public String d() {
         return this.k;
      }

      static {
         for (ajy.a snowman : values()) {
            h[snowman.a()] = snowman;
         }
      }
   }
}
