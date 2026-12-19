import java.util.List;

public class aiz extends afh {
   public static final amm<aiz.a> a = amm.a("type", aiz.a.class);

   public aiz() {
      super(arm.e, ajh.a.b.c());
      this.j(this.M.b().a(a, aiz.a.a));
      this.a(yz.b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aiz.a snowman : aiz.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aiz.a.a(snowman));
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
      a(0, "red_sandstone", "default"),
      b(1, "chiseled_red_sandstone", "chiseled"),
      c(2, "smooth_red_sandstone", "smooth");

      private static final aiz.a[] d = new aiz.a[values().length];
      private final int e;
      private final String f;
      private final String g;

      private a(int var3, String var4, String var5) {
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
      }

      public int a() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.f;
      }

      public static aiz.a a(int var0) {
         if (snowman < 0 || snowman >= d.length) {
            snowman = 0;
         }

         return d[snowman];
      }

      @Override
      public String l() {
         return this.f;
      }

      public String c() {
         return this.g;
      }

      static {
         for (aiz.a snowman : values()) {
            d[snowman.a()] = snowman;
         }
      }
   }
}
