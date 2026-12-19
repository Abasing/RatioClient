import java.util.List;

public class ajh extends agr {
   public static final amm<ajh.a> a = amm.a("variant", ajh.a.class);

   public ajh() {
      this.j(this.M.b().a(a, ajh.a.a));
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (ajh.a snowman : ajh.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(a).c();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ajh.a.a(snowman));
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
      a(0, "sand", "default", arn.d),
      b(1, "red_sand", "red", arn.q);

      private static final ajh.a[] c = new ajh.a[values().length];
      private final int d;
      private final String e;
      private final arn f;
      private final String g;

      private a(int var3, String var4, String var5, arn var6) {
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
      }

      public int a() {
         return this.d;
      }

      @Override
      public String toString() {
         return this.e;
      }

      public arn c() {
         return this.f;
      }

      public static ajh.a a(int var0) {
         if (snowman < 0 || snowman >= c.length) {
            snowman = 0;
         }

         return c[snowman];
      }

      @Override
      public String l() {
         return this.e;
      }

      public String d() {
         return this.g;
      }

      static {
         for (ajh.a snowman : values()) {
            c[snowman.a()] = snowman;
         }
      }
   }
}
