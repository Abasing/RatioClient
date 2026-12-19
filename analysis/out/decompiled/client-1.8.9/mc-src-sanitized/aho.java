import java.util.Random;

public class aho extends afh {
   public static final amm<aho.a> a = amm.a("variant", aho.a.class);
   private final afh b;

   public aho(arm var1, arn var2, afh var3) {
      super(snowman, snowman);
      this.j(this.M.b().a(a, aho.a.l));
      this.b = snowman;
   }

   @Override
   public int a(Random var1) {
      return Math.max(0, snowman.nextInt(10) - 7);
   }

   @Override
   public arn g(alz var1) {
      switch ((aho.a)snowman.b(a)) {
         case m:
            return arn.e;
         case k:
            return arn.d;
         case j:
            return arn.d;
         default:
            return super.g(snowman);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(this.b);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(this.b);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aho.a.a(snowman));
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
      a(1, "north_west"),
      b(2, "north"),
      c(3, "north_east"),
      d(4, "west"),
      e(5, "center"),
      f(6, "east"),
      g(7, "south_west"),
      h(8, "south"),
      i(9, "south_east"),
      j(10, "stem"),
      k(0, "all_inside"),
      l(14, "all_outside"),
      m(15, "all_stem");

      private static final aho.a[] n = new aho.a[16];
      private final int o;
      private final String p;

      private a(int var3, String var4) {
         this.o = snowman;
         this.p = snowman;
      }

      public int a() {
         return this.o;
      }

      @Override
      public String toString() {
         return this.p;
      }

      public static aho.a a(int var0) {
         if (snowman < 0 || snowman >= n.length) {
            snowman = 0;
         }

         aho.a snowman = n[snowman];
         return snowman == null ? n[0] : snowman;
      }

      @Override
      public String l() {
         return this.p;
      }

      static {
         for (aho.a snowman : values()) {
            n[snowman.a()] = snowman;
         }
      }
   }
}
