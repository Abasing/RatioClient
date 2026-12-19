import java.util.List;

public class aji extends afh {
   public static final amm<aji.a> a = amm.a("type", aji.a.class);

   public aji() {
      super(arm.e);
      this.j(this.M.b().a(a, aji.a.a));
      this.a(yz.b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aji.a snowman : aji.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public arn g(alz var1) {
      return arn.d;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aji.a.a(snowman));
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
      a(0, "sandstone", "default"),
      b(1, "chiseled_sandstone", "chiseled"),
      c(2, "smooth_sandstone", "smooth");

      private static final aji.a[] d = new aji.a[values().length];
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

      public static aji.a a(int var0) {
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
         for (aji.a snowman : values()) {
            d[snowman.a()] = snowman;
         }
      }
   }
}
