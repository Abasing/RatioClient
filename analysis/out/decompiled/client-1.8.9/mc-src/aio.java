import java.util.List;

public class aio extends afh {
   public static final amm<aio.a> a = amm.a("variant", aio.a.class);

   public aio() {
      super(arm.d);
      this.j(this.M.b().a(a, aio.a.a));
      this.a(yz.b);
   }

   @Override
   public int a(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aio.a ☃ : aio.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aio.a.a(☃));
   }

   @Override
   public arn g(alz var1) {
      return ☃.b(a).c();
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static enum a implements nw {
      a(0, "oak", arn.o),
      b(1, "spruce", arn.J),
      c(2, "birch", arn.d),
      d(3, "jungle", arn.l),
      e(4, "acacia", arn.q),
      f(5, "dark_oak", "big_oak", arn.B);

      private static final aio.a[] g = new aio.a[values().length];
      private final int h;
      private final String i;
      private final String j;
      private final arn k;

      private a(int var3, String var4, arn var5) {
         this(☃, ☃, ☃, ☃);
      }

      private a(int var3, String var4, String var5, arn var6) {
         this.h = ☃;
         this.i = ☃;
         this.j = ☃;
         this.k = ☃;
      }

      public int a() {
         return this.h;
      }

      public arn c() {
         return this.k;
      }

      @Override
      public String toString() {
         return this.i;
      }

      public static aio.a a(int var0) {
         if (☃ < 0 || ☃ >= g.length) {
            ☃ = 0;
         }

         return g[☃];
      }

      @Override
      public String l() {
         return this.i;
      }

      public String d() {
         return this.j;
      }

      static {
         for (aio.a ☃ : values()) {
            g[☃.a()] = ☃;
         }
      }
   }
}
