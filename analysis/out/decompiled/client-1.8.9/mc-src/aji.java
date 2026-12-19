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
      return ☃.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aji.a ☃ : aji.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public arn g(alz var1) {
      return arn.d;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aji.a.a(☃));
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
      a(0, "sandstone", "default"),
      b(1, "chiseled_sandstone", "chiseled"),
      c(2, "smooth_sandstone", "smooth");

      private static final aji.a[] d = new aji.a[values().length];
      private final int e;
      private final String f;
      private final String g;

      private a(int var3, String var4, String var5) {
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
      }

      public int a() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.f;
      }

      public static aji.a a(int var0) {
         if (☃ < 0 || ☃ >= d.length) {
            ☃ = 0;
         }

         return d[☃];
      }

      @Override
      public String l() {
         return this.f;
      }

      public String c() {
         return this.g;
      }

      static {
         for (aji.a ☃ : values()) {
            d[☃.a()] = ☃;
         }
      }
   }
}
